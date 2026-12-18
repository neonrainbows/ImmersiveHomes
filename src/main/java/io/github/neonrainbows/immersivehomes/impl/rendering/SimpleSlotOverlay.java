/*
 * Copyright (c) 2026 neonrainbows
 *
 * This source code is licensed under the MIT license found in the
 * LICENSE file in the root directory of this source tree.
 */

package io.github.neonrainbows.immersivehomes.impl.rendering;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.item.ItemStack;

public abstract class SimpleSlotOverlay {
    public abstract void render(GuiGraphics graphics, ItemStack stack, int x, int y);

    public abstract boolean shouldRender(ItemStack stack);
}
