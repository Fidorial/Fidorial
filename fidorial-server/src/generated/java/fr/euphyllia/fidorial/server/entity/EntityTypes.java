package fr.euphyllia.fidorial.server.entity;

import fr.fidorial.annotation.MinecraftData;
import fr.fidorial.entity.EntityType;
import fr.fidorial.registry.RegistryKey;
import fr.fidorial.registry.TypedKey;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.jspecify.annotations.Nullable;

/// Every entity type of the targeted Minecraft version.
///
/// Network IDs come from Mojang's registry report and hitboxes from
/// PrismarineJS's `minecraft-data`; do not edit. To change a spawn
/// category, edit `EntityCategories` in the registry generator and
/// regenerate.
@MinecraftData
public final class EntityTypes {
    private static final Map<TypedKey<EntityType>, EntityType> BY_KEY = new ConcurrentHashMap<>(163);

    private static final Map<TypedKey<EntityType>, Integer> NETWORK_IDS = new ConcurrentHashMap<>(163);

    /// `minecraft:acacia_boat`, network ID `0`.
    public static final EntityType ACACIA_BOAT = vanilla("acacia_boat", EntityType.Category.MISC, 0, 1.375f, 0.5625f);

    /// `minecraft:acacia_chest_boat`, network ID `1`.
    public static final EntityType ACACIA_CHEST_BOAT = vanilla("acacia_chest_boat", EntityType.Category.MISC, 1, 1.375f, 0.5625f);

    /// `minecraft:allay`, network ID `2`.
    public static final EntityType ALLAY = vanilla("allay", EntityType.Category.CREATURE, 2, 0.35f, 0.6f);

    /// `minecraft:area_effect_cloud`, network ID `3`.
    public static final EntityType AREA_EFFECT_CLOUD = vanilla("area_effect_cloud", EntityType.Category.MISC, 3, 6.0f, 0.5f);

    /// `minecraft:armadillo`, network ID `4`.
    public static final EntityType ARMADILLO = vanilla("armadillo", EntityType.Category.CREATURE, 4, 0.7f, 0.65f);

    /// `minecraft:armor_stand`, network ID `5`.
    public static final EntityType ARMOR_STAND = vanilla("armor_stand", EntityType.Category.MISC, 5, 0.5f, 1.975f);

    /// `minecraft:arrow`, network ID `6`.
    public static final EntityType ARROW = vanilla("arrow", EntityType.Category.MISC, 6, 0.5f, 0.5f);

    /// `minecraft:axolotl`, network ID `7`.
    public static final EntityType AXOLOTL = vanilla("axolotl", EntityType.Category.WATER_CREATURE, 7, 0.75f, 0.42f);

    /// `minecraft:bamboo_chest_raft`, network ID `8`.
    public static final EntityType BAMBOO_CHEST_RAFT = vanilla("bamboo_chest_raft", EntityType.Category.MISC, 8, 1.375f, 0.5625f);

    /// `minecraft:bamboo_raft`, network ID `9`.
    public static final EntityType BAMBOO_RAFT = vanilla("bamboo_raft", EntityType.Category.MISC, 9, 1.375f, 0.5625f);

    /// `minecraft:bat`, network ID `10`.
    public static final EntityType BAT = vanilla("bat", EntityType.Category.AMBIENT, 10, 0.5f, 0.9f);

    /// `minecraft:bee`, network ID `11`.
    public static final EntityType BEE = vanilla("bee", EntityType.Category.CREATURE, 11, 0.55f, 0.5f);

    /// `minecraft:birch_boat`, network ID `12`.
    public static final EntityType BIRCH_BOAT = vanilla("birch_boat", EntityType.Category.MISC, 12, 1.375f, 0.5625f);

    /// `minecraft:birch_chest_boat`, network ID `13`.
    public static final EntityType BIRCH_CHEST_BOAT = vanilla("birch_chest_boat", EntityType.Category.MISC, 13, 1.375f, 0.5625f);

    /// `minecraft:blaze`, network ID `14`.
    public static final EntityType BLAZE = vanilla("blaze", EntityType.Category.MONSTER, 14, 0.6f, 1.8f);

    /// `minecraft:block_display`, network ID `15`.
    public static final EntityType BLOCK_DISPLAY = vanilla("block_display", EntityType.Category.MISC, 15, 0.0f, 0.0f);

    /// `minecraft:bogged`, network ID `16`.
    public static final EntityType BOGGED = vanilla("bogged", EntityType.Category.MONSTER, 16, 0.6f, 1.99f);

