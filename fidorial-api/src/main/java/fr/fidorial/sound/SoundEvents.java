package fr.fidorial.sound;

import fr.fidorial.annotation.MinecraftData;
import fr.fidorial.annotation.SinceMinecraft;
import net.kyori.adventure.key.Key;
import net.kyori.adventure.key.KeyPattern;
import net.kyori.adventure.sound.Sound;

/**
 * Sound events played by the server itself, mostly by the built-in mobs.
 *
 * <p>For the complete vanilla list, see {@link fr.fidorial.registry.keys.SoundEventKeys}.</p>
 *
 * @since 0.1.0
 */
@MinecraftData
public final class SoundEvents {

    // --- Creeper ---
    /**
     * The {@code minecraft:entity.creeper.primed} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type CREEPER_PRIMED = of("entity.creeper.primed");

    /**
     * The {@code minecraft:entity.creeper.hurt} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type CREEPER_HURT = of("entity.creeper.hurt");

    /**
     * The {@code minecraft:entity.creeper.death} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type CREEPER_DEATH = of("entity.creeper.death");

    // --- Chicken ---
    /**
     * The {@code minecraft:entity.chicken.ambient} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type CHICKEN_AMBIENT = of("entity.chicken.ambient");

    /**
     * The {@code minecraft:entity.chicken.hurt} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type CHICKEN_HURT = of("entity.chicken.hurt");

    /**
     * The {@code minecraft:entity.chicken.death} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type CHICKEN_DEATH = of("entity.chicken.death");

    /**
     * The {@code minecraft:entity.chicken.step} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type CHICKEN_STEP = of("entity.chicken.step");

    /**
     * The {@code minecraft:entity.chicken.egg} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type CHICKEN_EGG = of("entity.chicken.egg");

    // --- Chicken ("picky" sound variant) ---
    /**
     * The {@code minecraft:entity.chicken_picky.ambient} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type CHICKEN_PICKY_AMBIENT = of("entity.chicken_picky.ambient");

    /**
     * The {@code minecraft:entity.chicken_picky.hurt} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type CHICKEN_PICKY_HURT = of("entity.chicken_picky.hurt");

    /**
     * The {@code minecraft:entity.chicken_picky.death} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type CHICKEN_PICKY_DEATH = of("entity.chicken_picky.death");

    /**
     * The {@code minecraft:entity.chicken_picky.step} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type CHICKEN_PICKY_STEP = of("entity.chicken_picky.step");

    // --- Baby chicken ---
    /**
     * The {@code minecraft:entity.baby_chicken.ambient} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type BABY_CHICKEN_AMBIENT = of("entity.baby_chicken.ambient");

    /**
     * The {@code minecraft:entity.baby_chicken.hurt} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type BABY_CHICKEN_HURT = of("entity.baby_chicken.hurt");

    /**
     * The {@code minecraft:entity.baby_chicken.death} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type BABY_CHICKEN_DEATH = of("entity.baby_chicken.death");

    /**
     * The {@code minecraft:entity.baby_chicken.step} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type BABY_CHICKEN_STEP = of("entity.baby_chicken.step");

    // --- Cow ---
    /**
     * The {@code minecraft:entity.cow.ambient} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type COW_AMBIENT = of("entity.cow.ambient");

    /**
     * The {@code minecraft:entity.cow.hurt} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type COW_HURT = of("entity.cow.hurt");

    /**
     * The {@code minecraft:entity.cow.death} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type COW_DEATH = of("entity.cow.death");

    /**
     * The {@code minecraft:entity.cow.step} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type COW_STEP = of("entity.cow.step");

    /**
     * The {@code minecraft:entity.cow.milk} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type COW_MILK = of("entity.cow.milk");

    // --- Cow ("moody" sound variant) ---
    /**
     * The {@code minecraft:entity.cow_moody.ambient} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type COW_MOODY_AMBIENT = of("entity.cow_moody.ambient");

    /**
     * The {@code minecraft:entity.cow_moody.hurt} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type COW_MOODY_HURT = of("entity.cow_moody.hurt");

    /**
     * The {@code minecraft:entity.cow_moody.death} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type COW_MOODY_DEATH = of("entity.cow_moody.death");

    /**
     * The {@code minecraft:entity.cow_moody.step} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type COW_MOODY_STEP = of("entity.cow_moody.step");

    // --- Dye ---
    /**
     * The {@code minecraft:item.dye.use} sound event, played when something is dyed.
     *
     * @since 0.1.0
     */
    public static final Sound.Type DYE_USE = of("item.dye.use");

