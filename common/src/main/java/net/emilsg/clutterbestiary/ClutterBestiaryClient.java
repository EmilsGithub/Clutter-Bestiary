package net.emilsg.clutterbestiary;

import dev.architectury.registry.client.level.entity.EntityModelLayerRegistry;
import dev.architectury.registry.client.level.entity.EntityRendererRegistry;
import dev.architectury.registry.registries.DeferredRegister;
import net.emilsg.clutterbestiary.block.entity.ButterflyBottleBlockEntity;
import net.emilsg.clutterbestiary.block.entity.ModBlockEntityTypes;
import net.emilsg.clutterbestiary.block.entity.renderer.ButterflyBottleBlockEntityRenderer;
import net.emilsg.clutterbestiary.entity.client.BucketEntityVariantProperty;
import net.emilsg.clutterbestiary.entity.ModEntityTypes;
import net.emilsg.clutterbestiary.entity.client.layer.ModModelLayers;
import net.emilsg.clutterbestiary.entity.client.model.*;
import net.emilsg.clutterbestiary.entity.client.render.*;
import net.emilsg.clutterbestiary.menu.ModMenuTypes;
import net.emilsg.clutterbestiary.menu.handler.CoatiScreenHandler;
import net.emilsg.clutterbestiary.menu.screen.CoatiInventoryScreen;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.item.properties.select.SelectItemModelProperty;

public final class ClutterBestiaryClient {
    // Client registry entries must use the same id as the menu type or block entity type they belong to.
    private static final DeferredRegister<MenuScreens.ScreenConstructor<?, ?>> MENU_SCREENS = DeferredRegister.create(ClutterBestiary.MOD_ID, ClientRegistries.MENU_SCREEN);
    private static final DeferredRegister<BlockEntityRendererProvider<?, ?>> BLOCK_ENTITY_RENDERERS = DeferredRegister.create(ClutterBestiary.MOD_ID, ClientRegistries.BLOCK_ENTITY_RENDERER);
    private static final DeferredRegister<SelectItemModelProperty.Type<?, ?>> SELECT_ITEM_MODEL_PROPERTIES = DeferredRegister.create(ClutterBestiary.MOD_ID, ClientRegistries.SELECT_ITEM_MODEL_PROPERTY_TYPE);

    static {
        MENU_SCREENS.register(ModMenuTypes.COATI.getId(), () -> (MenuScreens.ScreenConstructor<CoatiScreenHandler, CoatiInventoryScreen>) CoatiInventoryScreen::new);
        BLOCK_ENTITY_RENDERERS.register(ModBlockEntityTypes.BUTTERFLY_IN_A_BOTTLE.getId(), () -> (BlockEntityRendererProvider<ButterflyBottleBlockEntity, ButterflyBottleBlockEntityRenderer.State>) ButterflyBottleBlockEntityRenderer::new);
        SELECT_ITEM_MODEL_PROPERTIES.register(BucketEntityVariantProperty.ID, () -> BucketEntityVariantProperty.TYPE);
    }

    public static void init() {
        registerEntityRenderers();
        registerEntityModelLayers();
        registerClientRegistryEntries();
    }

    public static void registerClientRegistryEntries() {
        MENU_SCREENS.register();
        BLOCK_ENTITY_RENDERERS.register();
        SELECT_ITEM_MODEL_PROPERTIES.register();
    }