    /// `minecraft:breeze`, network ID `17`.
    public static final EntityType BREEZE = vanilla("breeze", EntityType.Category.MONSTER, 17, 0.6f, 1.77f);

    /// `minecraft:breeze_wind_charge`, network ID `18`.
    public static final EntityType BREEZE_WIND_CHARGE = vanilla("breeze_wind_charge", EntityType.Category.MISC, 18, 0.3125f, 0.3125f);

    /// `minecraft:camel`, network ID `19`.
    public static final EntityType CAMEL = vanilla("camel", EntityType.Category.CREATURE, 19, 1.7f, 2.375f);

    /// `minecraft:camel_husk`, network ID `20`.
    public static final EntityType CAMEL_HUSK = vanilla("camel_husk", EntityType.Category.MONSTER, 20, 1.7f, 2.375f);

    /// `minecraft:cat`, network ID `21`.
    public static final EntityType CAT = vanilla("cat", EntityType.Category.CREATURE, 21, 0.6f, 0.7f);

    /// `minecraft:cave_spider`, network ID `22`.
    public static final EntityType CAVE_SPIDER = vanilla("cave_spider", EntityType.Category.MONSTER, 22, 0.7f, 0.5f);

    /// `minecraft:cherry_boat`, network ID `23`.
    public static final EntityType CHERRY_BOAT = vanilla("cherry_boat", EntityType.Category.MISC, 23, 1.375f, 0.5625f);

    /// `minecraft:cherry_chest_boat`, network ID `24`.
    public static final EntityType CHERRY_CHEST_BOAT = vanilla("cherry_chest_boat", EntityType.Category.MISC, 24, 1.375f, 0.5625f);

    /// `minecraft:chest_minecart`, network ID `25`.
    public static final EntityType CHEST_MINECART = vanilla("chest_minecart", EntityType.Category.MISC, 25, 0.98f, 0.7f);

    /// `minecraft:chicken`, network ID `26`.
    public static final EntityType CHICKEN = vanilla("chicken", EntityType.Category.CREATURE, 26, 0.4f, 0.7f);

    /// `minecraft:cod`, network ID `27`.
    public static final EntityType COD = vanilla("cod", EntityType.Category.WATER_CREATURE, 27, 0.5f, 0.3f);

    /// `minecraft:command_block_minecart`, network ID `29`.
    public static final EntityType COMMAND_BLOCK_MINECART = vanilla("command_block_minecart", EntityType.Category.MISC, 29, 0.98f, 0.7f);

    /// `minecraft:copper_golem`, network ID `28`.
    public static final EntityType COPPER_GOLEM = vanilla("copper_golem", EntityType.Category.MISC, 28, 0.49f, 0.98f);

    /// `minecraft:cow`, network ID `30`.
    public static final EntityType COW = vanilla("cow", EntityType.Category.CREATURE, 30, 0.9f, 1.4f);

    /// `minecraft:creaking`, network ID `31`.
    public static final EntityType CREAKING = vanilla("creaking", EntityType.Category.MONSTER, 31, 0.9f, 2.7f);

    /// `minecraft:creeper`, network ID `32`.
    public static final EntityType CREEPER = vanilla("creeper", EntityType.Category.MONSTER, 32, 0.6f, 1.7f);

    /// `minecraft:cushion`, network ID `33`.
    public static final EntityType CUSHION = vanilla("cushion", EntityType.Category.MISC, 33, 1.0f, 0.25f);

    /// `minecraft:dark_oak_boat`, network ID `34`.
    public static final EntityType DARK_OAK_BOAT = vanilla("dark_oak_boat", EntityType.Category.MISC, 34, 1.375f, 0.5625f);

    /// `minecraft:dark_oak_chest_boat`, network ID `35`.
    public static final EntityType DARK_OAK_CHEST_BOAT = vanilla("dark_oak_chest_boat", EntityType.Category.MISC, 35, 1.375f, 0.5625f);

    /// `minecraft:dolphin`, network ID `36`.
    public static final EntityType DOLPHIN = vanilla("dolphin", EntityType.Category.WATER_CREATURE, 36, 0.9f, 0.6f);

    /// `minecraft:donkey`, network ID `37`.
    public static final EntityType DONKEY = vanilla("donkey", EntityType.Category.CREATURE, 37, 1.3964844f, 1.5f);

    /// `minecraft:dragon_fireball`, network ID `38`.
    public static final EntityType DRAGON_FIREBALL = vanilla("dragon_fireball", EntityType.Category.MISC, 38, 1.0f, 1.0f);

