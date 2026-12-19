package fr.euphyllia.fidorial.server.codecs.api.entity;

import com.mojang.serialization.Codec;
import fr.euphyllia.fidorial.server.codecs.CommonCodecs;
import fr.euphyllia.fidorial.server.codecs.RecordCodec;
import fr.euphyllia.fidorial.server.codecs.adventure.ComponentCodecs;
import fr.euphyllia.fidorial.server.codecs.api.sound.SoundEventCodecs;
import fr.fidorial.entity.variant.CatSoundVariantDefinition;
import fr.fidorial.entity.variant.CatVariantDefinition;
import fr.fidorial.entity.variant.ChickenSoundVariantDefinition;
import fr.fidorial.entity.variant.ChickenVariantDefinition;
import fr.fidorial.entity.variant.CowSoundVariantDefinition;
import fr.fidorial.entity.variant.CowVariantDefinition;
import fr.fidorial.entity.variant.FrogVariantDefinition;
import fr.fidorial.entity.variant.PaintingVariantDefinition;
import fr.fidorial.entity.variant.PigSoundVariantDefinition;
import fr.fidorial.entity.variant.PigVariantDefinition;
import fr.fidorial.entity.variant.WolfSoundVariantDefinition;
import fr.fidorial.entity.variant.WolfVariantDefinition;
import fr.fidorial.entity.variant.ZombieNautilusVariantDefinition;

import java.util.Locale;

/// The values of the entity variant registries. Their spawn conditions are not read.
public final class VariantCodecs {

    private static final Codec<WolfVariantDefinition.Assets> WOLF_ASSETS = RecordCodec.builder(WolfVariantDefinition.Assets.class)
            .required("wild", WolfVariantDefinition.Assets::wild, CommonCodecs.KEY_CODEC)
            .required("tame", WolfVariantDefinition.Assets::tame, CommonCodecs.KEY_CODEC)
            .required("angry", WolfVariantDefinition.Assets::angry, CommonCodecs.KEY_CODEC)
            .build();

    public static final Codec<WolfVariantDefinition> WOLF_VARIANT = RecordCodec.builder(WolfVariantDefinition.class)
            .required("assets", WolfVariantDefinition::assets, WOLF_ASSETS)
            .required("baby_assets", WolfVariantDefinition::babyAssets, WOLF_ASSETS)
            .build();

    private static final Codec<WolfSoundVariantDefinition.Sounds> WOLF_SOUNDS = RecordCodec.builder(WolfSoundVariantDefinition.Sounds.class)
            .optional("ambient_sound", WolfSoundVariantDefinition.Sounds::ambientSound, SoundEventCodecs.REFERENCE)
            .optional("death_sound", WolfSoundVariantDefinition.Sounds::deathSound, SoundEventCodecs.REFERENCE)
            .optional("growl_sound", WolfSoundVariantDefinition.Sounds::growlSound, SoundEventCodecs.REFERENCE)
            .optional("hurt_sound", WolfSoundVariantDefinition.Sounds::hurtSound, SoundEventCodecs.REFERENCE)
            .optional("pant_sound", WolfSoundVariantDefinition.Sounds::pantSound, SoundEventCodecs.REFERENCE)
            .optional("whine_sound", WolfSoundVariantDefinition.Sounds::whineSound, SoundEventCodecs.REFERENCE)
            .optional("step_sound", WolfSoundVariantDefinition.Sounds::stepSound, SoundEventCodecs.REFERENCE)
            .build();

    public static final Codec<WolfSoundVariantDefinition> WOLF_SOUND_VARIANT = RecordCodec.builder(WolfSoundVariantDefinition.class)
            .required("adult_sounds", WolfSoundVariantDefinition::adultSounds, WOLF_SOUNDS)
            .required("baby_sounds", WolfSoundVariantDefinition::babySounds, WOLF_SOUNDS)
            .build();

    private static final Codec<PigVariantDefinition.Model> PIG_MODEL =
            CommonCodecs.byId(PigVariantDefinition.Model.values(), model -> model.name().toLowerCase(Locale.ROOT), "pig model");

    public static final Codec<PigVariantDefinition> PIG_VARIANT = RecordCodec.builder(PigVariantDefinition.class)
            .field("model", PigVariantDefinition::model, PIG_MODEL, PigVariantDefinition.Model.NORMAL)
            .required("asset_id", PigVariantDefinition::assetId, CommonCodecs.KEY_CODEC)
            .required("baby_asset_id", PigVariantDefinition::babyAssetId, CommonCodecs.KEY_CODEC)
            .build();

