/*
 * Copyright (c) 2026 neonrainbows
 *
 * This source code is licensed under the MIT license found in the
 * LICENSE file in the root directory of this source tree.
 */

package io.github.neonrainbows.immersivehomes.impl.items;

import io.github.neonrainbows.immersivehomes.impl.managers.ChargeManager;
import io.github.neonrainbows.immersivehomes.impl.managers.RecallManager;
import io.github.neonrainbows.immersivehomes.utility.ColorCache;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import org.jetbrains.annotations.NotNull;

public class RecallMirror extends CustomItem {
    public RecallMirror(Properties properties) {
        super(properties);

        this.customName = Component.translatable("item.immersivehomes.recall_mirror").withStyle(
                Style.EMPTY
                        .withColor(ColorCache.PLEASANT_TEAL));

        MutableComponent component = Component.empty();
        MutableComponent foilText = Component.translatable("text.immersivehomes.upgraded_prefix").withStyle(this.customName.getStyle());

        component.append(foilText);
        component.append(" ");
        component.append(this.customName);

        this.customUpgradeName = component;
        this.requiresChargingComponent = true;
    }

    @Override
    public @NotNull InteractionResultHolder<ItemStack> use(Level level, @NotNull Player user, @NotNull InteractionHand hand) {
        ItemStack stack = user.getItemInHand(hand);

        if (level.isClientSide()) {
            return InteractionResultHolder.pass(stack);
        }

        if (user.isShiftKeyDown()) {
            return InteractionResultHolder.pass(stack);
        }

        if (user instanceof ServerPlayer player) {
            if (!ChargeManager.hasCharge(stack)) {
                player.displayClientMessage(Component.translatable("recall.popup.immersivehomes.no_charge").withColor(ColorCache.WARNING), true);
                return InteractionResultHolder.fail(stack);
            }

            RecallManager.RecallAnswer answer = RecallManager.tryToRecall(player);

            player.displayClientMessage(Component.translatable("recall.popup.immersivehomes." + answer.name().toLowerCase()).withColor(answer == RecallManager.RecallAnswer.DONE ? ColorCache.PLEASANT_TEAL : ColorCache.WARNING), true);

            if (answer == RecallManager.RecallAnswer.DONE) {
                ChargeManager.reduceCharge(stack);
                player.getCooldowns().addCooldown(this, 120);
                return InteractionResultHolder.success(stack);
            } else {
                return InteractionResultHolder.fail(stack);
            }
        }

        return InteractionResultHolder.pass(stack);
    }

    @Override
    public @NotNull InteractionResult useOn(UseOnContext ctx) {
        Player p = ctx.getPlayer();

        if (p == null || ctx.getLevel().isClientSide()) {
            return InteractionResult.PASS;
        }

        if (!p.isShiftKeyDown()) {
            return InteractionResult.PASS;
        }

        if (p instanceof ServerPlayer player) {
            ItemStack stack = player.getItemInHand(ctx.getHand());

            if (!stack.getItem().equals(this)) {
                return InteractionResult.PASS;
            }

            BlockPos pos = ctx.getClickedPos();
            ServerLevel level = (ServerLevel) ctx.getLevel();

            if (level.getBlockState(pos).getBlock().equals(Blocks.LODESTONE)) {
                RecallManager.bindRecall(player, pos);
                player.displayClientMessage(Component.translatable("recall.popup.immersivehomes.set_anchor").withColor(ColorCache.PLEASANT_TEAL), true);
            } else {
                player.displayClientMessage(Component.translatable("recall.popup.immersivehomes.use_hint").withColor(ColorCache.WARNING), true);
            }
        }


        return InteractionResult.PASS;
    }
}