    /// `minecraft:drowned`, network ID `39`.
    public static final EntityType DROWNED = vanilla("drowned", EntityType.Category.MONSTER, 39, 0.6f, 1.95f);

    /// `minecraft:egg`, network ID `40`.
    public static final EntityType EGG = vanilla("egg", EntityType.Category.MISC, 40, 0.25f, 0.25f);

    /// `minecraft:elder_guardian`, network ID `41`.
    public static final EntityType ELDER_GUARDIAN = vanilla("elder_guardian", EntityType.Category.MONSTER, 41, 1.9975f, 1.9975f);

    /// `minecraft:end_crystal`, network ID `46`.
    public static final EntityType END_CRYSTAL = vanilla("end_crystal", EntityType.Category.MISC, 46, 2.0f, 2.0f);

    /// `minecraft:ender_dragon`, network ID `44`.
    public static final EntityType ENDER_DRAGON = vanilla("ender_dragon", EntityType.Category.MONSTER, 44, 16.0f, 8.0f);

    /// `minecraft:ender_pearl`, network ID `45`.
    public static final EntityType ENDER_PEARL = vanilla("ender_pearl", EntityType.Category.MISC, 45, 0.25f, 0.25f);

    /// `minecraft:enderman`, network ID `42`.
    public static final EntityType ENDERMAN = vanilla("enderman", EntityType.Category.MONSTER, 42, 0.6f, 2.9f);

    /// `minecraft:endermite`, network ID `43`.
    public static final EntityType ENDERMITE = vanilla("endermite", EntityType.Category.MONSTER, 43, 0.4f, 0.3f);

    /// `minecraft:evoker`, network ID `47`.
    public static final EntityType EVOKER = vanilla("evoker", EntityType.Category.MONSTER, 47, 0.6f, 1.95f);

    /// `minecraft:evoker_fangs`, network ID `48`.
    public static final EntityType EVOKER_FANGS = vanilla("evoker_fangs", EntityType.Category.MISC, 48, 0.5f, 0.8f);

    /// `minecraft:experience_bottle`, network ID `49`.
    public static final EntityType EXPERIENCE_BOTTLE = vanilla("experience_bottle", EntityType.Category.MISC, 49, 0.25f, 0.25f);

    /// `minecraft:experience_orb`, network ID `50`.
    public static final EntityType EXPERIENCE_ORB = vanilla("experience_orb", EntityType.Category.MISC, 50, 0.5f, 0.5f);

    /// `minecraft:eye_of_ender`, network ID `51`.
    public static final EntityType EYE_OF_ENDER = vanilla("eye_of_ender", EntityType.Category.MISC, 51, 0.25f, 0.25f);

    /// `minecraft:falling_block`, network ID `52`.
    public static final EntityType FALLING_BLOCK = vanilla("falling_block", EntityType.Category.MISC, 52, 0.98f, 0.98f);

    /// `minecraft:fireball`, network ID `53`.
    public static final EntityType FIREBALL = vanilla("fireball", EntityType.Category.MISC, 53, 1.0f, 1.0f);

    /// `minecraft:firework_rocket`, network ID `54`.
    public static final EntityType FIREWORK_ROCKET = vanilla("firework_rocket", EntityType.Category.MISC, 54, 0.25f, 0.25f);

    /// `minecraft:fishing_bobber`, network ID `162`.
    public static final EntityType FISHING_BOBBER = vanilla("fishing_bobber", EntityType.Category.MISC, 162, 0.25f, 0.25f);

    /// `minecraft:fox`, network ID `55`.
    public static final EntityType FOX = vanilla("fox", EntityType.Category.CREATURE, 55, 0.6f, 0.7f);

    /// `minecraft:frog`, network ID `56`.
    public static final EntityType FROG = vanilla("frog", EntityType.Category.CREATURE, 56, 0.5f, 0.5f);

    /// `minecraft:frostbite`, network ID `57`.
    public static final EntityType FROSTBITE = vanilla("frostbite", EntityType.Category.MONSTER, 57, 0.6f, 1.95f);

    /// `minecraft:furnace_minecart`, network ID `58`.
    public static final EntityType FURNACE_MINECART = vanilla("furnace_minecart", EntityType.Category.MISC, 58, 0.98f, 0.7f);

    /// `minecraft:ghast`, network ID `59`.
    public static final EntityType GHAST = vanilla("ghast", EntityType.Category.MONSTER, 59, 4.0f, 4.0f);

    /// `minecraft:giant`, network ID `61`.
    public static final EntityType GIANT = vanilla("giant", EntityType.Category.MONSTER, 61, 3.6f, 12.0f);

