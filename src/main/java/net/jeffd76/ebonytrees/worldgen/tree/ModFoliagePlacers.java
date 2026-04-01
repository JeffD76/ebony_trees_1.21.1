package net.jeffd76.ebonytrees.worldgen.tree;

import net.jeffd76.ebonytrees.EbonyTrees;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.minecraft.core.registries.Registries;

public class ModFoliagePlacers {
    // Since we're using vanilla AcaciaFoliagePlacer, we don't need any custom registrations
    // You can delete this entire file if you want, or keep it empty for future custom placers

    public static final DeferredRegister<net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacerType<?>> FOLIAGE_PLACERS =
            DeferredRegister.create(Registries.FOLIAGE_PLACER_TYPE, EbonyTrees.MOD_ID);

    public static void register(IEventBus eventBus) {
        FOLIAGE_PLACERS.register(eventBus);
    }
}