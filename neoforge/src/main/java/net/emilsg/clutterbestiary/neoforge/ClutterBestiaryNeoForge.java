package net.emilsg.clutterbestiary.neoforge;

import net.emilsg.clutterbestiary.ClutterBestiary;
import net.emilsg.clutterbestiary.ClutterBestiaryClient;
import net.emilsg.clutterbestiary.neoforge.spawns.ModBiomeModifierSerializers;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

@Mod(ClutterBestiary.MOD_ID)
public final class ClutterBestiaryNeoForge {

    public ClutterBestiaryNeoForge(IEventBus modEventBus, Dist dist) {
        ClutterBestiary.init();

        ModBiomeModifierSerializers.REGISTER.register(modEventBus);

        if (dist.isClient()) {
            ClutterBestiaryClient.init();
        }
    }

}