    /// `minecraft:glow_item_frame`, network ID `62`.
    public static final EntityType GLOW_ITEM_FRAME = vanilla("glow_item_frame", EntityType.Category.MISC, 62, 0.5f, 0.5f);

    /// `minecraft:glow_squid`, network ID `63`.
    public static final EntityType GLOW_SQUID = vanilla("glow_squid", EntityType.Category.WATER_CREATURE, 63, 0.8f, 0.8f);

    /// `minecraft:goat`, network ID `64`.
    public static final EntityType GOAT = vanilla("goat", EntityType.Category.CREATURE, 64, 0.9f, 1.3f);

    /// `minecraft:guardian`, network ID `65`.
    public static final EntityType GUARDIAN = vanilla("guardian", EntityType.Category.MONSTER, 65, 0.85f, 0.85f);

    /// `minecraft:happy_ghast`, network ID `60`.
    public static final EntityType HAPPY_GHAST = vanilla("happy_ghast", EntityType.Category.CREATURE, 60, 4.0f, 4.0f);

    /// `minecraft:hoglin`, network ID `66`.
    public static final EntityType HOGLIN = vanilla("hoglin", EntityType.Category.MONSTER, 66, 1.3964844f, 1.4f);

    /// `minecraft:hopper_minecart`, network ID `67`.
    public static final EntityType HOPPER_MINECART = vanilla("hopper_minecart", EntityType.Category.MISC, 67, 0.98f, 0.7f);

    /// `minecraft:horse`, network ID `68`.
    public static final EntityType HORSE = vanilla("horse", EntityType.Category.CREATURE, 68, 1.3964844f, 1.6f);

    /// `minecraft:husk`, network ID `69`.
    public static final EntityType HUSK = vanilla("husk", EntityType.Category.MONSTER, 69, 0.6f, 1.95f);

    /// `minecraft:ice_ball`, network ID `70`.
    public static final EntityType ICE_BALL = vanilla("ice_ball", EntityType.Category.MISC, 70, 0.25f, 0.25f);

    /// `minecraft:illusioner`, network ID `71`.
    public static final EntityType ILLUSIONER = vanilla("illusioner", EntityType.Category.MONSTER, 71, 0.6f, 1.95f);

    /// `minecraft:interaction`, network ID `72`.
    public static final EntityType INTERACTION = vanilla("interaction", EntityType.Category.MISC, 72, 0.0f, 0.0f);

    /// `minecraft:iron_golem`, network ID `73`.
    public static final EntityType IRON_GOLEM = vanilla("iron_golem", EntityType.Category.MISC, 73, 1.4f, 2.7f);

    /// `minecraft:item`, network ID `74`.
    public static final EntityType ITEM = vanilla("item", EntityType.Category.MISC, 74, 0.25f, 0.25f);

    /// `minecraft:item_display`, network ID `75`.
    public static final EntityType ITEM_DISPLAY = vanilla("item_display", EntityType.Category.MISC, 75, 0.0f, 0.0f);

    /// `minecraft:item_frame`, network ID `76`.
    public static final EntityType ITEM_FRAME = vanilla("item_frame", EntityType.Category.MISC, 76, 0.5f, 0.5f);

    /// `minecraft:jungle_boat`, network ID `77`.
    public static final EntityType JUNGLE_BOAT = vanilla("jungle_boat", EntityType.Category.MISC, 77, 1.375f, 0.5625f);

    /// `minecraft:jungle_chest_boat`, network ID `78`.
    public static final EntityType JUNGLE_CHEST_BOAT = vanilla("jungle_chest_boat", EntityType.Category.MISC, 78, 1.375f, 0.5625f);

    /// `minecraft:leash_knot`, network ID `79`.
    public static final EntityType LEASH_KNOT = vanilla("leash_knot", EntityType.Category.MISC, 79, 0.375f, 0.5f);

    /// `minecraft:lightning_bolt`, network ID `80`.
    public static final EntityType LIGHTNING_BOLT = vanilla("lightning_bolt", EntityType.Category.MISC, 80, 0.0f, 0.0f);

    /// `minecraft:lingering_potion`, network ID `111`.
    public static final EntityType LINGERING_POTION = vanilla("lingering_potion", EntityType.Category.MISC, 111, 0.25f, 0.25f);

    /// `minecraft:llama`, network ID `81`.
    public static final EntityType LLAMA = vanilla("llama", EntityType.Category.CREATURE, 81, 0.9f, 1.87f);

