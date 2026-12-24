package fr.euphyllia.fidorial.server.world.block.redstone;

import fr.fidorial.registry.RegistryKey;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.sound.SoundEventDefinition;
import fr.fidorial.world.block.BlockType;

/// What a button, a pressure plate, a door, a trapdoor or a fence gate is made of, which tells how it sounds
/// and whether a hand works it.
enum BlockMaterial {
    WOOD("wooden", ""),
    BAMBOO("bamboo_wood", "bamboo_wood_"),
    CHERRY("cherry_wood", "cherry_wood_"),
    NETHER_WOOD("nether_wood", "nether_wood_"),
    STONE("stone", ""),
    IRON("iron", ""),
    COPPER("copper", ""),
    METAL("metal", "");

    private final String family;
    private final String gatePrefix;

    BlockMaterial(final String family, final String gatePrefix) {
        this.family = family;
        this.gatePrefix = gatePrefix;
    }

    /// {@return the material a block is made of, told by its name}
    static BlockMaterial of(final TypedKey<BlockType> block) {
        final String name = block.key().value();
        if (name.startsWith("bamboo_")) {
            return BAMBOO;
        }
        if (name.startsWith("cherry_")) {
            return CHERRY;
        }
        if (name.startsWith("crimson_") || name.startsWith("warped_")) {
            return NETHER_WOOD;
        }
        if (name.startsWith("stone_") || name.startsWith("polished_blackstone_")) {
            return STONE;
        }
        if (name.startsWith("iron_")) {
            return IRON;
        }
        if (name.contains("copper_")) {
            return COPPER;
        }
        return name.contains("_weighted_") ? METAL : WOOD;
    }

    boolean isWooden() {
        return this == WOOD || this == BAMBOO || this == CHERRY || this == NETHER_WOOD;
    }

    /// {@return {@code true} if a player opens and closes a door of this material by hand}
    boolean opensByHand() {
        return this != IRON;
    }

    TypedKey<SoundEventDefinition> buttonClick(final boolean on) {
        return sound(family + "_button.click_" + (on ? "on" : "off"));
    }

    TypedKey<SoundEventDefinition> plateClick(final boolean on) {
        return sound(family + "_pressure_plate.click_" + (on ? "on" : "off"));
    }

    TypedKey<SoundEventDefinition> door(final boolean open) {
        return sound(family + "_door." + (open ? "open" : "close"));
    }

    TypedKey<SoundEventDefinition> trapdoor(final boolean open) {
        return sound(family + "_trapdoor." + (open ? "open" : "close"));
    }

    TypedKey<SoundEventDefinition> fenceGate(final boolean open) {
        return sound(gatePrefix + "fence_gate." + (open ? "open" : "close"));
    }

    private static TypedKey<SoundEventDefinition> sound(final String name) {
        return TypedKey.withRegistry(RegistryKey.SOUND_EVENT, "minecraft:block." + name);
    }
}