    // --- Enderman ---
    /**
     * The {@code minecraft:entity.enderman.ambient} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type ENDERMAN_AMBIENT = of("entity.enderman.ambient");

    /**
     * The {@code minecraft:entity.enderman.scream} sound event, played instead of the ambient sound
     * while an enderman has a target.
     *
     * @since 0.1.0
     */
    public static final Sound.Type ENDERMAN_SCREAM = of("entity.enderman.scream");

    /**
     * The {@code minecraft:entity.enderman.teleport} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type ENDERMAN_TELEPORT = of("entity.enderman.teleport");

    /**
     * The {@code minecraft:entity.enderman.hurt} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type ENDERMAN_HURT = of("entity.enderman.hurt");

    /**
     * The {@code minecraft:entity.enderman.death} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type ENDERMAN_DEATH = of("entity.enderman.death");

    // --- Endermite ---
    /**
     * The {@code minecraft:entity.endermite.ambient} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type ENDERMITE_AMBIENT = of("entity.endermite.ambient");

    /**
     * The {@code minecraft:entity.endermite.hurt} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type ENDERMITE_HURT = of("entity.endermite.hurt");

    /**
     * The {@code minecraft:entity.endermite.death} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type ENDERMITE_DEATH = of("entity.endermite.death");

    // --- Pig ---
    /**
     * The {@code minecraft:entity.pig.ambient} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type PIG_AMBIENT = of("entity.pig.ambient");

    /**
     * The {@code minecraft:entity.pig.death} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type PIG_DEATH = of("entity.pig.death");

    /**
     * The {@code minecraft:entity.pig.eat} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type PIG_EAT = of("entity.pig.eat");

    /**
     * The {@code minecraft:entity.pig.hurt} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type PIG_HURT = of("entity.pig.hurt");

    /**
     * The {@code minecraft:entity.pig.step} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type PIG_STEP = of("entity.pig.step");

    // --- Pig ("mini" sound variant) ---
    /**
     * The {@code minecraft:entity.pig_mini.ambient} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type PIG_MINI_AMBIENT = of("entity.pig_mini.ambient");

    /**
     * The {@code minecraft:entity.pig_mini.death} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type PIG_MINI_DEATH = of("entity.pig_mini.death");

    /**
     * The {@code minecraft:entity.pig_mini.eat} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type PIG_MINI_EAT = of("entity.pig_mini.eat");

    /**
     * The {@code minecraft:entity.pig_mini.hurt} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type PIG_MINI_HURT = of("entity.pig_mini.hurt");

    // --- Pig ("big" sound variant) ---
    /**
     * The {@code minecraft:entity.pig_big.ambient} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type PIG_BIG_AMBIENT = of("entity.pig_big.ambient");

    /**
     * The {@code minecraft:entity.pig_big.death} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type PIG_BIG_DEATH = of("entity.pig_big.death");

    /**
     * The {@code minecraft:entity.pig_big.eat} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type PIG_BIG_EAT = of("entity.pig_big.eat");

    /**
     * The {@code minecraft:entity.pig_big.hurt} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type PIG_BIG_HURT = of("entity.pig_big.hurt");

    // --- Baby pig ---
    /**
     * The {@code minecraft:entity.baby_pig.ambient} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type BABY_PIG_AMBIENT = of("entity.baby_pig.ambient");

    /**
     * The {@code minecraft:entity.baby_pig.death} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type BABY_PIG_DEATH = of("entity.baby_pig.death");

    /**
     * The {@code minecraft:entity.baby_pig.eat} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type BABY_PIG_EAT = of("entity.baby_pig.eat");

    /**
     * The {@code minecraft:entity.baby_pig.hurt} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type BABY_PIG_HURT = of("entity.baby_pig.hurt");

    /**
     * The {@code minecraft:entity.baby_pig.step} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type BABY_PIG_STEP = of("entity.baby_pig.step");

    // --- Sheep ---
    /**
     * The {@code minecraft:entity.sheep.ambient} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type SHEEP_AMBIENT = of("entity.sheep.ambient");

    /**
     * The {@code minecraft:entity.sheep.death} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type SHEEP_DEATH = of("entity.sheep.death");

    /**
     * The {@code minecraft:entity.sheep.hurt} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type SHEEP_HURT = of("entity.sheep.hurt");

    /**
     * The {@code minecraft:entity.sheep.shear} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type SHEEP_SHEAR = of("entity.sheep.shear");

    /**
     * The {@code minecraft:entity.sheep.step} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type SHEEP_STEP = of("entity.sheep.step");

    // --- Mooshroom ---
    /**
     * The {@code minecraft:entity.mooshroom.convert} sound event, played when lightning changes the
     * colour of a mooshroom.
     *
     * @since 0.1.0
     */
    public static final Sound.Type MOOSHROOM_CONVERT = of("entity.mooshroom.convert");