    /// `minecraft:llama_spit`, network ID `82`.
    public static final EntityType LLAMA_SPIT = vanilla("llama_spit", EntityType.Category.MISC, 82, 0.25f, 0.25f);

    /// `minecraft:magma_cube`, network ID `83`.
    public static final EntityType MAGMA_CUBE = vanilla("magma_cube", EntityType.Category.MONSTER, 83, 0.52f, 0.52f);

    /// `minecraft:mangrove_boat`, network ID `84`.
    public static final EntityType MANGROVE_BOAT = vanilla("mangrove_boat", EntityType.Category.MISC, 84, 1.375f, 0.5625f);

    /// `minecraft:mangrove_chest_boat`, network ID `85`.
    public static final EntityType MANGROVE_CHEST_BOAT = vanilla("mangrove_chest_boat", EntityType.Category.MISC, 85, 1.375f, 0.5625f);

    /// `minecraft:mannequin`, network ID `86`.
    public static final EntityType MANNEQUIN = vanilla("mannequin", EntityType.Category.MISC, 86, 0.6f, 1.8f);

    /// `minecraft:marker`, network ID `87`.
    public static final EntityType MARKER = vanilla("marker", EntityType.Category.MISC, 87, 0.0f, 0.0f);

    /// `minecraft:minecart`, network ID `88`.
    public static final EntityType MINECART = vanilla("minecart", EntityType.Category.MISC, 88, 0.98f, 0.7f);

    /// `minecraft:mooshroom`, network ID `89`.
    public static final EntityType MOOSHROOM = vanilla("mooshroom", EntityType.Category.CREATURE, 89, 0.9f, 1.4f);

    /// `minecraft:mule`, network ID `90`.
    public static final EntityType MULE = vanilla("mule", EntityType.Category.CREATURE, 90, 1.3964844f, 1.6f);

    /// `minecraft:nautilus`, network ID `91`.
    public static final EntityType NAUTILUS = vanilla("nautilus", EntityType.Category.WATER_CREATURE, 91, 0.875f, 0.95f);

    /// `minecraft:oak_boat`, network ID `92`.
    public static final EntityType OAK_BOAT = vanilla("oak_boat", EntityType.Category.MISC, 92, 1.375f, 0.5625f);

    /// `minecraft:oak_chest_boat`, network ID `93`.
    public static final EntityType OAK_CHEST_BOAT = vanilla("oak_chest_boat", EntityType.Category.MISC, 93, 1.375f, 0.5625f);

    /// `minecraft:ocelot`, network ID `94`.
    public static final EntityType OCELOT = vanilla("ocelot", EntityType.Category.CREATURE, 94, 0.6f, 0.7f);

    /// `minecraft:ominous_item_spawner`, network ID `95`.
    public static final EntityType OMINOUS_ITEM_SPAWNER = vanilla("ominous_item_spawner", EntityType.Category.MISC, 95, 0.25f, 0.25f);

    /// `minecraft:painting`, network ID `96`.
    public static final EntityType PAINTING = vanilla("painting", EntityType.Category.MISC, 96, 0.5f, 0.5f);

    /// `minecraft:pale_oak_boat`, network ID `97`.
    public static final EntityType PALE_OAK_BOAT = vanilla("pale_oak_boat", EntityType.Category.MISC, 97, 1.375f, 0.5625f);

    /// `minecraft:pale_oak_chest_boat`, network ID `98`.
    public static final EntityType PALE_OAK_CHEST_BOAT = vanilla("pale_oak_chest_boat", EntityType.Category.MISC, 98, 1.375f, 0.5625f);

    /// `minecraft:panda`, network ID `99`.
    public static final EntityType PANDA = vanilla("panda", EntityType.Category.CREATURE, 99, 1.3f, 1.25f);

    /// `minecraft:parched`, network ID `100`.
    public static final EntityType PARCHED = vanilla("parched", EntityType.Category.MONSTER, 100, 0.6f, 1.99f);

    /// `minecraft:parrot`, network ID `101`.
    public static final EntityType PARROT = vanilla("parrot", EntityType.Category.CREATURE, 101, 0.5f, 0.9f);

    /// `minecraft:phantom`, network ID `102`.
    public static final EntityType PHANTOM = vanilla("phantom", EntityType.Category.MONSTER, 102, 0.9f, 0.5f);

    /// `minecraft:pig`, network ID `103`.
    public static final EntityType PIG = vanilla("pig", EntityType.Category.CREATURE, 103, 0.9f, 0.9f);

