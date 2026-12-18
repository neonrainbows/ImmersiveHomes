/*
 * Copyright (c) 2026 neonrainbows
 *
 * This source code is licensed under the MIT license found in the
 * LICENSE file in the root directory of this source tree.
 */

package io.github.neonrainbows.immersivehomes;

import io.github.neonrainbows.immersivehomes.impl.attachments.CustomAttachments;
import io.github.neonrainbows.immersivehomes.impl.datacomponents.CustomDataComponents;
import io.github.neonrainbows.immersivehomes.impl.items.CustomItems;
import io.github.neonrainbows.immersivehomes.impl.managers.ChargeManager;
import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Mod(ImmersiveHomes.MODID)
public class ImmersiveHomes {
    public static final String MODID = "immersivehomes";
    public static final Logger LOGGER = LoggerFactory.getLogger("ImmersiveHomes");

    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(MODID);


    public ImmersiveHomes(IEventBus modEventBus, ModContainer modContainer) {
        modEventBus.addListener(this::commonSetup);

        BLOCKS.register(modEventBus);
        CustomDataComponents.REGISTRAR.register(modEventBus);
        CustomAttachments.REGISTRAR.register(modEventBus);
        CustomItems.REGISTRAR.register(modEventBus);

        NeoForge.EVENT_BUS.register(new ChargeManager());

        modEventBus.addListener(this::addCreative);

        modContainer.registerConfig(ModConfig.Type.SERVER, Config.SPEC);
    }

    private void commonSetup(final FMLCommonSetupEvent event) {
        LOGGER.info("Immersive homes has loaded.");
        LOGGER.info("Ooooo~");
    }

    private void addCreative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
            event.accept(CustomItems.RECALL_MIRROR);
            event.accept(CustomItems.SPAWN_ANCHOR);
        }
    }
}
