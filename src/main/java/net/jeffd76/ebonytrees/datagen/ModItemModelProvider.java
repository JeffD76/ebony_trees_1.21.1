package net.jeffd76.ebonytrees.datagen;

import net.jeffd76.ebonytrees.EbonyTrees;
import net.jeffd76.ebonytrees.block.ModBlocks;
import net.jeffd76.ebonytrees.item.ModItems;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.client.model.generators.ItemModelBuilder;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.minecraft.core.registries.BuiltInRegistries;

public class ModItemModelProvider extends ItemModelProvider {
    public ModItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, EbonyTrees.MOD_ID, existingFileHelper);
    }

    @Override
    protected void registerModels() {

        simpleBlockItem(ModBlocks.EBONY_DOOR);

        fenceItem(ModBlocks.EBONY_FENCE, ModBlocks.EBONY_PLANKS);
        buttonItem(ModBlocks.EBONY_BUTTON, ModBlocks.EBONY_PLANKS);

        evenSimplerBlockItem(ModBlocks.EBONY_STAIRS);
        evenSimplerBlockItem(ModBlocks.EBONY_SLAB);
        evenSimplerBlockItem(ModBlocks.EBONY_PRESSURE_PLATE);
        evenSimplerBlockItem(ModBlocks.EBONY_FENCE_GATE);

        trapdoorItem(ModBlocks.EBONY_TRAPDOOR);

        simpleItem(ModItems.EBONY_SIGN);
        simpleItem(ModItems.EBONY_HANGING_SIGN);

        simpleItem(ModItems.EBONY_BOAT);
        simpleItem(ModItems.EBONY_CHEST_BOAT);

        saplingItem(ModBlocks.EBONY_SAPLING);

    }

    private ItemModelBuilder saplingItem(DeferredHolder<Block, ? extends Block> item) {
        return withExistingParent(BuiltInRegistries.BLOCK.getKey(item.get()).getPath(),
                ResourceLocation.fromNamespaceAndPath("minecraft", "item/generated")).texture("layer0",
                ResourceLocation.fromNamespaceAndPath(EbonyTrees.MOD_ID, "block/" + BuiltInRegistries.BLOCK.getKey(item.get()).getPath()));
    }

    public void evenSimplerBlockItem(DeferredHolder<Block, ? extends Block> block) {
        this.withExistingParent(EbonyTrees.MOD_ID + ":" + BuiltInRegistries.BLOCK.getKey(block.get()).getPath(),
                modLoc("block/" + BuiltInRegistries.BLOCK.getKey(block.get()).getPath()));
    }

    public void trapdoorItem(DeferredHolder<Block, ? extends Block> block) {
        this.withExistingParent(BuiltInRegistries.BLOCK.getKey(block.get()).getPath(),
                modLoc("block/" + BuiltInRegistries.BLOCK.getKey(block.get()).getPath() + "_bottom"));
    }

    public void fenceItem(DeferredHolder<Block, ? extends Block> block, DeferredHolder<Block, ? extends Block> baseBlock) {
        this.withExistingParent(BuiltInRegistries.BLOCK.getKey(block.get()).getPath(), mcLoc("block/fence_inventory"))
                .texture("texture", ResourceLocation.fromNamespaceAndPath(EbonyTrees.MOD_ID, "block/" + BuiltInRegistries.BLOCK.getKey(baseBlock.get()).getPath()));
    }

    public void buttonItem(DeferredHolder<Block, ? extends Block> block, DeferredHolder<Block, ? extends Block> baseBlock) {
        this.withExistingParent(BuiltInRegistries.BLOCK.getKey(block.get()).getPath(), mcLoc("block/button_inventory"))
                .texture("texture", ResourceLocation.fromNamespaceAndPath(EbonyTrees.MOD_ID, "block/" + BuiltInRegistries.BLOCK.getKey(baseBlock.get()).getPath()));
    }

    private ItemModelBuilder simpleBlockItem(DeferredHolder<Block, ? extends Block> item) {
        return withExistingParent(BuiltInRegistries.BLOCK.getKey(item.get()).getPath(),
                ResourceLocation.fromNamespaceAndPath("minecraft", "item/generated")).texture("layer0",
                ResourceLocation.fromNamespaceAndPath(EbonyTrees.MOD_ID, "item/" + BuiltInRegistries.BLOCK.getKey(item.get()).getPath()));
    }

    private ItemModelBuilder simpleItem(DeferredHolder<Item, ? extends Item> item) {
        return withExistingParent(BuiltInRegistries.ITEM.getKey(item.get()).getPath(),
                ResourceLocation.fromNamespaceAndPath("minecraft", "item/generated")).texture("layer0",
                ResourceLocation.fromNamespaceAndPath(EbonyTrees.MOD_ID, "item/" + BuiltInRegistries.ITEM.getKey(item.get()).getPath()));
    }
}