    /// `minecraft:piglin`, network ID `104`.
    public static final EntityType PIGLIN = vanilla("piglin", EntityType.Category.MONSTER, 104, 0.6f, 1.95f);

    /// `minecraft:piglin_brute`, network ID `105`.
    public static final EntityType PIGLIN_BRUTE = vanilla("piglin_brute", EntityType.Category.MONSTER, 105, 0.6f, 1.95f);

    /// `minecraft:pillager`, network ID `106`.
    public static final EntityType PILLAGER = vanilla("pillager", EntityType.Category.MONSTER, 106, 0.6f, 1.95f);

    /// `minecraft:player`, network ID `161`.
    public static final EntityType PLAYER = vanilla("player", EntityType.Category.PLAYER, 161, 0.6f, 1.8f);

    /// `minecraft:polar_bear`, network ID `107`.
    public static final EntityType POLAR_BEAR = vanilla("polar_bear", EntityType.Category.CREATURE, 107, 1.4f, 1.4f);

    /// `minecraft:poplar_boat`, network ID `108`.
    public static final EntityType POPLAR_BOAT = vanilla("poplar_boat", EntityType.Category.MISC, 108, 1.375f, 0.5625f);

    /// `minecraft:poplar_chest_boat`, network ID `109`.
    public static final EntityType POPLAR_CHEST_BOAT = vanilla("poplar_chest_boat", EntityType.Category.MISC, 109, 1.375f, 0.5625f);

    /// `minecraft:pufferfish`, network ID `112`.
    public static final EntityType PUFFERFISH = vanilla("pufferfish", EntityType.Category.WATER_CREATURE, 112, 0.7f, 0.7f);

    /// `minecraft:rabbit`, network ID `113`.
    public static final EntityType RABBIT = vanilla("rabbit", EntityType.Category.CREATURE, 113, 0.49f, 0.6f);

    /// `minecraft:ravager`, network ID `114`.
    public static final EntityType RAVAGER = vanilla("ravager", EntityType.Category.MONSTER, 114, 1.95f, 2.2f);

    /// `minecraft:salmon`, network ID `115`.
    public static final EntityType SALMON = vanilla("salmon", EntityType.Category.WATER_CREATURE, 115, 0.7f, 0.4f);

    /// `minecraft:sheep`, network ID `116`.
    public static final EntityType SHEEP = vanilla("sheep", EntityType.Category.CREATURE, 116, 0.9f, 1.3f);

    /// `minecraft:shulker`, network ID `117`.
    public static final EntityType SHULKER = vanilla("shulker", EntityType.Category.MONSTER, 117, 1.0f, 1.0f);

    /// `minecraft:shulker_bullet`, network ID `118`.
    public static final EntityType SHULKER_BULLET = vanilla("shulker_bullet", EntityType.Category.MISC, 118, 0.3125f, 0.3125f);

    /// `minecraft:silverfish`, network ID `119`.
    public static final EntityType SILVERFISH = vanilla("silverfish", EntityType.Category.MONSTER, 119, 0.4f, 0.3f);

    /// `minecraft:skeleton`, network ID `120`.
    public static final EntityType SKELETON = vanilla("skeleton", EntityType.Category.MONSTER, 120, 0.6f, 1.99f);

    /// `minecraft:skeleton_horse`, network ID `121`.
    public static final EntityType SKELETON_HORSE = vanilla("skeleton_horse", EntityType.Category.CREATURE, 121, 1.3964844f, 1.6f);

    /// `minecraft:slime`, network ID `122`.
    public static final EntityType SLIME = vanilla("slime", EntityType.Category.MONSTER, 122, 0.52f, 0.52f);

    /// `minecraft:small_fireball`, network ID `123`.
    public static final EntityType SMALL_FIREBALL = vanilla("small_fireball", EntityType.Category.MISC, 123, 0.3125f, 0.3125f);

    /// `minecraft:sniffer`, network ID `124`.
    public static final EntityType SNIFFER = vanilla("sniffer", EntityType.Category.CREATURE, 124, 1.9f, 1.75f);

    /// `minecraft:snow_golem`, network ID `126`.
    public static final EntityType SNOW_GOLEM = vanilla("snow_golem", EntityType.Category.MISC, 126, 0.7f, 1.9f);

    /// `minecraft:snowball`, network ID `125`.
    public static final EntityType SNOWBALL = vanilla("snowball", EntityType.Category.MISC, 125, 0.25f, 0.25f);

    /// `minecraft:spawner_minecart`, network ID `127`.
    public static final EntityType SPAWNER_MINECART = vanilla("spawner_minecart", EntityType.Category.MISC, 127, 0.98f, 0.7f);

