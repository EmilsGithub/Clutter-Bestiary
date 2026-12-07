package net.emilsg.clutterbestiary.util;

import net.emilsg.clutterbestiary.ClutterBestiary;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.biome.Biome;

public class ModBiomeTags {

    public static final TagKey<Biome> SPAWNS_CRIMSON_NEWTS = create(ClutterBestiary.MOD_ID, "spawns_crimson_newts");
    public static final TagKey<Biome> SPAWNS_WARPED_NEWTS = create(ClutterBestiary.MOD_ID, "spawns_warped_newts");
    public static final TagKey<Biome> SPAWNS_EMBER_TORTOISES = create(ClutterBestiary.MOD_ID, "spawns_ember_tortoises");
    public static final TagKey<Biome> SPAWNS_ECHOFINS = create(ClutterBestiary.MOD_ID, "spawns_echofins");
    public static final TagKey<Biome> SPAWNS_SEAHORSES = create(ClutterBestiary.MOD_ID, "spawns_seahorses");
    public static final TagKey<Biome> SPAWNS_MANTA_RAYS = create(ClutterBestiary.MOD_ID, "spawns_manta_rays");
    public static final TagKey<Biome> SPAWNS_JELLYFISHES = create(ClutterBestiary.MOD_ID, "spawns_jellyfishes");
    public static final TagKey<Biome> SPAWNS_BUTTERFLIES = create(ClutterBestiary.MOD_ID, "spawns_butterflies");
    public static final TagKey<Biome> SPAWNS_CAPYBARAS = create(ClutterBestiary.MOD_ID, "spawns_capybaras");
    public static final TagKey<Biome> SPAWNS_BEAVERS = create(ClutterBestiary.MOD_ID, "spawns_beavers");
    public static final TagKey<Biome> SPAWNS_EMPEROR_PENGUINS = create(ClutterBestiary.MOD_ID, "spawns_emperor_penguins");
    public static final TagKey<Biome> SPAWNS_KIWIS = create(ClutterBestiary.MOD_ID, "spawns_kiwis");
    public static final TagKey<Biome> SPAWNS_CHAMELEONS = create(ClutterBestiary.MOD_ID, "spawns_chameleons");
    public static final TagKey<Biome> SPAWNS_MOSSBLOOMS = create(ClutterBestiary.MOD_ID, "spawns_mossblooms");
    public static final TagKey<Biome> SPAWNS_ABERRANT_MOSSBLOOMS = create(ClutterBestiary.MOD_ID, "spawns_aberrant_mossblooms");
    public static final TagKey<Biome> SPAWNS_KOI = create(ClutterBestiary.MOD_ID, "spawns_koi");
    public static final TagKey<Biome> SPAWNS_DRAGONFLIES = create(ClutterBestiary.MOD_ID, "spawns_dragonflies");
    public static final TagKey<Biome> SPAWNS_POTION_WASPS = create(ClutterBestiary.MOD_ID, "spawns_potion_wasps");
    public static final TagKey<Biome> SPAWNS_BOOPLETS = create(ClutterBestiary.MOD_ID, "spawns_booplets");
    public static final TagKey<Biome> SPAWNS_RIVER_TURTLES = create(ClutterBestiary.MOD_ID, "spawns_river_turtles");
    public static final TagKey<Biome> SPAWNS_COATIS = create(ClutterBestiary.MOD_ID, "spawns_coatis");
    public static final TagKey<Biome> SPAWNS_RED_PANDAS = create(ClutterBestiary.MOD_ID, "spawns_red_pandas");
    public static final TagKey<Biome> SPAWNS_STOATS = create(ClutterBestiary.MOD_ID, "spawns_stoats");
    public static final TagKey<Biome> SPAWNS_CROCODILES = create(ClutterBestiary.MOD_ID, "spawns_crocodiles");
    public static final TagKey<Biome> SPAWNS_CHORUS_BEETLES = create(ClutterBestiary.MOD_ID, "spawns_chorus_beetles");
    public static final TagKey<Biome> SPAWNS_WOODPECKERS = create(ClutterBestiary.MOD_ID, "spawns_woodpeckers");
    public static final TagKey<Biome> SPAWNS_ARROWFISH = create(ClutterBestiary.MOD_ID, "spawns_arrowfish");

    private static TagKey<Biome> create(String namespace, String path) {
        return TagKey.create(Registries.BIOME, Identifier.fromNamespaceAndPath(namespace, path));
    }
}
