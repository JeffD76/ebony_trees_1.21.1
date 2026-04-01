package net.jeffd76.ebonytrees.datagen;

import net.jeffd76.ebonytrees.EbonyTrees;
import net.jeffd76.ebonytrees.block.ModBlocks;
import net.jeffd76.ebonytrees.item.ModItems;
import net.jeffd76.ebonytrees.util.ModTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class ModItemTagGenerator extends ItemTagsProvider {
    public ModItemTagGenerator(PackOutput p_275343_, CompletableFuture<HolderLookup.Provider> p_275729_, CompletableFuture<TagLookup<Block>> p_275322_, @Nullable ExistingFileHelper existingFileHelper) {
        super(p_275343_, p_275729_, p_275322_, EbonyTrees.MOD_ID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider pProvider) {

        // Custom mod tag - single source of truth for all ebony logs
        copy(ModTags.Blocks.EBONY_LOGS, ModTags.Items.EBONY_LOGS);

        // Log tags
        copy(BlockTags.LOGS, ItemTags.LOGS);
        copy(BlockTags.LOGS_THAT_BURN, ItemTags.LOGS_THAT_BURN);

        // Planks
        copy(BlockTags.PLANKS, ItemTags.PLANKS);

        // Leaves
        copy(BlockTags.LEAVES, ItemTags.LEAVES);
        this.tag(ItemTags.create(ResourceLocation.fromNamespaceAndPath("c", "leaves")))
                .add(ModBlocks.EBONY_LEAVES.get().asItem());

        // Saplings
        copy(BlockTags.SAPLINGS, ItemTags.SAPLINGS);
        this.tag(ItemTags.create(ResourceLocation.fromNamespaceAndPath("c", "saplings")))
                .add(ModBlocks.EBONY_SAPLING.get().asItem());

        // Fences
        copy(BlockTags.FENCE_GATES, ItemTags.FENCE_GATES);
        this.tag(ItemTags.create(ResourceLocation.fromNamespaceAndPath("c", "fence_gates")))
                .add(ModBlocks.EBONY_FENCE_GATE.get().asItem());
        this.tag(ItemTags.create(ResourceLocation.fromNamespaceAndPath("c", "fence_gates/wooden")))
                .add(ModBlocks.EBONY_FENCE_GATE.get().asItem());

        // Doors and trapdoors
        copy(BlockTags.DOORS, ItemTags.DOORS);
        copy(BlockTags.WOODEN_DOORS, ItemTags.WOODEN_DOORS);
        copy(BlockTags.TRAPDOORS, ItemTags.TRAPDOORS);
        copy(BlockTags.WOODEN_TRAPDOORS, ItemTags.WOODEN_TRAPDOORS);

        // Stairs and slabs
        copy(BlockTags.STAIRS, ItemTags.STAIRS);
        copy(BlockTags.WOODEN_STAIRS, ItemTags.WOODEN_STAIRS);
        copy(BlockTags.SLABS, ItemTags.SLABS);
        copy(BlockTags.WOODEN_SLABS, ItemTags.WOODEN_SLABS);

        // Buttons and pressure plates
        copy(BlockTags.BUTTONS, ItemTags.BUTTONS);
        copy(BlockTags.WOODEN_BUTTONS, ItemTags.WOODEN_BUTTONS);
        copy(BlockTags.WOODEN_PRESSURE_PLATES, ItemTags.WOODEN_PRESSURE_PLATES);

        // Signs
        this.tag(ItemTags.SIGNS)
                .add(ModItems.EBONY_SIGN.get());
        this.tag(ItemTags.HANGING_SIGNS)
                .add(ModItems.EBONY_HANGING_SIGN.get());

        // Boats
        this.tag(ItemTags.BOATS)
                .add(ModItems.EBONY_BOAT.get());
        this.tag(ItemTags.CHEST_BOATS)
                .add(ModItems.EBONY_CHEST_BOAT.get());
    }
}