    private static final Codec<PigSoundVariantDefinition.Sounds> PIG_SOUNDS = RecordCodec.builder(PigSoundVariantDefinition.Sounds.class)
            .optional("ambient_sound", PigSoundVariantDefinition.Sounds::ambientSound, SoundEventCodecs.REFERENCE)
            .optional("hurt_sound", PigSoundVariantDefinition.Sounds::hurtSound, SoundEventCodecs.REFERENCE)
            .optional("death_sound", PigSoundVariantDefinition.Sounds::deathSound, SoundEventCodecs.REFERENCE)
            .optional("step_sound", PigSoundVariantDefinition.Sounds::stepSound, SoundEventCodecs.REFERENCE)
            .optional("eat_sound", PigSoundVariantDefinition.Sounds::eatSound, SoundEventCodecs.REFERENCE)
            .build();

    public static final Codec<PigSoundVariantDefinition> PIG_SOUND_VARIANT = RecordCodec.builder(PigSoundVariantDefinition.class)
            .required("adult_sounds", PigSoundVariantDefinition::adultSounds, PIG_SOUNDS)
            .required("baby_sounds", PigSoundVariantDefinition::babySounds, PIG_SOUNDS)
            .build();

    private static final Codec<CowVariantDefinition.Model> COW_MODEL =
            CommonCodecs.byId(CowVariantDefinition.Model.values(), model -> model.name().toLowerCase(Locale.ROOT), "cow model");

    public static final Codec<CowVariantDefinition> COW_VARIANT = RecordCodec.builder(CowVariantDefinition.class)
            .field("model", CowVariantDefinition::model, COW_MODEL, CowVariantDefinition.Model.NORMAL)
            .required("asset_id", CowVariantDefinition::assetId, CommonCodecs.KEY_CODEC)
            .required("baby_asset_id", CowVariantDefinition::babyAssetId, CommonCodecs.KEY_CODEC)
            .build();

    public static final Codec<CowSoundVariantDefinition> COW_SOUND_VARIANT = RecordCodec.builder(CowSoundVariantDefinition.class)
            .optional("ambient_sound", CowSoundVariantDefinition::ambientSound, SoundEventCodecs.REFERENCE)
            .optional("hurt_sound", CowSoundVariantDefinition::hurtSound, SoundEventCodecs.REFERENCE)
            .optional("death_sound", CowSoundVariantDefinition::deathSound, SoundEventCodecs.REFERENCE)
            .optional("step_sound", CowSoundVariantDefinition::stepSound, SoundEventCodecs.REFERENCE)
            .build();

    private static final Codec<ChickenVariantDefinition.Model> CHICKEN_MODEL =
            CommonCodecs.byId(ChickenVariantDefinition.Model.values(), model -> model.name().toLowerCase(Locale.ROOT), "chicken model");

    public static final Codec<ChickenVariantDefinition> CHICKEN_VARIANT = RecordCodec.builder(ChickenVariantDefinition.class)
            .field("model", ChickenVariantDefinition::model, CHICKEN_MODEL, ChickenVariantDefinition.Model.NORMAL)
            .required("asset_id", ChickenVariantDefinition::assetId, CommonCodecs.KEY_CODEC)
            .required("baby_asset_id", ChickenVariantDefinition::babyAssetId, CommonCodecs.KEY_CODEC)
            .build();

    private static final Codec<ChickenSoundVariantDefinition.Sounds> CHICKEN_SOUNDS = RecordCodec.builder(ChickenSoundVariantDefinition.Sounds.class)
            .optional("ambient_sound", ChickenSoundVariantDefinition.Sounds::ambientSound, SoundEventCodecs.REFERENCE)
            .optional("hurt_sound", ChickenSoundVariantDefinition.Sounds::hurtSound, SoundEventCodecs.REFERENCE)
            .optional("death_sound", ChickenSoundVariantDefinition.Sounds::deathSound, SoundEventCodecs.REFERENCE)
            .optional("step_sound", ChickenSoundVariantDefinition.Sounds::stepSound, SoundEventCodecs.REFERENCE)
            .build();

