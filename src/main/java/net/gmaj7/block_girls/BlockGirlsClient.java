package net.gmaj7.block_girls;

import net.gmaj7.block_girls.entity.BGEntities;
import net.gmaj7.block_girls.entity.model.BGBaseGirlModel;
import net.gmaj7.block_girls.entity.model.FletchingTableClothingModel;
import net.gmaj7.block_girls.entity.model.GrassBlockClothingModel;
import net.gmaj7.block_girls.entity.render.*;
import net.gmaj7.block_girls.gui.BGMenuTypes;
import net.gmaj7.block_girls.gui.screen.FletchingTableScreen;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;

// This class will not load on dedicated servers. Accessing client side code from here is safe.
@Mod(value = BlockGirls.MODID, dist = Dist.CLIENT)
// You can use EventBusSubscriber to automatically register all static methods in the class annotated with @SubscribeEvent
@EventBusSubscriber(modid = BlockGirls.MODID, value = Dist.CLIENT)
public class BlockGirlsClient {
    public BlockGirlsClient(ModContainer container) {
    }

    @SubscribeEvent
    static void onClientSetup(FMLClientSetupEvent event) {
        EntityRenderers.register(BGEntities.DIRT.get(), DirtRender::new);
        EntityRenderers.register(BGEntities.GRASS_BLOCK.get(), GrassBlockRender::new);
        EntityRenderers.register(BGEntities.DIRT_PATH.get(), DirtPathRender::new);
        EntityRenderers.register(BGEntities.FARMLAND.get(), FarmlandRender::new);
        EntityRenderers.register(BGEntities.FLETCHING_TABLE.get(), FletchingTableRender::new);
        EntityRenderers.register(BGEntities.GIRL_ARROW.get(), GirlArrowRender::new);
    }

    @SubscribeEvent
    public static void registerEntityLayers(EntityRenderersEvent.RegisterLayerDefinitions event){
        event.registerLayerDefinition(BGBaseGirlModel.LAYER_LOCATION, BGBaseGirlModel::createBodyLayer);
        event.registerLayerDefinition(GrassBlockClothingModel.GRASS_BLOCK_CLOTHING, GrassBlockClothingModel::createBodyLayer);
        event.registerLayerDefinition(FletchingTableClothingModel.FLETCHING_TABLE_CLOTHING, FletchingTableClothingModel::createBodyLayer);
    }

    @SubscribeEvent
    public static void registerScreen(RegisterMenuScreensEvent event){
        event.register(BGMenuTypes.FLETCHING_TABLE_MENU.get(), FletchingTableScreen::new);
    }
}