    /**
     * The {@code minecraft:entity.mooshroom.eat} sound event, played when a brown mooshroom eats a
     * flower.
     *
     * @since 0.1.0
     */
    public static final Sound.Type MOOSHROOM_EAT = of("entity.mooshroom.eat");

    /**
     * The {@code minecraft:entity.mooshroom.milk} sound event, played when a bowl is filled with
     * mushroom stew.
     *
     * @since 0.1.0
     */
    public static final Sound.Type MOOSHROOM_MILK = of("entity.mooshroom.milk");

    /**
     * The {@code minecraft:entity.mooshroom.suspicious_milk} sound event, played when a bowl is
     * filled with suspicious stew.
     *
     * @since 0.1.0
     */
    public static final Sound.Type MOOSHROOM_SUSPICIOUS_MILK = of("entity.mooshroom.suspicious_milk");

    /**
     * The {@code minecraft:entity.mooshroom.shear} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type MOOSHROOM_SHEAR = of("entity.mooshroom.shear");

    // --- Experience ---
    /**
     * The {@code minecraft:entity.player.levelup} sound event, played every fifth level a player
     * reaches.
     *
     * @since 0.1.0
     */
    public static final Sound.Type PLAYER_LEVELUP = of("entity.player.levelup");

    // --- Golden dandelion ---
    /**
     * The {@code minecraft:item.golden_dandelion.use} sound event, played when a baby stops growing.
     *
     * @since 0.1.0
     */
    public static final Sound.Type GOLDEN_DANDELION_USE = of("item.golden_dandelion.use");

    /**
     * The {@code minecraft:item.golden_dandelion.unuse} sound event, played when a baby grows again.
     *
     * @since 0.1.0
     */
    public static final Sound.Type GOLDEN_DANDELION_UNUSE = of("item.golden_dandelion.unuse");

