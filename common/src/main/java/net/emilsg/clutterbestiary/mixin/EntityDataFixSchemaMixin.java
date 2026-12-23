package net.emilsg.clutterbestiary.mixin;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.templates.TypeTemplate;
import net.emilsg.clutterbestiary.ClutterBestiary;
import net.minecraft.util.datafix.fixes.References;
import net.minecraft.util.datafix.schemas.V3816;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

/**
 * Makes the vanilla data fixer aware of Bestiary entity ids.
 * <p>
 * Entity chunks are fixed as one typed value, so a single unknown entity id makes the whole chunk fail to parse and
 * the fixer silently returns it unchanged - vanilla entities in the same chunk included. Registering our ids in a schema
 * older than 1.21.1 (inherited by every later schema) lets worlds from 1.21.1 upgrade normally.
 * <p>
 * The schema has to be one where vanilla itself adds entities: its AddNewChoices fix (here the Bogged one) converts between
 * the old and new entity lists. In any other schema, a fix expecting both lists to match (such as the arrow weapon fix in
 * V3938) throws "Dynamic type check failed" for every older entity, vanilla ones included.
 * Keep this list in sync with {@link net.emilsg.clutterbestiary.entity.ModEntityTypes}.
 */
@Mixin(V3816.class)
public abstract class EntityDataFixSchemaMixin {

    private static final List<String> CLUTTERBESTIARY$SIMPLE_ENTITIES = List.of(
            "butterfly", "butterfly_larva", "chameleon", "echofin", "mossbloom", "kiwi_bird", "emperor_penguin",
            "capybara", "crimson_newt", "warped_newt", "ember_tortoise", "jellyfish", "manta_ray", "seahorse", "potion_wasp",
            "potion_sac", "dragonfly", "booplet", "koi", "koi_eggs", "river_turtle", "red_panda", "stoat", "crocodile",
            "chorus_beetle", "woodpecker", "arrowfish"
    );

    @Inject(method = "registerEntities", at = @At("RETURN"))
    private void clutterbestiary$registerEntities(Schema schema, CallbackInfoReturnable<Map<String, Supplier<TypeTemplate>>> cir) {
        Map<String, Supplier<TypeTemplate>> map = cir.getReturnValue();
        for (String name : CLUTTERBESTIARY$SIMPLE_ENTITIES) {
            schema.registerSimple(map, ClutterBestiary.MOD_ID + ":" + name);
        }
        schema.register(map, ClutterBestiary.MOD_ID + ":beaver", () -> DSL.optionalFields("Inventory", DSL.list(References.ITEM_STACK.in(schema))));
        schema.register(map, ClutterBestiary.MOD_ID + ":coati", () -> DSL.optionalFields(
                "Items", DSL.list(References.ITEM_STACK.in(schema)),
                "WildItems", DSL.list(References.ITEM_STACK.in(schema))));
        // Arrowfish projectiles are AbstractArrows. Spelled out because the vanilla arrow has no weapon field until V3938.
        schema.register(map, ClutterBestiary.MOD_ID + ":arrowfish_projectile", () -> DSL.optionalFields(
                "inBlockState", References.BLOCK_STATE.in(schema),
                "item", References.ITEM_STACK.in(schema),
                "weapon", References.ITEM_STACK.in(schema)));
    }
}