    public static void registerEntityRenderers() {
        EntityRendererRegistry.register(ModEntityTypes.CHAMELEON, ChameleonRenderer::new);
        EntityRendererRegistry.register(ModEntityTypes.BUTTERFLY, ButterflyRenderer::new);
        EntityRendererRegistry.register(ModEntityTypes.BUTTERFLY_LARVA, ButterflyLarvaRenderer::new);
        EntityRendererRegistry.register(ModEntityTypes.CRIMSON_NEWT, CrimsonNewtRenderer::new);
        EntityRendererRegistry.register(ModEntityTypes.WARPED_NEWT, WarpedNewtRenderer::new);
        EntityRendererRegistry.register(ModEntityTypes.BEAVER, BeaverRenderer::new);
        EntityRendererRegistry.register(ModEntityTypes.EMBER_TORTOISE, EmberTortoiseRenderer::new);
        EntityRendererRegistry.register(ModEntityTypes.JELLYFISH, JellyfishRenderer::new);
        EntityRendererRegistry.register(ModEntityTypes.MANTA_RAY, MantaRayRenderer::new);
        EntityRendererRegistry.register(ModEntityTypes.CAPYBARA, CapybaraRenderer::new);
        EntityRendererRegistry.register(ModEntityTypes.ECHOFIN, EchofinRenderer::new);
        EntityRendererRegistry.register(ModEntityTypes.SEAHORSE, SeahorseRenderer::new);
        EntityRendererRegistry.register(ModEntityTypes.KIWI_BIRD, KiwiBirdRenderer::new);
        EntityRendererRegistry.register(ModEntityTypes.MOSSBLOOM, MossbloomRenderer::new);
        EntityRendererRegistry.register(ModEntityTypes.EMPEROR_PENGUIN, EmperorPenguinRenderer::new);
        EntityRendererRegistry.register(ModEntityTypes.POTION_WASP, PotionWaspRenderer::new);
        EntityRendererRegistry.register(ModEntityTypes.POTION_SAC, PotionSacRenderer::new);
        EntityRendererRegistry.register(ModEntityTypes.DRAGONFLY, DragonflyRenderer::new);
        EntityRendererRegistry.register(ModEntityTypes.BOOPLET, BoopletRenderer::new);
        EntityRendererRegistry.register(ModEntityTypes.KOI, KoiRenderer::new);
        EntityRendererRegistry.register(ModEntityTypes.KOI_EGGS, KoiEggsRenderer::new);
        EntityRendererRegistry.register(ModEntityTypes.RIVER_TURTLE, RiverTurtleRenderer::new);
        EntityRendererRegistry.register(ModEntityTypes.COATI, CoatiRenderer::new);
        EntityRendererRegistry.register(ModEntityTypes.RED_PANDA, RedPandaRenderer::new);
        EntityRendererRegistry.register(ModEntityTypes.STOAT, StoatRenderer::new);
        EntityRendererRegistry.register(ModEntityTypes.CROCODILE, CrocodileRenderer::new);
        EntityRendererRegistry.register(ModEntityTypes.CHORUS_BEETLE, ChorusBeetleRenderer::new);
        EntityRendererRegistry.register(ModEntityTypes.WOODPECKER, WoodpeckerRenderer::new);
        EntityRendererRegistry.register(ModEntityTypes.ARROWFISH, ArrowfishRenderer::new);
        EntityRendererRegistry.register(ModEntityTypes.ARROWFISH_PROJECTILE, ArrowfishProjectileRenderer::new);
    }

