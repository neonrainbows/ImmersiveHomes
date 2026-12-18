/*
 * Copyright (c) 2026 neonrainbows
 *
 * This source code is licensed under the MIT license found in the
 * LICENSE file in the root directory of this source tree.
 */

package io.github.neonrainbows.immersivehomes.impl.managers;

import io.github.neonrainbows.immersivehomes.impl.attachments.CustomAttachments;
import io.github.neonrainbows.immersivehomes.impl.attachments.RecallAnchorAttachment;
import net.minecraft.core.BlockPos;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.network.ServerGamePacketListenerImpl;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.block.Blocks;

import java.util.concurrent.atomic.AtomicReference;

public class RecallManager {
    public static void bindRecall(ServerPlayer player, BlockPos blockPos) {
        if (player.serverLevel().getBlockState(blockPos).getBlock() == Blocks.LODESTONE) {
            player.setData(CustomAttachments.RECALL_ANCHOR, new RecallAnchorAttachment(blockPos.immutable(), player.serverLevel().dimension().location().toString()));
        }
    }

    public static RecallAnswer tryToRecall(ServerPlayer player) {
        if (!player.hasData(CustomAttachments.RECALL_ANCHOR)) {
            return RecallAnswer.NO_RECALL;
        }

        if (player.getHealth() < (player.getMaxHealth() / 2)) {
            return RecallAnswer.LOW_HEALTH;
        }

        RecallAnchorAttachment attachment = player.getData(CustomAttachments.RECALL_ANCHOR);

        if (attachment.blockPos().getY() <= -999) {
            return RecallAnswer.NO_RECALL;
        }

        ServerGamePacketListenerImpl connection = player.connection;
        MinecraftServer server = player.server;

        AtomicReference<ServerLevel> level = new AtomicReference<>();

        server.getAllLevels().forEach(serverLevel -> {
            if (serverLevel.dimension().location().toString().equals(attachment.level())) {
                level.set(serverLevel);
            }
        });

        if (level.get() == null) {
            return RecallAnswer.LEVEL_MISSING;
        }

        ServerLevel serverLevel = level.get();
        ChunkPos chunkPos = new ChunkPos(attachment.blockPos());

        serverLevel.getChunk(chunkPos.x, chunkPos.z);

        if (!serverLevel.getBlockState(attachment.blockPos()).getBlock().equals(Blocks.LODESTONE)) {
            player.setData(CustomAttachments.RECALL_ANCHOR, new RecallAnchorAttachment(new BlockPos(0, -999, 0), "minecraft:overworld"));
            return RecallAnswer.MISSING_LODESTONE;
        }

        player.setIgnoreFallDamageFromCurrentImpulse(true);
        player.fallDistance = 0;
        player.teleportTo(level.get(), attachment.blockPos().getX() + 0.5, attachment.blockPos().getY() + 1, attachment.blockPos().getZ() + 0.5, 0, 0);
        connection.resetPosition();

        return RecallAnswer.DONE;
    }

    public enum RecallAnswer {
        LOW_HEALTH,
        NO_RECALL,
        MISSING_LODESTONE,
        LEVEL_MISSING,
        DONE
    }
}
