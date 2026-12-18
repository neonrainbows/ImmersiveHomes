/*
 * Copyright (c) 2026 neonrainbows
 *
 * This source code is licensed under the MIT license found in the
 * LICENSE file in the root directory of this source tree.
 */

package io.github.neonrainbows.immersivehomes.impl.items;

import io.github.neonrainbows.immersivehomes.Config;
import io.github.neonrainbows.immersivehomes.impl.datacomponents.Charging;
import io.github.neonrainbows.immersivehomes.impl.datacomponents.CustomDataComponents;
import io.github.neonrainbows.immersivehomes.impl.managers.ChargeManager;
import io.github.neonrainbows.immersivehomes.utility.ColorCache;
import io.github.neonrainbows.immersivehomes.utility.TextUtils;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class CustomItem extends Item {
    protected Component customName;
    protected Component customUpgradeName;
    protected boolean requiresChargingComponent;

    public CustomItem(Properties p_41383_) {
        super(p_41383_);
    }

    @Override
    public @NotNull Component getName(@NotNull ItemStack stack) {
        if (customName == null) {
            return super.getName(stack);
        }

        if (customUpgradeName != null) {
            if (stack.has(CustomDataComponents.CHARGING)) {
                Charging charging = stack.get(CustomDataComponents.CHARGING);

                assert charging != null;

                if (charging.upgrades() > 0 && Config.upgrading) {
                    return customUpgradeName;
                }
            }
        }

        return customName;
    }

    @Override
    public void appendHoverText(@NotNull ItemStack stack, @NotNull TooltipContext context, @NotNull List<Component> components, @NotNull TooltipFlag flag) {
        super.appendHoverText(stack, context, components, flag);

        if (stack.has(CustomDataComponents.CHARGING)) {
            Charging charging = stack.get(CustomDataComponents.CHARGING);

            assert charging != null;

            if (charging.upgrades() > 0 && Config.upgrading) {
                MutableComponent upgradesComponent = Component.empty();
                upgradesComponent.append(TextUtils.UPGRADES_TEXT);

                int upgrades = charging.upgrades();

                upgradesComponent.append(Component.literal(upgrades + "").withColor(ColorCache.PLEASANT_TEAL));
                upgradesComponent.append(TextUtils.SLASH_TEXT);
                upgradesComponent.append(Component.literal(Config.maxUpgrades + "").withColor(ColorCache.PLEASANT_TEAL));

                components.add(upgradesComponent);
            }

            MutableComponent chargeCountComponent = Component.empty();
            chargeCountComponent.append(TextUtils.CHARGE_TEXT);

            int charge = charging.charge();

            chargeCountComponent.append(Component.literal(charge + "").withColor(charge <= 0 ? ColorCache.CHARGE_BAR_BG : ColorCache.CHARGE_BAR_FILL));
            chargeCountComponent.append(TextUtils.SLASH_TEXT);
            chargeCountComponent.append(Component.literal(ChargeManager.getMaxCharges(stack) + "").withColor(ColorCache.CHARGE_BAR_FILL));

            components.add(chargeCountComponent);
        }
    }

    @Override
    public void inventoryTick(@NotNull ItemStack stack, @NotNull Level p_41405_, @NotNull Entity p_41406_, int p_41407_, boolean p_41408_) {
        if (requiresChargingComponent && !stack.has(CustomDataComponents.CHARGING)) {
            stack.set(CustomDataComponents.CHARGING, new Charging(Config.maxCharge, 0));
        }
    }
}