    public static void registerEntityModelLayers() {
        EntityModelLayerRegistry.register(ModModelLayers.NETHER_NEWT, NetherNewtModel::getTexturedModelData);
        EntityModelLayerRegistry.register(ModModelLayers.BABY_NETHER_NEWT, BabyNetherNewtModel::getTexturedModelData);
        EntityModelLayerRegistry.register(ModModelLayers.BEAVER, BeaverModel::getTexturedModelData);
        EntityModelLayerRegistry.register(ModModelLayers.BABY_BEAVER, BabyBeaverModel::getTexturedModelData);
        EntityModelLayerRegistry.register(ModModelLayers.BUTTERFLY, ButterflyModel::getTexturedModelData);
        EntityModelLayerRegistry.register(ModModelLayers.BUTTERFLY_LARVA, ButterflyLarvaModel::getTexturedModelData);
        EntityModelLayerRegistry.register(ModModelLayers.EMBER_TORTOISE, EmberTortoiseModel::getTexturedModelData);
        EntityModelLayerRegistry.register(ModModelLayers.BABY_EMBER_TORTOISE, BabyEmberTortoiseModel::getTexturedModelData);
        EntityModelLayerRegistry.register(ModModelLayers.JELLYFISH, JellyfishModel::getTexturedModelData);
        EntityModelLayerRegistry.register(ModModelLayers.MANTA_RAY, MantaRayModel::getTexturedModelData);
        EntityModelLayerRegistry.register(ModModelLayers.CAPYBARA, CapybaraModel::getTexturedModelData);
        EntityModelLayerRegistry.register(ModModelLayers.BABY_CAPYBARA, BabyCapybaraModel::getTexturedModelData);
        EntityModelLayerRegistry.register(ModModelLayers.CHAMELEON, ChameleonModel::getTexturedModelData);
        EntityModelLayerRegistry.register(ModModelLayers.BABY_CHAMELEON, BabyChameleonModel::getTexturedModelData);
        EntityModelLayerRegistry.register(ModModelLayers.KIWI_BIRD, KiwiBirdModel::getTexturedModelData);
        EntityModelLayerRegistry.register(ModModelLayers.BABY_KIWI_BIRD, BabyKiwiBirdModel::getTexturedModelData);
        EntityModelLayerRegistry.register(ModModelLayers.MOSSBLOOM, MossbloomModel::getTexturedModelData);
        EntityModelLayerRegistry.register(ModModelLayers.BABY_MOSSBLOOM, BabyMossbloomModel::createBodyLayer);
        EntityModelLayerRegistry.register(ModModelLayers.EMPEROR_PENGUIN, EmperorPenguinModel::getTexturedModelData);
        EntityModelLayerRegistry.register(ModModelLayers.BABY_EMPEROR_PENGUIN, BabyEmperorPenguinModel::getTexturedModelData);
        EntityModelLayerRegistry.register(ModModelLayers.ECHOFIN, EchofinModel::getTexturedModelData);
        EntityModelLayerRegistry.register(ModModelLayers.SEAHORSE, SeahorseModel::getTexturedModelData);
        EntityModelLayerRegistry.register(ModModelLayers.POTION_WASP, PotionWaspModel::getTexturedModelData);
        EntityModelLayerRegistry.register(ModModelLayers.POTION_SAC, PotionSacModel::getTexturedModelData);
        EntityModelLayerRegistry.register(ModModelLayers.DRAGONFLY, DragonflyModel::getTexturedModelData);
        EntityModelLayerRegistry.register(ModModelLayers.BOOPLET, BoopletModel::getTexturedModelData);
        EntityModelLayerRegistry.register(ModModelLayers.KOI_BASE, KoiModel::getTexturedModelData);
        EntityModelLayerRegistry.register(ModModelLayers.KOI_PRIMARY_COLOR, KoiModel::getTexturedModelData);
        EntityModelLayerRegistry.register(ModModelLayers.KOI_SECONDARY_COLOR, KoiModel::getTexturedModelData);
        EntityModelLayerRegistry.register(ModModelLayers.KOI_EGGS, KoiEggsModel::getTexturedModelData);
        EntityModelLayerRegistry.register(ModModelLayers.RIVER_TURTLE, RiverTurtleModel::getTexturedModelData);
        EntityModelLayerRegistry.register(ModModelLayers.BABY_RIVER_TURTLE, BabyRiverTurtleModel::getTexturedModelData);
        EntityModelLayerRegistry.register(ModModelLayers.COATI, CoatiModel::getTexturedModelData);
        EntityModelLayerRegistry.register(ModModelLayers.BABY_COATI, BabyCoatiModel::getTexturedModelData);
        EntityModelLayerRegistry.register(ModModelLayers.RED_PANDA, RedPandaModel::getTexturedModelData);
        EntityModelLayerRegistry.register(ModModelLayers.BABY_RED_PANDA, BabyRedPandaModel::getTexturedModelData);
        EntityModelLayerRegistry.register(ModModelLayers.STOAT, StoatModel::getTexturedModelData);
        EntityModelLayerRegistry.register(ModModelLayers.BABY_STOAT, BabyStoatModel::getTexturedModelData);
        EntityModelLayerRegistry.register(ModModelLayers.CROCODILE, CrocodileModel::getTexturedModelData);
        EntityModelLayerRegistry.register(ModModelLayers.BABY_CROCODILE, BabyCrocodileModel::getTexturedModelData);
        EntityModelLayerRegistry.register(ModModelLayers.CHORUS_BEETLE, ChorusBeetleModel::getTexturedModelData);
        EntityModelLayerRegistry.register(ModModelLayers.WOODPECKER, WoodpeckerModel::getTexturedModelData);
        EntityModelLayerRegistry.register(ModModelLayers.ARROWFISH, ArrowfishModel::getTexturedModelData);
    }
}