    // --- Bat ---
    /**
     * The {@code minecraft:entity.bat.ambient} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type BAT_AMBIENT = of("entity.bat.ambient");

    /**
     * The {@code minecraft:entity.bat.hurt} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type BAT_HURT = of("entity.bat.hurt");

    /**
     * The {@code minecraft:entity.bat.death} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type BAT_DEATH = of("entity.bat.death");

    /**
     * The {@code minecraft:entity.bat.takeoff} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type BAT_TAKEOFF = of("entity.bat.takeoff");

    // --- Zombie ---
    /**
     * The {@code minecraft:entity.zombie.ambient} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type ZOMBIE_AMBIENT = of("entity.zombie.ambient");

    /**
     * The {@code minecraft:entity.zombie.hurt} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type ZOMBIE_HURT = of("entity.zombie.hurt");

    /**
     * The {@code minecraft:entity.zombie.death} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type ZOMBIE_DEATH = of("entity.zombie.death");

    /**
     * The {@code minecraft:entity.zombie.step} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type ZOMBIE_STEP = of("entity.zombie.step");

    /**
     * The {@code minecraft:entity.zombie.infect} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type ZOMBIE_INFECT = of("entity.zombie.infect");

    /**
     * The {@code minecraft:entity.zombie.attack_wooden_door} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type ZOMBIE_ATTACK_WOODEN_DOOR = of("entity.zombie.attack_wooden_door");

    /**
     * The {@code minecraft:entity.zombie.break_wooden_door} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type ZOMBIE_BREAK_WOODEN_DOOR = of("entity.zombie.break_wooden_door");

    /**
     * The {@code minecraft:entity.zombie.destroy_egg} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type ZOMBIE_DESTROY_EGG = of("entity.zombie.destroy_egg");

    /**
     * The {@code minecraft:entity.zombie.converted_to_drowned} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type ZOMBIE_CONVERTED_TO_DROWNED = of("entity.zombie.converted_to_drowned");

    /**
     * The {@code minecraft:entity.zombie.converted_to_frostbite} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type ZOMBIE_CONVERTED_TO_FROSTBITE = of("entity.zombie.converted_to_frostbite");

    // --- Husk ---
    /**
     * The {@code minecraft:entity.husk.ambient} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type HUSK_AMBIENT = of("entity.husk.ambient");

    /**
     * The {@code minecraft:entity.husk.hurt} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type HUSK_HURT = of("entity.husk.hurt");

    /**
     * The {@code minecraft:entity.husk.death} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type HUSK_DEATH = of("entity.husk.death");

    /**
     * The {@code minecraft:entity.husk.step} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type HUSK_STEP = of("entity.husk.step");

    /**
     * The {@code minecraft:entity.husk.converted_to_zombie} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type HUSK_CONVERTED_TO_ZOMBIE = of("entity.husk.converted_to_zombie");

    // --- Drowned ---
    /**
     * The {@code minecraft:entity.drowned.ambient} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type DROWNED_AMBIENT = of("entity.drowned.ambient");

    /**
     * The {@code minecraft:entity.drowned.hurt} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type DROWNED_HURT = of("entity.drowned.hurt");

    /**
     * The {@code minecraft:entity.drowned.death} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type DROWNED_DEATH = of("entity.drowned.death");

    /**
     * The {@code minecraft:entity.drowned.step} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type DROWNED_STEP = of("entity.drowned.step");

    /**
     * The {@code minecraft:entity.drowned.ambient_water} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type DROWNED_AMBIENT_WATER = of("entity.drowned.ambient_water");

    /**
     * The {@code minecraft:entity.drowned.hurt_water} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type DROWNED_HURT_WATER = of("entity.drowned.hurt_water");

    /**
     * The {@code minecraft:entity.drowned.death_water} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type DROWNED_DEATH_WATER = of("entity.drowned.death_water");

    /**
     * The {@code minecraft:entity.drowned.swim} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type DROWNED_SWIM = of("entity.drowned.swim");

    /**
     * The {@code minecraft:entity.drowned.converted_to_zombie} sound event.
     *
     * @since 0.1.0
     */
    @SinceMinecraft("26.4")
    public static final Sound.Type DROWNED_CONVERTED_TO_ZOMBIE = of("entity.drowned.converted_to_zombie");

    // --- Frostbite ---
    /**
     * The {@code minecraft:entity.frostbite.ambient} sound event.
     *
     * @since 0.1.0
     */
    @SinceMinecraft("26.4")
    public static final Sound.Type FROSTBITE_AMBIENT = of("entity.frostbite.ambient");

    /**
     * The {@code minecraft:entity.frostbite.hurt} sound event.
     *
     * @since 0.1.0
     */
    @SinceMinecraft("26.4")
    public static final Sound.Type FROSTBITE_HURT = of("entity.frostbite.hurt");

    /**
     * The {@code minecraft:entity.frostbite.death} sound event.
     *
     * @since 0.1.0
     */
    @SinceMinecraft("26.4")
    public static final Sound.Type FROSTBITE_DEATH = of("entity.frostbite.death");

    /**
     * The {@code minecraft:entity.frostbite.step} sound event.
     *
     * @since 0.1.0
     */
    @SinceMinecraft("26.4")
    public static final Sound.Type FROSTBITE_STEP = of("entity.frostbite.step");

    /**
     * The {@code minecraft:item.flintandsteel.use} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type FLINTANDSTEEL_USE = of("item.flintandsteel.use");

    /**
     * The {@code minecraft:item.firecharge.use} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type FIRECHARGE_USE = of("item.firecharge.use");

    /**
     * The {@code minecraft:entity.frostbite.throw} sound event.
     *
     * @since 0.1.0
     */
    @SinceMinecraft("26.4")
    public static final Sound.Type FROSTBITE_THROW = of("entity.frostbite.throw");