    public static final Codec<ChickenSoundVariantDefinition> CHICKEN_SOUND_VARIANT = RecordCodec.builder(ChickenSoundVariantDefinition.class)
            .required("adult_sounds", ChickenSoundVariantDefinition::adultSounds, CHICKEN_SOUNDS)
            .required("baby_sounds", ChickenSoundVariantDefinition::babySounds, CHICKEN_SOUNDS)
            .build();

    private static final Codec<ZombieNautilusVariantDefinition.Model> ZOMBIE_NAUTILUS_MODEL =
            CommonCodecs.byId(ZombieNautilusVariantDefinition.Model.values(), model -> model.name().toLowerCase(Locale.ROOT), "zombie nautilus model");

    public static final Codec<ZombieNautilusVariantDefinition> ZOMBIE_NAUTILUS_VARIANT = RecordCodec.builder(ZombieNautilusVariantDefinition.class)
            .field("model", ZombieNautilusVariantDefinition::model, ZOMBIE_NAUTILUS_MODEL, ZombieNautilusVariantDefinition.Model.NORMAL)
            .required("asset_id", ZombieNautilusVariantDefinition::assetId, CommonCodecs.KEY_CODEC)
            .build();

    public static final Codec<FrogVariantDefinition> FROG_VARIANT = RecordCodec.builder(FrogVariantDefinition.class)
            .required("asset_id", FrogVariantDefinition::assetId, CommonCodecs.KEY_CODEC)
            .build();

    public static final Codec<CatVariantDefinition> CAT_VARIANT = RecordCodec.builder(CatVariantDefinition.class)
            .required("asset_id", CatVariantDefinition::assetId, CommonCodecs.KEY_CODEC)
            .required("baby_asset_id", CatVariantDefinition::babyAssetId, CommonCodecs.KEY_CODEC)
            .build();

    private static final Codec<CatSoundVariantDefinition.Sounds> CAT_SOUNDS = RecordCodec.builder(CatSoundVariantDefinition.Sounds.class)
            .optional("ambient_sound", CatSoundVariantDefinition.Sounds::ambientSound, SoundEventCodecs.REFERENCE)
            .optional("stray_ambient_sound", CatSoundVariantDefinition.Sounds::strayAmbientSound, SoundEventCodecs.REFERENCE)
            .optional("hiss_sound", CatSoundVariantDefinition.Sounds::hissSound, SoundEventCodecs.REFERENCE)
            .optional("hurt_sound", CatSoundVariantDefinition.Sounds::hurtSound, SoundEventCodecs.REFERENCE)
            .optional("death_sound", CatSoundVariantDefinition.Sounds::deathSound, SoundEventCodecs.REFERENCE)
            .optional("eat_sound", CatSoundVariantDefinition.Sounds::eatSound, SoundEventCodecs.REFERENCE)
            .optional("beg_for_food_sound", CatSoundVariantDefinition.Sounds::begForFoodSound, SoundEventCodecs.REFERENCE)
            .optional("purr_sound", CatSoundVariantDefinition.Sounds::purrSound, SoundEventCodecs.REFERENCE)
            .optional("purreow_sound", CatSoundVariantDefinition.Sounds::purreowSound, SoundEventCodecs.REFERENCE)
            .build();

    public static final Codec<CatSoundVariantDefinition> CAT_SOUND_VARIANT = RecordCodec.builder(CatSoundVariantDefinition.class)
            .required("adult_sounds", CatSoundVariantDefinition::adultSounds, CAT_SOUNDS)
            .required("baby_sounds", CatSoundVariantDefinition::babySounds, CAT_SOUNDS)
            .build();

    public static final Codec<PaintingVariantDefinition> PAINTING_VARIANT = RecordCodec.builder(PaintingVariantDefinition.class)
            .required("width", PaintingVariantDefinition::width, Codec.intRange(1, 16))
            .required("height", PaintingVariantDefinition::height, Codec.intRange(1, 16))
            .required("asset_id", PaintingVariantDefinition::assetId, CommonCodecs.KEY_CODEC)
            .optional("title", PaintingVariantDefinition::title, ComponentCodecs.COMPONENT_CODEC)
            .optional("author", PaintingVariantDefinition::author, ComponentCodecs.COMPONENT_CODEC)
            .build();

    private VariantCodecs() {
        throw new UnsupportedOperationException("VariantCodecs cannot be instantiated.");
    }
}
