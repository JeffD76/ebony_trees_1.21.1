package net.jeffd76.ebonytrees.worldgen;

import net.jeffd76.ebonytrees.EbonyTrees;
import net.jeffd76.ebonytrees.block.ModBlocks;
import net.jeffd76.ebonytrees.worldgen.tree.custom.EbonyTrunkPlacer;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.TreeConfiguration;
import net.minecraft.world.level.levelgen.feature.featuresize.TwoLayersFeatureSize;
import net.minecraft.world.level.levelgen.feature.foliageplacers.AcaciaFoliagePlacer;
import net.minecraft.world.level.levelgen.feature.foliageplacers.BlobFoliagePlacer;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;

public class ModConfiguredFeatures {

    // World generation version - with roots
    public static final ResourceKey<ConfiguredFeature<?, ?>> EBONY_WORLDGEN_KEY = registerKey("ebony_worldgen");

    // Sapling version - without roots
    public static final ResourceKey<ConfiguredFeature<?, ?>> EBONY_SAPLING_KEY = registerKey("ebony_sapling");

    public static void bootstrap(BootstrapContext<ConfiguredFeature<?, ?>> context) {

        // World generation ebony tree - with roots (isWorldGen = true)
        register(context, EBONY_WORLDGEN_KEY, Feature.TREE, new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(ModBlocks.EBONY_LOG.get()),
                new EbonyTrunkPlacer(8, 4, 3, true), // isWorldGen = true

                BlockStateProvider.simple(ModBlocks.EBONY_LEAVES.get()),
                new AcaciaFoliagePlacer(
                        ConstantInt.of(3),          // radius
                        ConstantInt.of(1)          // offset
                ),

                new TwoLayersFeatureSize(1, 0, 2)).build());

        // Sapling ebony tree - without roots (isWorldGen = false)
        register(context, EBONY_SAPLING_KEY, Feature.TREE, new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(ModBlocks.EBONY_LOG.get()),
                new EbonyTrunkPlacer(8, 4, 3, false), // isWorldGen = false

                BlockStateProvider.simple(ModBlocks.EBONY_LEAVES.get()),
                new AcaciaFoliagePlacer(
                        ConstantInt.of(3),          // radius
                        ConstantInt.of(1)          // offset
                ),

                new TwoLayersFeatureSize(1, 0, 2)).build());
    }

    public static ResourceKey<ConfiguredFeature<?, ?>> registerKey(String name) {
        return ResourceKey.create(Registries.CONFIGURED_FEATURE, ResourceLocation.fromNamespaceAndPath(EbonyTrees.MOD_ID, name));
    }

    private static <FC extends FeatureConfiguration, F extends Feature<FC>> void register(
            BootstrapContext<ConfiguredFeature<?, ?>> context,
            ResourceKey<ConfiguredFeature<?, ?>> key, F feature, FC configuration) {
        context.register(key, new ConfiguredFeature<>(feature, configuration));
    }
}