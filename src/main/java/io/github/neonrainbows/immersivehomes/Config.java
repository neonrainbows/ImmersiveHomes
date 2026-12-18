/*
 * Copyright (c) 2026 neonrainbows
 *
 * This source code is licensed under the MIT license found in the
 * LICENSE file in the root directory of this source tree.
 */

package io.github.neonrainbows.immersivehomes;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.config.ModConfigEvent;
import net.neoforged.neoforge.common.ModConfigSpec;

@EventBusSubscriber(modid = ImmersiveHomes.MODID)
public class Config {
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder().comment("TP Items refers to Spawn Anchors and Recall Mirrors").comment("These TP Items are charged with ender eyes.");

    private static final ModConfigSpec.IntValue MAX_CHARGE = BUILDER.comment("Max charge for TP Items.").defineInRange("maxCharge", 12, 1, 32);
    private static final ModConfigSpec.BooleanValue UPGRADING = BUILDER.comment("Allows you to upgrade TP Items with the same item.").define("upgrading", true);
    private static final ModConfigSpec.IntValue MAX_UPGRADES = BUILDER.comment("Max upgrades for TP Items.").defineInRange("maxUpgrades", 5, 1, 5);
    private static final ModConfigSpec.IntValue CHARGE_PER_UPGRADE = BUILDER.comment("Extra charges per upgrade.").defineInRange("chargePerUpgrade", 4, 1, 16);

    static final ModConfigSpec SPEC = BUILDER.build();

    public static int maxCharge;
    public static boolean upgrading;
    public static int maxUpgrades;
    public static int chargePerUpgrade;

    @SubscribeEvent
    static void onLoading(final ModConfigEvent.Loading event) {
        fillConfig();
    }

    @SubscribeEvent
    static void onReloading(final ModConfigEvent.Reloading event) {
        fillConfig();
    }

    private static void fillConfig() {
        maxCharge = MAX_CHARGE.get();
        upgrading = UPGRADING.get();
        maxUpgrades = MAX_UPGRADES.get();
        chargePerUpgrade = CHARGE_PER_UPGRADE.get();
    }
}
