package com.uselessmekcanceller;

import com.mojang.logging.LogUtils;
import net.neoforged.fml.common.Mod;
import org.slf4j.Logger;

/**
 * Entry point for the UselessMod Mekanism Canceller mod.
 */
@Mod(UselessMekCancellerMod.MOD_ID)
public class UselessMekCancellerMod {
    public static final String MOD_ID = "useless_mek_canceller";
    private static final Logger LOGGER = LogUtils.getLogger();

    public UselessMekCancellerMod() {
        LOGGER.info("UselessMod Mekanism Canceller initialized: all com.sorrowmist.useless.mixin.mek.* mixins are cancelled.");
    }
}
