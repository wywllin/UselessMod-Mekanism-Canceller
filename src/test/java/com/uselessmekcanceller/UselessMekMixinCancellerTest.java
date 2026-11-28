package com.uselessmekcanceller;

import com.bawnorton.mixinsquared.api.MixinCanceller;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.ServiceLoader;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class UselessMekMixinCancellerTest {

    private final UselessMekMixinCanceller canceller = new UselessMekMixinCanceller();

    @Test
    void cancelsAllCurrentUselessModMekanismMixins() {
        List<String> mekMixins = List.of(
                "com.sorrowmist.useless.mixin.mek.CachedRecipeMixin",
                "com.sorrowmist.useless.mixin.mek.DigitalMinerMixin",
                "com.sorrowmist.useless.mixin.mek.ElectricPumpMixin",
                "com.sorrowmist.useless.mixin.mek.FluidicPlenisherMixin",
                "com.sorrowmist.useless.mixin.mek.FormulaicAssemblicatorMixin",
                "com.sorrowmist.useless.mixin.mek.FuckingPrideHolidayMixin",
                "com.sorrowmist.useless.mixin.mek.MekanismUtilsMixin",
                "com.sorrowmist.useless.mixin.mek.TileComponentEjectorMixin",
                "com.sorrowmist.useless.mixin.mek.TileEntityDigitalMinerMixin",
                "com.sorrowmist.useless.mixin.mek.UpgradeMixin",
                "com.sorrowmist.useless.mixin.mek.UpgradeUtilsMixin"
        );

        for (String mixin : mekMixins) {
            assertTrue(
                    canceller.shouldCancel(List.of("mekanism.common.util.MekanismUtils"), mixin),
                    () -> "Expected mixin to be cancelled: " + mixin
            );
        }
    }

    @Test
    void cancelsFutureMixinsInUselessModMekPackage() {
        assertTrue(canceller.shouldCancel(
                List.of("mekanism.common.SomeTarget"),
                "com.sorrowmist.useless.mixin.mek.sub.FutureMixin"
        ));
    }

    @Test
    void doesNotCancelNonMekMixinsOrInvalidInputs() {
        List<String> nonMekMixins = List.of(
                "com.sorrowmist.useless.mixin.LevelMixin",
                "com.sorrowmist.useless.mixin.ae2.AEProcessingPatternMixin",
                "com.sorrowmist.useless.mixin.mekanism.FakeMixin",
                "com.example.OtherMixin",
                ""
        );

        for (String mixin : nonMekMixins) {
            assertFalse(
                    canceller.shouldCancel(List.of("net.minecraft.world.level.Level"), mixin),
                    () -> "Expected mixin NOT to be cancelled: " + mixin
            );
        }
        assertFalse(canceller.shouldCancel(List.of("mekanism.common.util.MekanismUtils"), null));
    }

    @Test
    void discoversCancellerViaServiceLoader() {
        boolean found = ServiceLoader.load(MixinCanceller.class).stream()
                .map(ServiceLoader.Provider::get)
                .anyMatch(UselessMekMixinCanceller.class::isInstance);
        assertTrue(found, "ServiceLoader should discover UselessMekMixinCanceller");
    }
}
