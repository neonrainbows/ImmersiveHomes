/*
 * Copyright (c) 2026 neonrainbows
 *
 * This source code is licensed under the MIT license found in the
 * LICENSE file in the root directory of this source tree.
 */

package io.github.neonrainbows.immersivehomes.mixin;

import io.github.neonrainbows.immersivehomes.impl.rendering.SlotOverlays;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AbstractContainerScreen.class)
public class AbstractContainerScreenMixin {
    @Inject(method = "renderSlotContents", at = @At(value = "TAIL"))
    public void renderSlotContents(GuiGraphics graphics, ItemStack stack, Slot slot, String countString, CallbackInfo ci) {
        SlotOverlays.INSTANCE.renderOverlays(graphics, stack, slot.x, slot.y);
    }
}
