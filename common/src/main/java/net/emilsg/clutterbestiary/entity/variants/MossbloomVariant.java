package net.emilsg.clutterbestiary.entity.variants;

import net.emilsg.clutterbestiary.ClutterBestiary;
import net.minecraft.resources.Identifier;
import net.minecraft.util.RandomSource;
import org.jetbrains.annotations.Nullable;

public enum MossbloomVariant {
    HORNED("horned", true, false, true),
    FLOWERING("flowering", false, false, false),
    ABERRANT_HORNED("aberrant_horned", true, true, true),
    ABERRANT_FLOWERING("aberrant_flowering", false, true, false);

    private static final MossbloomVariant[] VARIANTS = values();

    private final String name;
    private final boolean horned;
    private final boolean aberrant;
    private final String id;
    private final Identifier textureLocation;
    private final Identifier babyTextureLocation;
    @Nullable
    private final Identifier emissiveTextureLocation;

    MossbloomVariant(String name, boolean horned, boolean aberrant, boolean shouldGlow) {
        this.name = name;
        this.horned = horned;
        this.aberrant = aberrant;
        this.id = ClutterBestiary.MOD_ID + ":" + name;
        this.textureLocation = Identifier.fromNamespaceAndPath(ClutterBestiary.MOD_ID, "textures/entity/mossbloom/" + name + "_mossbloom.png");
        this.babyTextureLocation = Identifier.fromNamespaceAndPath(ClutterBestiary.MOD_ID, "textures/entity/mossbloom/baby_" + name + "_mossbloom.png");
        this.emissiveTextureLocation = shouldGlow
                ? Identifier.fromNamespaceAndPath(ClutterBestiary.MOD_ID, "textures/entity/mossbloom/" + name + "_mossbloom_emissive.png")
                : null;
    }

    public static MossbloomVariant fromId(String id) {
        for (MossbloomVariant variant : VARIANTS) {
            if (variant.getId().equals(id)) return variant;
        }
        return HORNED;
    }

    public static MossbloomVariant of(boolean horned, boolean aberrant) {
        if (aberrant) return horned ? ABERRANT_HORNED : ABERRANT_FLOWERING;
        return horned ? HORNED : FLOWERING;
    }

    public static MossbloomVariant getRandom(RandomSource random, boolean aberrant) {
        return of(random.nextBoolean(), aberrant);
    }

    public boolean isHorned() {
        return this.horned;
    }

    public boolean isAberrant() {
        return this.aberrant;
    }

    @Nullable
    public Identifier getEmissiveTextureLocation() {
        return this.emissiveTextureLocation;
    }

    public String getId() {
        return this.id;
    }

    public String getName() {
        return name;
    }

    public Identifier getTextureLocation() {
        return this.textureLocation;
    }

    public Identifier getBabyTextureLocation() {
        return this.babyTextureLocation;
    }
}
