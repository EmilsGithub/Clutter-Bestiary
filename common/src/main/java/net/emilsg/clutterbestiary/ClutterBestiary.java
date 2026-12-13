package net.emilsg.clutterbestiary;

import dev.architectury.event.events.common.LifecycleEvent;
import dev.architectury.platform.Platform;
import net.emilsg.clutterbestiary.block.ModBlocks;
import net.emilsg.clutterbestiary.block.entity.ModBlockEntityTypes;
import net.emilsg.clutterbestiary.config.ModConfigManager;
import net.emilsg.clutterbestiary.entity.ModCommonEntityAttributeRegistry;
import net.emilsg.clutterbestiary.entity.ModEntityTypes;
import net.emilsg.clutterbestiary.item.ModItems;
import net.emilsg.clutterbestiary.item.dispenser.ModDispenseBehaviors;
import net.emilsg.clutterbestiary.menu.ModMenuTypes;
import net.emilsg.clutterbestiary.network.VersionHandshake;
import net.emilsg.clutterbestiary.sound.ModSoundEvents;
import net.emilsg.clutterbestiary.util.ModAdvancements;
import net.emilsg.clutterbestiary.util.ModItemGroups;
import net.emilsg.clutterbestiary.util.ModUtil;

public final class ClutterBestiary {
    public static final String MOD_ID = "clutterbestiary";
    // Trinkets Updated also provides "trinkets" on Fabric, but not on NeoForge.
    public static final boolean IS_TRINKETS_LOADED = Platform.isModLoaded("trinkets") || Platform.isModLoaded("trinkets_updated");
    public static final boolean IS_CURIOS_LOADED = Platform.isModLoaded("curios");

    public static void init() {
        ModConfigManager.loadConfig();
        LifecycleEvent.SERVER_STARTING.register(server -> ModUtil.buildItemMapsAndLists());
        ModAdvancements.register();
        VersionHandshake.register();

        ModItemGroups.register();
        ModBlocks.register();
        ModItems.register();
        ModDispenseBehaviors.register();

        ModBlockEntityTypes.register();
        ModEntityTypes.register();

        ModSoundEvents.register();

        ModUtil.registerSpawnRestrictions();

        ModMenuTypes.register();

        ModCommonEntityAttributeRegistry.register();

    }
}
