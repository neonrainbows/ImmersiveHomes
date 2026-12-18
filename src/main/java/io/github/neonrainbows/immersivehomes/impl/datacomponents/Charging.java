/*
 * Copyright (c) 2026 neonrainbows
 *
 * This source code is licensed under the MIT license found in the
 * LICENSE file in the root directory of this source tree.
 */

package io.github.neonrainbows.immersivehomes.impl.datacomponents;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;

public record Charging(int charge, int upgrades) {
    public static final Codec<Charging> CODEC = RecordCodecBuilder.create(instance ->
            instance.group(
                    Codec.INT.fieldOf("charge").forGetter(Charging::charge),
                    Codec.INT.fieldOf("upgrades").forGetter(Charging::upgrades)
            ).apply(instance, Charging::new)
    );
    public static final StreamCodec<ByteBuf, Charging> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.INT, Charging::charge,
            ByteBufCodecs.INT, Charging::upgrades,
            Charging::new
    );
}
