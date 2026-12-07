package net.emilsg.clutterbestiary.compat.trinkets;

import eu.pb4.trinkets.api.TrinketsApi;
import net.emilsg.clutterbestiary.ClutterBestiary;
import net.emilsg.clutterbestiary.config.Configs;
import net.emilsg.clutterbestiary.config.ModConfigManager;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;

/**
 * Trinkets Updated flies, damages and renders any glider worn in a trinket slot by itself; this only lets the
 * config turn trinket-slot flight off. Trinkets Updated classes are only touched after
 * {@link ClutterBestiary#IS_TRINKETS_LOADED} is checked.
 */
public final class TrinketsGliderUse {

    private TrinketsGliderUse() {
    }

    /**
     * Whether trinket-slot flight is disabled and a trinket-slot glider is the only glider the entity wears.
     */
    public static boolean isFlightBlocked(LivingEntity livingEntity) {
        if (!ClutterBestiary.IS_TRINKETS_LOADED || ModConfigManager.get(Configs.doTrinketsElytraFlight, true)) return false;
        return !hasEquipmentGlider(livingEntity) && hasTrinketGlider(livingEntity);
    }

    private static boolean hasTrinketGlider(LivingEntity livingEntity) {
        return TrinketsApi.getAttachment(livingEntity).isEquipped(TrinketsGliderUse::isUsableGlider, true);
    }

    private static boolean hasEquipmentGlider(LivingEntity livingEntity) {
        for (EquipmentSlot slot : EquipmentSlot.VALUES) {
            if (LivingEntity.canGlideUsing(livingEntity.getItemBySlot(slot), slot)) return true;
        }
        return false;
    }

    private static boolean isUsableGlider(ItemStack stack) {
        return stack.has(DataComponents.GLIDER) && !stack.nextDamageWillBreak();
    }
}