    /**
     * The {@code minecraft:entity.frostbite.converted_to_zombie} sound event.
     *
     * @since 0.1.0
     */
    @SinceMinecraft("26.4")
    public static final Sound.Type FROSTBITE_CONVERTED_TO_ZOMBIE = of("entity.frostbite.converted_to_zombie");

    // --- Ice Ball ---
    /**
     * The {@code minecraft:entity.ice_ball.throw} sound event.
     *
     * @since 0.1.0
     */
    @SinceMinecraft("26.4")
    public static final Sound.Type ICE_BALL_THROW = of("entity.ice_ball.throw");

    /**
     * The {@code minecraft:entity.ice_ball.break} sound event.
     *
     * @since 0.1.0
     */
    @SinceMinecraft("26.4")
    public static final Sound.Type ICE_BALL_BREAK = of("entity.ice_ball.break");

    // --- Generic ---
    /**
     * The {@code minecraft:entity.generic.explode} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type GENERIC_EXPLODE = of("entity.generic.explode");

    /**
     * The {@code minecraft:entity.generic.burn} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type GENERIC_BURN = of("entity.generic.burn");

    // -- Player ---
    /**
     * The {@code minecraft:entity.player.attack.strong} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type PLAYER_ATTACK_STRONG = of("entity.player.attack.strong");

    /**
     * The {@code minecraft:entity.player.attack.weak} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type PLAYER_ATTACK_WEAK = of("entity.player.attack.weak");

    /**
     * The {@code minecraft:entity.player.attack.nodamage} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type PLAYER_ATTACK_NODAMAGE = of("entity.player.attack.nodamage");

    /**
     * The {@code minecraft:entity.player.attack.knockback} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type PLAYER_ATTACK_KNOCKBACK = of("entity.player.attack.knockback");

    /**
     * The {@code minecraft:entity.player.attack.crit} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type PLAYER_ATTACK_CRIT = of("entity.player.attack.crit");

    /**
     * The {@code minecraft:entity.player.attack.sweep} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type PLAYER_ATTACK_SWEEP = of("entity.player.attack.sweep");

    /**
     * The {@code minecraft:entity.player.big_fall} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type PLAYER_BIG_FALL = of("entity.player.big_fall");

    /**
     * The {@code minecraft:entity.player.small_fall} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type PLAYER_SMALL_FALL = of("entity.player.small_fall");

    /**
     * The {@code minecraft:entity.player.burp} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type PLAYER_BURP = of("entity.player.burp");

    /**
     * The {@code minecraft:entity.player.splash} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type PLAYER_SPLASH = of("entity.player.splash");

    /**
     * The {@code minecraft:entity.player.hurt} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type PLAYER_HURT = of("entity.player.hurt");

    /**
     * The {@code minecraft:entity.player.death} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type PLAYER_DEATH = of("entity.player.death");

    // --- Silverfish ---
    /**
     * The {@code minecraft:entity.silverfish.ambient} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type SILVERFISH_AMBIENT = of("entity.silverfish.ambient");

    /**
     * The {@code minecraft:entity.silverfish.hurt} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type SILVERFISH_HURT = of("entity.silverfish.hurt");

    /**
     * The {@code minecraft:entity.silverfish.death} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type SILVERFISH_DEATH = of("entity.silverfish.death");

    // --- Slime ---
    /**
     * The {@code minecraft:entity.slime.attack} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type SLIME_ATTACK = of("entity.slime.attack");

    /**
     * The {@code minecraft:entity.slime.jump} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type SLIME_JUMP = of("entity.slime.jump");

    /**
     * The {@code minecraft:entity.slime.jump_small} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type SLIME_JUMP_SMALL = of("entity.slime.jump_small");

    /**
     * The {@code minecraft:entity.slime.squish} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type SLIME_SQUISH = of("entity.slime.squish");

    /**
     * The {@code minecraft:entity.slime.squish_small} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type SLIME_SQUISH_SMALL = of("entity.slime.squish_small");

    /**
     * The {@code minecraft:entity.slime.hurt} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type SLIME_HURT = of("entity.slime.hurt");

    /**
     * The {@code minecraft:entity.slime.hurt_small} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type SLIME_HURT_SMALL = of("entity.slime.hurt_small");

    /**
     * The {@code minecraft:entity.slime.death} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type SLIME_DEATH = of("entity.slime.death");

    /**
     * The {@code minecraft:entity.slime.death_small} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type SLIME_DEATH_SMALL = of("entity.slime.death_small");

    // --- Magma cube ---
    /**
     * The {@code minecraft:entity.magma_cube.jump} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type MAGMA_CUBE_JUMP = of("entity.magma_cube.jump");

    /**
     * The {@code minecraft:entity.magma_cube.squish} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type MAGMA_CUBE_SQUISH = of("entity.magma_cube.squish");

    /**
     * The {@code minecraft:entity.magma_cube.squish_small} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type MAGMA_CUBE_SQUISH_SMALL = of("entity.magma_cube.squish_small");

    /**
     * The {@code minecraft:entity.magma_cube.hurt} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type MAGMA_CUBE_HURT = of("entity.magma_cube.hurt");

    /**
     * The {@code minecraft:entity.magma_cube.hurt_small} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type MAGMA_CUBE_HURT_SMALL = of("entity.magma_cube.hurt_small");

    /**
     * The {@code minecraft:entity.magma_cube.death} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type MAGMA_CUBE_DEATH = of("entity.magma_cube.death");

    /**
     * The {@code minecraft:entity.magma_cube.death_small} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type MAGMA_CUBE_DEATH_SMALL = of("entity.magma_cube.death_small");

    // --- Sulfur cube ---
    /**
     * The {@code minecraft:entity.sulfur_cube.jump} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type SULFUR_CUBE_JUMP = of("entity.sulfur_cube.jump");

    /**
     * The {@code minecraft:entity.sulfur_cube.absorb} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type SULFUR_CUBE_ABSORB = of("entity.sulfur_cube.absorb");

    /**
     * The {@code minecraft:entity.sulfur_cube.eject} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type SULFUR_CUBE_EJECT = of("entity.sulfur_cube.eject");

    /**
     * The {@code minecraft:entity.sulfur_cube.bounce} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type SULFUR_CUBE_BOUNCE = of("entity.sulfur_cube.bounce");

    /**
     * The {@code minecraft:entity.sulfur_cube.squish} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type SULFUR_CUBE_SQUISH = of("entity.sulfur_cube.squish");

    /**
     * The {@code minecraft:entity.sulfur_cube.hurt} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type SULFUR_CUBE_HURT = of("entity.sulfur_cube.hurt");

    /**
     * The {@code minecraft:entity.sulfur_cube.death} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type SULFUR_CUBE_DEATH = of("entity.sulfur_cube.death");

    /**
     * The {@code minecraft:entity.small_sulfur_cube.jump} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type SMALL_SULFUR_CUBE_JUMP = of("entity.small_sulfur_cube.jump");

    /**
     * The {@code minecraft:entity.small_sulfur_cube.squish} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type SMALL_SULFUR_CUBE_SQUISH = of("entity.small_sulfur_cube.squish");

    /**
     * The {@code minecraft:entity.small_sulfur_cube.hurt} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type SMALL_SULFUR_CUBE_HURT = of("entity.small_sulfur_cube.hurt");

    /**
     * The {@code minecraft:entity.small_sulfur_cube.death} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type SMALL_SULFUR_CUBE_DEATH = of("entity.small_sulfur_cube.death");

    /**
     * The {@code minecraft:entity.small_sulfur_cube.eat} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type SMALL_SULFUR_CUBE_EAT = of("entity.small_sulfur_cube.eat");

    // --- Spider ---
    /**
     * The {@code minecraft:entity.spider.ambient} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type SPIDER_AMBIENT = of("entity.spider.ambient");

    /**
     * The {@code minecraft:entity.spider.hurt} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type SPIDER_HURT = of("entity.spider.hurt");

    /**
     * The {@code minecraft:entity.spider.death} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type SPIDER_DEATH = of("entity.spider.death");

    /**
     * The {@code minecraft:entity.spider.step} sound event.
     *
     * @since 0.1.0
     */
    public static final Sound.Type SPIDER_STEP = of("entity.spider.step");

    private SoundEvents() {
    }

    /**
     * {@return the sound type of a sound event}
     *
     * @param path the sound event key, for instance {@code entity.cow.ambient}
     * @since 0.1.0
     */
    public static Sound.Type of(@KeyPattern final String path) {
        final Key key = Key.key(path);
        return () -> key;
    }
}