    /// `minecraft:spectral_arrow`, network ID `128`.
    public static final EntityType SPECTRAL_ARROW = vanilla("spectral_arrow", EntityType.Category.MISC, 128, 0.5f, 0.5f);

    /// `minecraft:spider`, network ID `129`.
    public static final EntityType SPIDER = vanilla("spider", EntityType.Category.MONSTER, 129, 1.4f, 0.9f);

    /// `minecraft:splash_potion`, network ID `110`.
    public static final EntityType SPLASH_POTION = vanilla("splash_potion", EntityType.Category.MISC, 110, 0.25f, 0.25f);

    /// `minecraft:spruce_boat`, network ID `130`.
    public static final EntityType SPRUCE_BOAT = vanilla("spruce_boat", EntityType.Category.MISC, 130, 1.375f, 0.5625f);

    /// `minecraft:spruce_chest_boat`, network ID `131`.
    public static final EntityType SPRUCE_CHEST_BOAT = vanilla("spruce_chest_boat", EntityType.Category.MISC, 131, 1.375f, 0.5625f);

    /// `minecraft:squid`, network ID `132`.
    public static final EntityType SQUID = vanilla("squid", EntityType.Category.WATER_CREATURE, 132, 0.8f, 0.8f);

    /// `minecraft:stray`, network ID `133`.
    public static final EntityType STRAY = vanilla("stray", EntityType.Category.MONSTER, 133, 0.6f, 1.99f);

    /// `minecraft:strider`, network ID `134`.
    public static final EntityType STRIDER = vanilla("strider", EntityType.Category.CREATURE, 134, 0.9f, 1.7f);

    /// `minecraft:sulfur_cube`, network ID `135`.
    public static final EntityType SULFUR_CUBE = vanilla("sulfur_cube", EntityType.Category.MONSTER, 135, 0.49f, 0.49f);

    /// `minecraft:tadpole`, network ID `136`.
    public static final EntityType TADPOLE = vanilla("tadpole", EntityType.Category.WATER_CREATURE, 136, 0.4f, 0.3f);

    /// `minecraft:text_display`, network ID `137`.
    public static final EntityType TEXT_DISPLAY = vanilla("text_display", EntityType.Category.MISC, 137, 0.0f, 0.0f);

    /// `minecraft:tnt`, network ID `138`.
    public static final EntityType TNT = vanilla("tnt", EntityType.Category.MISC, 138, 0.98f, 0.98f);

    /// `minecraft:tnt_minecart`, network ID `139`.
    public static final EntityType TNT_MINECART = vanilla("tnt_minecart", EntityType.Category.MISC, 139, 0.98f, 0.7f);

    /// `minecraft:trader_llama`, network ID `140`.
    public static final EntityType TRADER_LLAMA = vanilla("trader_llama", EntityType.Category.CREATURE, 140, 0.9f, 1.87f);

    /// `minecraft:trident`, network ID `141`.
    public static final EntityType TRIDENT = vanilla("trident", EntityType.Category.MISC, 141, 0.5f, 0.5f);

    /// `minecraft:tropical_fish`, network ID `142`.
    public static final EntityType TROPICAL_FISH = vanilla("tropical_fish", EntityType.Category.WATER_CREATURE, 142, 0.5f, 0.4f);

    /// `minecraft:turtle`, network ID `143`.
    public static final EntityType TURTLE = vanilla("turtle", EntityType.Category.CREATURE, 143, 1.2f, 0.4f);

    /// `minecraft:vex`, network ID `144`.
    public static final EntityType VEX = vanilla("vex", EntityType.Category.MONSTER, 144, 0.4f, 0.8f);

    /// `minecraft:villager`, network ID `145`.
    public static final EntityType VILLAGER = vanilla("villager", EntityType.Category.CREATURE, 145, 0.6f, 1.95f);

    /// `minecraft:vindicator`, network ID `146`.
    public static final EntityType VINDICATOR = vanilla("vindicator", EntityType.Category.MONSTER, 146, 0.6f, 1.95f);

    /// `minecraft:wandering_trader`, network ID `147`.
    public static final EntityType WANDERING_TRADER = vanilla("wandering_trader", EntityType.Category.CREATURE, 147, 0.6f, 1.95f);

    /// `minecraft:warden`, network ID `148`.
    public static final EntityType WARDEN = vanilla("warden", EntityType.Category.MONSTER, 148, 0.9f, 2.9f);

