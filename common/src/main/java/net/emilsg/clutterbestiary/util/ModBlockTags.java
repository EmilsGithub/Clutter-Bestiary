package net.emilsg.clutterbestiary.util;

import net.emilsg.clutterbestiary.ClutterBestiary;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;

public class ModBlockTags {

    public static final TagKey<Block> KIWI_EGG_HATCH_BOOST = create(ClutterBestiary.MOD_ID, "kiwi_egg_hatch_boost");
    public static final TagKey<Block> EMPEROR_PENGUIN_EGG_HATCH_BOOST = create(ClutterBestiary.MOD_ID, "emperor_penguin_egg_hatch_boost");
    public static final TagKey<Block> CROCODILE_EGG_HATCH_BOOST = create(ClutterBestiary.MOD_ID, "crocodile_egg_hatch_boost");

    public static final TagKey<Block> CRIMSON_NEWTS_SPAWN_ON = create(ClutterBestiary.MOD_ID, "crimson_newts_spawn_on");
    public static final TagKey<Block> WARPED_NEWTS_SPAWN_ON = create(ClutterBestiary.MOD_ID, "warped_newts_spawn_on");
    public static final TagKey<Block> EMBER_TORTOISES_SPAWN_ON = create(ClutterBestiary.MOD_ID, "ember_tortoises_spawn_on");
    public static final TagKey<Block> ECHOFINS_SPAWN_ON = create(ClutterBestiary.MOD_ID, "echofins_spawn_on");
    public static final TagKey<Block> BUTTERFLIES_SPAWN_ON = create(ClutterBestiary.MOD_ID, "butterflies_spawn_on");
    public static final TagKey<Block> SEAHORSES_SPAWN_ON = create(ClutterBestiary.MOD_ID, "seahorses_spawn_on");
    public static final TagKey<Block> MANTA_RAYS_SPAWN_ON = create(ClutterBestiary.MOD_ID, "manta_rays_spawn_on");
    public static final TagKey<Block> JELLYFISHES_SPAWN_ON = create(ClutterBestiary.MOD_ID, "jellyfishes_spawn_on");
    public static final TagKey<Block> CAPYBARAS_SPAWN_ON = create(ClutterBestiary.MOD_ID, "capybaras_spawn_on");
    public static final TagKey<Block> BEAVERS_SPAWN_ON = create(ClutterBestiary.MOD_ID, "beavers_spawn_on");
    public static final TagKey<Block> EMPEROR_PENGUINS_SPAWN_ON = create(ClutterBestiary.MOD_ID, "emperor_penguins_spawn_on");
    public static final TagKey<Block> KIWIS_SPAWN_ON = create(ClutterBestiary.MOD_ID, "kiwis_spawn_on");
    public static final TagKey<Block> CHAMELEONS_SPAWN_ON = create(ClutterBestiary.MOD_ID, "chameleons_spawn_on");
    public static final TagKey<Block> MOSSBLOOMS_SPAWN_ON = create(ClutterBestiary.MOD_ID, "mossblooms_spawn_on");
    public static final TagKey<Block> POTION_WASPS_SPAWN_ON = create(ClutterBestiary.MOD_ID, "potion_wasps_spawn_on");
    public static final TagKey<Block> DRAGONFLIES_SPAWN_ON = create(ClutterBestiary.MOD_ID, "dragonflies_spawn_on");
    public static final TagKey<Block> BOOPLETS_SPAWN_ON = create(ClutterBestiary.MOD_ID, "booplets_spawn_on");
    public static final TagKey<Block> KOI_SPAWN_ON = create(ClutterBestiary.MOD_ID, "koi_spawn_on");
    public static final TagKey<Block> RIVER_TURTLES_SPAWN_ON = create(ClutterBestiary.MOD_ID, "river_turtles_spawn_on");
    public static final TagKey<Block> COATIS_SPAWN_ON = create(ClutterBestiary.MOD_ID, "coatis_spawn_on");
    public static final TagKey<Block> RED_PANDAS_SPAWN_ON = create(ClutterBestiary.MOD_ID, "red_pandas_spawn_on");
    public static final TagKey<Block> STOATS_SPAWN_ON = create(ClutterBestiary.MOD_ID, "stoats_spawn_on");
    public static final TagKey<Block> CROCODILES_SPAWN_ON = create(ClutterBestiary.MOD_ID, "crocodiles_spawn_on");
    public static final TagKey<Block> CHORUS_BEETLES_SPAWN_ON = create(ClutterBestiary.MOD_ID, "chorus_beetles_spawn_on");
    public static final TagKey<Block> WOODPECKERS_SPAWN_ON = create(ClutterBestiary.MOD_ID, "woodpeckers_spawn_on");
    public static final TagKey<Block> ARROWFISH_SPAWN_ON = create(ClutterBestiary.MOD_ID, "arrowfish_spawn_on");

    public static final TagKey<Block> NATURAL_LOGS = create("c", "natural_logs");
    public static final TagKey<Block> NATURAL_WOODS = create("c", "natural_woods");
    public static final TagKey<Block> STRIPPED_WOODS = create("c", "stripped_woods");
    public static final TagKey<Block> STRIPPED_LOGS = create("c", "stripped_logs");

    private static TagKey<Block> create(String namespace, String path) {
        return TagKey.create(BuiltInRegistries.BLOCK.key(), Identifier.fromNamespaceAndPath(namespace, path));
    }
}
