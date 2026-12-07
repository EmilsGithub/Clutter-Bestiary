package net.emilsg.clutterbestiary.fabric;

import net.emilsg.clutterbestiary.ClutterBestiary;
import net.emilsg.clutterbestiary.compat.trinkets.TrinketsGliderUse;
import net.emilsg.clutterbestiary.fabric.util.FabricEntitySpawns;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.entity.event.v1.EntityElytraEvents;
import net.minecraft.world.entity.LivingEntity;

public final class ClutterBestiaryFabric implements ModInitializer {

    @Override
    public void onInitialize() {
        ClutterBestiary.init();
        FabricEntitySpawns.register();

        // ALLOW is checked before Trinkets Updated's own trinket-slot glider check, so returning false here blocks it.
        if (ClutterBestiary.IS_TRINKETS_LOADED) {
            EntityElytraEvents.ALLOW.register((LivingEntity livingEntity) -> !TrinketsGliderUse.isFlightBlocked(livingEntity));
        }
    }

}
