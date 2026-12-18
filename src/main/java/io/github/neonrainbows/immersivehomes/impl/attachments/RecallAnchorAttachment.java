/*
 * Copyright (c) 2026 neonrainbows
 *
 * This source code is licensed under the MIT license found in the
 * LICENSE file in the root directory of this source tree.
 */

package io.github.neonrainbows.immersivehomes.impl.attachments;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;

public record RecallAnchorAttachment(BlockPos blockPos, String level) {
    public static final Codec<RecallAnchorAttachment> CODEC = RecordCodecBuilder.create(instance ->
            instance.group(
                    BlockPos.CODEC.fieldOf("blockPos").forGetter(RecallAnchorAttachment::blockPos),
                    Codec.STRING.fieldOf("level").forGetter(RecallAnchorAttachment::level)
            ).apply(instance, RecallAnchorAttachment::new)
    );

    public static final StreamCodec<RegistryFriendlyByteBuf, RecallAnchorAttachment> STREAM_CODEC = StreamCodec.composite(
            BlockPos.STREAM_CODEC,
            RecallAnchorAttachment::blockPos,
            ByteBufCodecs.STRING_UTF8,
            RecallAnchorAttachment::level,
            RecallAnchorAttachment::new
    );
}