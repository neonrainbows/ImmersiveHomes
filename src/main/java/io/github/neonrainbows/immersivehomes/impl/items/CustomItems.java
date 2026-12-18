/*
 * Copyright (c) 2026 neonrainbows
 *
 * This source code is licensed under the MIT license found in the
 * LICENSE file in the root directory of this source tree.
 */

package io.github.neonrainbows.immersivehomes.impl.items;

import io.github.neonrainbows.immersivehomes.ImmersiveHomes;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class CustomItems {
    public static final DeferredRegister.Items REGISTRAR = DeferredRegister.createItems(ImmersiveHomes.MODID);

    public static final DeferredItem<Item> RECALL_MIRROR = REGISTRAR.registerItem("recall_mirror", RecallMirror::new, new Item.Properties().rarity(Rarity.EPIC).component(DataComponents.MAX_STACK_SIZE, 1));
    public static final DeferredItem<Item> SPAWN_ANCHOR = REGISTRAR.registerItem("spawn_necklace", SpawnNecklace::new, new Item.Properties().rarity(Rarity.EPIC).component(DataComponents.MAX_STACK_SIZE, 1));

}
