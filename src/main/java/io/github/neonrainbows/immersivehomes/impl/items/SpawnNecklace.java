/*
 * Copyright (c) 2026 neonrainbows
 *
 * This source code is licensed under the MIT license found in the
 * LICENSE file in the root directory of this source tree.
 */

package io.github.neonrainbows.immersivehomes.impl.items;

import io.github.neonrainbows.immersivehomes.impl.managers.ChargeManager;
import io.github.neonrainbows.immersivehomes.utility.ColorCache;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.network.ServerGamePacketListenerImpl;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;

public class SpawnNecklace extends CustomItem {
    public SpawnNecklace(Properties properties) {
        super(properties);

        this.customName = Component.translatable("item.immersivehomes.spawn_necklace").withStyle(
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

        boolean isOverworld = level.dimension().equals(Level.OVERWORLD);


        if (level.isClientSide()) {
            return InteractionResultHolder.pass(stack);
        }

        if (user instanceof ServerPlayer player) {
            if (!isOverworld) {
                user.displayClientMessage(Component.translatable("recall.popup.immersivehomes.overworld_locked").withColor(ColorCache.WARNING), true);
                return InteractionResultHolder.fail(stack);
            }

            if (!ChargeManager.hasCharge(stack)) {
                user.displayClientMessage(Component.translatable("recall.popup.immersivehomes.no_charge").withColor(ColorCache.WARNING), true);
                return InteractionResultHolder.fail(stack);
            }

            ChargeManager.reduceCharge(stack);

            ServerGamePacketListenerImpl connection = player.connection;
            MinecraftServer server = player.server;

            BlockPos spawnPos = server.getLevel(Level.OVERWORLD).getSharedSpawnPos();

            player.getCooldowns().addCooldown(this, 120);
            player.setIgnoreFallDamageFromCurrentImpulse(true);
            player.fallDistance = 0;
            player.teleportTo(spawnPos.getX(), spawnPos.getY(), spawnPos.getZ());
            connection.resetPosition();

            player.displayClientMessage(Component.translatable("recall.popup.immersivehomes.spawn").withColor(ColorCache.PLEASANT_TEAL), true);
        }

        return InteractionResultHolder.success(stack);
    }
}
