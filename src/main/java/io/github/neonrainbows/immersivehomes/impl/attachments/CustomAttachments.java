/*
 * Copyright (c) 2026 neonrainbows
 *
 * This source code is licensed under the MIT license found in the
 * LICENSE file in the root directory of this source tree.
 */

package io.github.neonrainbows.immersivehomes.impl.attachments;

import io.github.neonrainbows.immersivehomes.ImmersiveHomes;
import net.minecraft.core.BlockPos;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.function.Supplier;

public class CustomAttachments {
    public static final DeferredRegister<AttachmentType<?>> REGISTRAR = DeferredRegister.create(NeoForgeRegistries.ATTACHMENT_TYPES, ImmersiveHomes.MODID);

    public static final Supplier<AttachmentType<RecallAnchorAttachment>> RECALL_ANCHOR = REGISTRAR.register(
            "recall_anchor",
            () -> AttachmentType.builder(() -> new RecallAnchorAttachment(new BlockPos(0, -999, 0), "minecraft:overworld"))
                    .serialize(RecallAnchorAttachment.CODEC)
                    .sync(RecallAnchorAttachment.STREAM_CODEC)
                    .copyOnDeath()
                    .build()
    );
}
