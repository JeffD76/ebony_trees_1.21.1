package net.jeffd76.ebonytrees.worldgen.tree;

import net.jeffd76.ebonytrees.worldgen.ModConfiguredFeatures;
import net.minecraft.world.level.block.grower.TreeGrower;

import java.util.Optional;

public class EbonyTreeGrower {
    public static final TreeGrower EBONY = new TreeGrower(
            "ebony",
            Optional.empty(),
            Optional.of(ModConfiguredFeatures.EBONY_SAPLING_KEY),
            Optional.empty()
    );
}
