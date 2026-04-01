package net.jeffd76.ebonytrees.datagen;

import net.jeffd76.ebonytrees.EbonyTrees;
import net.jeffd76.ebonytrees.block.ModBlocks;
import net.jeffd76.ebonytrees.util.ModTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagGenerator extends BlockTagsProvider {
    public ModBlockTagGenerator(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, EbonyTrees.MOD_ID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider pProvider) {

        // Custom mod tag - single source of truth for all ebony logs
        this.tag(ModTags.Blocks.EBONY_LOGS)
                .add(ModBlocks.EBONY_LOG.get())
                .add(ModBlocks.EBONY_WOOD.get())
                .add(ModBlocks.STRIPPED_EBONY_LOG.get())
                .add(ModBlocks.STRIPPED_EBONY_WOOD.get());

        // Log tags - reference custom tag instead of repeating all four
        this.tag(BlockTags.LOGS)
                .addTag(ModTags.Blocks.EBONY_LOGS);
        this.tag(BlockTags.LOGS_THAT_BURN)
                .addTag(ModTags.Blocks.EBONY_LOGS);

        // Planks
        this.tag(BlockTags.PLANKS)
                .add(ModBlocks.EBONY_PLANKS.get());

        // Leaves
        this.tag(BlockTags.LEAVES)
                .add(ModBlocks.EBONY_LEAVES.get());
        this.tag(BlockTags.create(ResourceLocation.fromNamespaceAndPath("c", "leaves")))
                .add(ModBlocks.EBONY_LEAVES.get());

        // Saplings
        this.tag(BlockTags.SAPLINGS)
                .add(ModBlocks.EBONY_SAPLING.get());
        this.tag(BlockTags.create(ResourceLocation.fromNamespaceAndPath("c", "saplings")))
                .add(ModBlocks.EBONY_SAPLING.get());

        // Fences
        this.tag(BlockTags.FENCES)
                .add(ModBlocks.EBONY_FENCE.get());
        this.tag(BlockTags.WOODEN_FENCES)
                .add(ModBlocks.EBONY_FENCE.get());
        this.tag(BlockTags.FENCE_GATES)
                .add(ModBlocks.EBONY_FENCE_GATE.get());
        this.tag(BlockTags.create(ResourceLocation.fromNamespaceAndPath("c", "fence_gates")))
                .add(ModBlocks.EBONY_FENCE_GATE.get());
        this.tag(BlockTags.create(ResourceLocation.fromNamespaceAndPath("c", "fence_gates/wooden")))
                .add(ModBlocks.EBONY_FENCE_GATE.get());

        // Doors and trapdoors
        this.tag(BlockTags.DOORS)
                .add(ModBlocks.EBONY_DOOR.get());
        this.tag(BlockTags.WOODEN_DOORS)
                .add(ModBlocks.EBONY_DOOR.get());
        this.tag(BlockTags.TRAPDOORS)
                .add(ModBlocks.EBONY_TRAPDOOR.get());
        this.tag(BlockTags.WOODEN_TRAPDOORS)
                .add(ModBlocks.EBONY_TRAPDOOR.get());

        // Stairs and slabs
        this.tag(BlockTags.STAIRS)
                .add(ModBlocks.EBONY_STAIRS.get());
        this.tag(BlockTags.WOODEN_STAIRS)
                .add(ModBlocks.EBONY_STAIRS.get());
        this.tag(BlockTags.SLABS)
                .add(ModBlocks.EBONY_SLAB.get());
        this.tag(BlockTags.WOODEN_SLABS)
                .add(ModBlocks.EBONY_SLAB.get());

        // Buttons and pressure plates
        this.tag(BlockTags.BUTTONS)
                .add(ModBlocks.EBONY_BUTTON.get());
        this.tag(BlockTags.WOODEN_BUTTONS)
                .add(ModBlocks.EBONY_BUTTON.get());
        this.tag(BlockTags.WOODEN_PRESSURE_PLATES)
                .add(ModBlocks.EBONY_PRESSURE_PLATE.get());

        // Tool tags
        this.tag(BlockTags.MINEABLE_WITH_AXE)
                .add(ModBlocks.EBONY_LOG.get())
                .add(ModBlocks.EBONY_WOOD.get())
                .add(ModBlocks.STRIPPED_EBONY_LOG.get())
                .add(ModBlocks.STRIPPED_EBONY_WOOD.get())
                .add(ModBlocks.EBONY_PLANKS.get())
                .add(ModBlocks.EBONY_STAIRS.get())
                .add(ModBlocks.EBONY_SLAB.get())
                .add(ModBlocks.EBONY_FENCE.get())
                .add(ModBlocks.EBONY_FENCE_GATE.get())
                .add(ModBlocks.EBONY_DOOR.get())
                .add(ModBlocks.EBONY_TRAPDOOR.get())
                .add(ModBlocks.EBONY_BUTTON.get())
                .add(ModBlocks.EBONY_PRESSURE_PLATE.get());
        this.tag(BlockTags.MINEABLE_WITH_HOE)
                .add(ModBlocks.EBONY_LEAVES.get());

        // Signs
        this.tag(BlockTags.STANDING_SIGNS)
                .add(ModBlocks.EBONY_SIGN.get());
        this.tag(BlockTags.WALL_SIGNS)
                .add(ModBlocks.EBONY_WALL_SIGN.get());
        this.tag(BlockTags.CEILING_HANGING_SIGNS)
                .add(ModBlocks.EBONY_HANGING_SIGN.get());
        this.tag(BlockTags.WALL_HANGING_SIGNS)
                .add(ModBlocks.EBONY_WALL_HANGING_SIGN.get());
    }
}