package com.uselessmekcanceller;

import com.bawnorton.mixinsquared.api.MixinCanceller;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

/**
 * Cancels all Mekanism mixins from UselessMod during Mixin loading so Mekanism keeps its vanilla and addon behavior.
 */
public class UselessMekMixinCanceller implements MixinCanceller {
    public static final String TARGET_MIXIN_PACKAGE_PREFIX = "com.sorrowmist.useless.mixin.mek.";
    private static final Logger LOGGER = LoggerFactory.getLogger("useless_mek_canceller");

    public UselessMekMixinCanceller() {
    }

    @Override
    public boolean shouldCancel(List<String> targetClassNames, String mixinClassName) {
        if (mixinClassName != null && mixinClassName.startsWith(TARGET_MIXIN_PACKAGE_PREFIX)) {
            LOGGER.info("Cancelled UselessMod Mekanism mixin {} targeting {}", mixinClassName, targetClassNames);
            return true;
        }
        return false;
    }
}
