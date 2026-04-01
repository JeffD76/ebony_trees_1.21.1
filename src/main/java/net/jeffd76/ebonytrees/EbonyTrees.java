package net.jeffd76.ebonytrees;

import com.mojang.logging.LogUtils;
import net.jeffd76.ebonytrees.block.ModBlocks;
import net.jeffd76.ebonytrees.block.entity.ModBlockEntities;
import net.jeffd76.ebonytrees.entity.ModEntities;
import net.jeffd76.ebonytrees.entity.client.ModBoatRenderer;
import net.jeffd76.ebonytrees.item.ModCreativeModeTabs;
import net.jeffd76.ebonytrees.item.ModItems;
import net.jeffd76.ebonytrees.loot.ModLootModifiers;
import net.jeffd76.ebonytrees.recipe.ModRecipes;
import net.jeffd76.ebonytrees.util.ModWoodTypes;
import net.jeffd76.ebonytrees.worldgen.tree.ModFoliagePlacers;
import net.jeffd76.ebonytrees.worldgen.tree.ModTrunkPlacerTypes;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.server.ServerStartingEvent;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import org.slf4j.Logger;

// The value here should match an entry in the META-INF/mods.toml file
@Mod(EbonyTrees.MOD_ID)
public class EbonyTrees {

    public static final String MOD_ID = "ebonytrees";
    public static final Logger LOGGER = LogUtils.getLogger();

    public EbonyTrees(IEventBus modEventBus)
    {
        ModCreativeModeTabs.register(modEventBus);

        ModItems.register(modEventBus);
        ModBlocks.register(modEventBus);

        ModLootModifiers.register(modEventBus);

        ModBlockEntities.register(modEventBus);

        ModRecipes.register(modEventBus);

        ModEntities.register(modEventBus);
        ModTrunkPlacerTypes.register(modEventBus);

        ModFoliagePlacers.register(modEventBus);

        modEventBus.addListener(this::commonSetup);

        NeoForge.EVENT_BUS.register(this);

    }

    private void commonSetup(final FMLCommonSetupEvent event) {


    }

    // You can use SubscribeEvent and let the Event Bus discover methods to call
    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {

    }

    @EventBusSubscriber(modid = MOD_ID, value = Dist.CLIENT)
    public static class ClientModEvents {
        @SubscribeEvent
        public static void onClientSetup(FMLClientSetupEvent event) {
            Sheets.addWoodType(ModWoodTypes.EBONY);

            EntityRenderers.register(ModEntities.MOD_BOAT.get(), pContext -> new ModBoatRenderer(pContext, false));
            EntityRenderers.register(ModEntities.MOD_CHEST_BOAT.get(), pContext -> new ModBoatRenderer(pContext, true));
        }
    }
}
