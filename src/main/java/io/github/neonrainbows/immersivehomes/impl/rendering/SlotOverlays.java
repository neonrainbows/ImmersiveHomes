/*
 * Copyright (c) 2026 neonrainbows
 *
 * This source code is licensed under the MIT license found in the
 * LICENSE file in the root directory of this source tree.
 */

package io.github.neonrainbows.immersivehomes.impl.rendering;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.item.ItemStack;

import java.util.ArrayList;
import java.util.List;

public class SlotOverlays {
    public static final SlotOverlays INSTANCE = new SlotOverlays();
    public final List<SimpleSlotOverlay> overlays = new ArrayList<>();

    public SlotOverlays() {
        overlays.add(new ChargeSlotOverlay());
    }

    public void renderOverlays(GuiGraphics graphics, ItemStack stack, int x, int y) {
        if (Minecraft.getInstance().level == null || !Minecraft.getInstance().level.isClientSide() || Minecraft.getInstance().player == null) {
            return;
        }

        graphics.pose().pushPose();
        graphics.pose().translate(0.0F, 0.0F, 200.0f);
        for (SimpleSlotOverlay overlay : overlays) {
            if (overlay.shouldRender(stack)) {
                overlay.render(graphics, stack, x, y);
            }
        }
        graphics.pose().popPose();
    }
}