    /// `minecraft:wind_charge`, network ID `149`.
    public static final EntityType WIND_CHARGE = vanilla("wind_charge", EntityType.Category.MISC, 149, 0.3125f, 0.3125f);

    /// `minecraft:witch`, network ID `150`.
    public static final EntityType WITCH = vanilla("witch", EntityType.Category.MONSTER, 150, 0.6f, 1.95f);

    /// `minecraft:wither`, network ID `151`.
    public static final EntityType WITHER = vanilla("wither", EntityType.Category.MONSTER, 151, 0.9f, 3.5f);

    /// `minecraft:wither_skeleton`, network ID `152`.
    public static final EntityType WITHER_SKELETON = vanilla("wither_skeleton", EntityType.Category.MONSTER, 152, 0.7f, 2.4f);

    /// `minecraft:wither_skull`, network ID `153`.
    public static final EntityType WITHER_SKULL = vanilla("wither_skull", EntityType.Category.MISC, 153, 0.3125f, 0.3125f);

    /// `minecraft:wolf`, network ID `154`.
    public static final EntityType WOLF = vanilla("wolf", EntityType.Category.CREATURE, 154, 0.6f, 0.85f);

    /// `minecraft:zoglin`, network ID `155`.
    public static final EntityType ZOGLIN = vanilla("zoglin", EntityType.Category.MONSTER, 155, 1.3964844f, 1.4f);

    /// `minecraft:zombie`, network ID `156`.
    public static final EntityType ZOMBIE = vanilla("zombie", EntityType.Category.MONSTER, 156, 0.6f, 1.95f);

    /// `minecraft:zombie_horse`, network ID `157`.
    public static final EntityType ZOMBIE_HORSE = vanilla("zombie_horse", EntityType.Category.CREATURE, 157, 1.3964844f, 1.6f);

    /// `minecraft:zombie_nautilus`, network ID `158`.
    public static final EntityType ZOMBIE_NAUTILUS = vanilla("zombie_nautilus", EntityType.Category.MONSTER, 158, 0.875f, 0.95f);

    /// `minecraft:zombie_villager`, network ID `159`.
    public static final EntityType ZOMBIE_VILLAGER = vanilla("zombie_villager", EntityType.Category.MONSTER, 159, 0.6f, 1.95f);

    /// `minecraft:zombified_piglin`, network ID `160`.
    public static final EntityType ZOMBIFIED_PIGLIN = vanilla("zombified_piglin", EntityType.Category.MONSTER, 160, 0.6f, 1.95f);

    private EntityTypes() {
    }

    private static EntityType vanilla(final String name, final EntityType.Category category,
            final int networkId, final float width, final float height) {
        final TypedKey<EntityType> key = TypedKey.withRegistry(RegistryKey.ENTITY_TYPE, name);
        final EntityType type = new EntityType(key, category, width, height);
        register(type);
        NETWORK_IDS.put(key, networkId);
        return type;
    }

    /// Registers a type that no vanilla constant already claims.
    ///
    /// @param type the type to register
    /// @return the registered type
    /// @throws IllegalStateException if the key is already taken
    public static EntityType register(final EntityType type) {
        final EntityType previous = BY_KEY.putIfAbsent(type.key(), type);
        if (previous != null) {
            throw new IllegalStateException("Entity type already registered : " + type.key());
        }
        return type;
    }

    /// Registers a plugin-defined type, rendered client-side as some vanilla type.
    ///
    /// @param type      the synthetic type
    /// @param networkId the network ID of the vanilla type it is rendered as
    /// @return the registered type
    public static EntityType registerCustom(final EntityType type, final int networkId) {
        BY_KEY.put(type.key(), type);
        NETWORK_IDS.put(type.key(), networkId);
        return type;
    }

    public static boolean unregister(final TypedKey<EntityType> key) {
        NETWORK_IDS.remove(key);
        return BY_KEY.remove(key) != null;
    }

    public static @Nullable EntityType get(final TypedKey<EntityType> key) {
        return BY_KEY.get(key);
    }

    public static Iterable<EntityType> values() {
        return BY_KEY.values();
    }

    /// @param type the entity type
    /// @return the ID written by `add_entity`
    /// @throws IllegalStateException if the type was never registered
    public static int networkId(final EntityType type) {
        final Integer id = NETWORK_IDS.get(type.key());
        if (id == null) {
            throw new IllegalStateException("No network ID for the entity type " + type.key());
        }
        return id;
    }

    public static boolean hasNetworkId(final EntityType type) {
        return NETWORK_IDS.containsKey(type.key());
    }
}
