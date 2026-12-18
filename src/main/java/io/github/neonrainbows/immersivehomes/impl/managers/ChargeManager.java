/*
 * Copyright (c) 2026 neonrainbows
 *
 * This source code is licensed under the MIT license found in the
 * LICENSE file in the root directory of this source tree.
 */

package io.github.neonrainbows.immersivehomes.impl.managers;

import io.github.neonrainbows.immersivehomes.Config;
import io.github.neonrainbows.immersivehomes.impl.datacomponents.Charging;
import io.github.neonrainbows.immersivehomes.impl.datacomponents.CustomDataComponents;
import io.github.neonrainbows.immersivehomes.impl.items.CustomItems;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ClickAction;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.ItemStackedOnOtherEvent;
import net.neoforged.neoforge.event.entity.player.PlayerContainerEvent;

public class ChargeManager {
    public static void chargeItem(Player player, ItemStack stack, ItemStack cStack) {
        if (!stack.has(CustomDataComponents.CHARGING)) {
            return;
        }

        if (!cStack.getItem().equals(Items.ENDER_EYE)) {
            return;
        }

        Charging charging = stack.get(CustomDataComponents.CHARGING);

        assert charging != null;
        int charge = charging.charge();

        charge = Math.clamp(charge + cStack.getCount(), 0, getMaxCharges(stack));

        int diff = charge - charging.charge();

        if (diff > 0) {
            cStack.setCount(cStack.getCount() - diff);
            player.playSound(SoundEvents.AMETHYST_BLOCK_RESONATE);
        }

        stack.set(CustomDataComponents.CHARGING, new Charging(charge, charging.upgrades()));
    }

    public static void reduceCharge(ItemStack stack) {
        if (!stack.has(CustomDataComponents.CHARGING)) {
            return;
        }

        Charging charging = stack.get(CustomDataComponents.CHARGING);

        assert charging != null;
        int charge = charging.charge();

        if (charge <= 0) {
            return;
        }

        charge = Math.clamp(charge - 1, 0, getMaxCharges(stack));

        stack.set(CustomDataComponents.CHARGING, new Charging(charge, charging.upgrades()));
    }

    public static boolean hasCharge(ItemStack stack) {
        if (!stack.has(CustomDataComponents.CHARGING)) {
            return false;
        }

        Charging charging = stack.get(CustomDataComponents.CHARGING);

        assert charging != null;
        int charge = charging.charge();

        return charge > 0;
    }

    public static int getMaxCharges(ItemStack stack) {
        if (!stack.has(CustomDataComponents.CHARGING)) {
            return 0;
        }

        Charging charging = stack.get(CustomDataComponents.CHARGING);

        assert charging != null;
        int additionalCharges = (Config.upgrading ? charging.upgrades() : 0) * Config.chargePerUpgrade;

        return Config.maxCharge + additionalCharges;
    }

    @SubscribeEvent
    public void onItemStackedOnAnother(ItemStackedOnOtherEvent event) {
        if (event.getStackedOnItem().has(CustomDataComponents.CHARGING) && event.getClickAction().equals(ClickAction.PRIMARY)) {
            ItemStack chargingItem = event.getStackedOnItem();
            ItemStack consumedItem = event.getCarriedItem();

            if (consumedItem.getItem().equals(Items.ENDER_EYE)) {
                chargeItem(event.getPlayer(), chargingItem, consumedItem);

                event.setCanceled(true);
                return;
            }

            if (Config.upgrading && chargingItem.getItem() == consumedItem.getItem()) {
                Charging charging = chargingItem.get(CustomDataComponents.CHARGING);
                Charging chargingConsumed = consumedItem.get(CustomDataComponents.CHARGING);

                assert charging != null;
                assert chargingConsumed != null;

                if (chargingConsumed.upgrades() > 0) {
                    return;
                }

                if (charging.upgrades() >= Config.maxUpgrades) {
                    return;
                }

                if (consumedItem.getCount() <= 0) {
                    return;
                }

                consumedItem.setCount(consumedItem.getCount() - 1);
                chargingItem.set(CustomDataComponents.CHARGING, new Charging(charging.charge(), charging.upgrades() + 1));

                event.getPlayer().playSound(SoundEvents.AMETHYST_BLOCK_RESONATE);
                event.setCanceled(true);
            }
        }
    }
}
