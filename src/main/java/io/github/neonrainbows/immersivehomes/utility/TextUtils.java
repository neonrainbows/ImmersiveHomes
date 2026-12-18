/*
 * Copyright (c) 2026 neonrainbows
 *
 * This source code is licensed under the MIT license found in the
 * LICENSE file in the root directory of this source tree.
 */

package io.github.neonrainbows.immersivehomes.utility;

import net.minecraft.network.chat.Component;

public class TextUtils {
    public static Component CHARGE_TEXT = Component.translatable("recall.immersivehomes.charge_tooltip").withColor(ColorCache.PLEASANT_TEAL);
    public static Component UPGRADES_TEXT = Component.translatable("recall.immersivehomes.upgrades_tooltip").withColor(ColorCache.PLEASANT_TEAL);

    public static Component SLASH_TEXT = Component.literal("/").withColor(ColorCache.NEUTRAL);

}
