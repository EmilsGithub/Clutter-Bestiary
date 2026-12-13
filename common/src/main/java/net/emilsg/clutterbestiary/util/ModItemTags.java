package net.emilsg.clutterbestiary.util;

import net.emilsg.clutterbestiary.ClutterBestiary;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

public class ModItemTags {

    public static final TagKey<Item> C_SEEDS = create("c", "seeds");
    public static final TagKey<Item> C_ENTITY_WATER_BUCKETS = create("c", "buckets/entity_water");
    public static final TagKey<Item> C_ELYTRA = create("c", "elytra");
    public static final TagKey<Item> C_RAW_MEAT_FOODS = create("c", "foods/raw_meat");
    public static final TagKey<Item> C_COOKED_MEAT_FOODS = create("c", "foods/cooked_meat");
    public static final TagKey<Item> C_FOOD_POISONING_FOODS = create("c", "foods/food_poisoning");

    public static final TagKey<Item> RED_PANDA_BREEDING_FOOD = create(ClutterBestiary.MOD_ID, "red_panda_breeding_food");
    public static final TagKey<Item> RED_PANDA_CRAVINGS = create(ClutterBestiary.MOD_ID, "red_panda_cravings");

    private static TagKey<Item> create(String namespace, String path) {
        return TagKey.create(BuiltInRegistries.ITEM.key(), Identifier.fromNamespaceAndPath(namespace, path));
    }
}
