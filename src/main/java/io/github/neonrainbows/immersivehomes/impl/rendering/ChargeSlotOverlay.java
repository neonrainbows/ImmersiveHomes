/*
 * Copyright (c) 2026 neonrainbows
 *
 * This source code is licensed under the MIT license found in the
 * LICENSE file in the root directory of this source tree.
 */

package io.github.neonrainbows.immersivehomes.impl.rendering;

import io.github.neonrainbows.immersivehomes.impl.datacomponents.Charging;
import io.github.neonrainbows.immersivehomes.impl.datacomponents.CustomDataComponents;
import io.github.neonrainbows.immersivehomes.impl.managers.ChargeManager;
import io.github.neonrainbows.immersivehomes.utility.ColorCache;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.item.ItemStack;

public class ChargeSlotOverlay extends SimpleSlotOverlay {
    @Override
    public void render(GuiGraphics graphics, ItemStack stack, int x, int y) {
        Charging charging = stack.get(CustomDataComponents.CHARGING);

        assert charging != null;

        graphics.fill(x + 1, y + 14, x + 15, y + 15, ColorCache.CHARGE_BAR_BG);

        int charge = charging.charge();

        float renderWidth = Math.clamp((float) charge / ChargeManager.getMaxCharges(stack), 0.0f, 1.0f);

        graphics.fill(x + 1, y + 14, x + (int) (15 * renderWidth), y + 15, ColorCache.CHARGE_BAR_FILL);
    }

    @Override
    public boolean shouldRender(ItemStack stack) {
        return stack.has(CustomDataComponents.CHARGING);
    }

}
