/*
 * Copyright (c) 2026 neonrainbows
 *
 * This source code is licensed under the MIT license found in the
 * LICENSE file in the root directory of this source tree.
 */

package io.github.neonrainbows.immersivehomes.impl.datacomponents;

import io.github.neonrainbows.immersivehomes.ImmersiveHomes;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.Registries;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class CustomDataComponents {
    public static final DeferredRegister.DataComponents REGISTRAR = DeferredRegister.createDataComponents(Registries.DATA_COMPONENT_TYPE, ImmersiveHomes.MODID);

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Charging>> CHARGING = REGISTRAR.registerComponentType(
            "charging",
            builder -> builder
                    .persistent(Charging.CODEC)
                    .networkSynchronized(Charging.STREAM_CODEC)
    );
}
