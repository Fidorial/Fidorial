package fr.fidorial.registry.keys;

import fr.fidorial.annotation.MinecraftData;
import fr.fidorial.registry.RegistryKey;
import fr.fidorial.registry.TagKey;
import fr.fidorial.registry.data.Timeline;
import net.kyori.adventure.key.KeyPattern;

/// Keys of the vanilla tags of the `minecraft:timeline` registry.
@MinecraftData
public final class TimelineTagKeys {
    /// Tag `#minecraft:in_end`.
    public static final TagKey<Timeline> IN_END = create("in_end");

    /// Tag `#minecraft:in_nether`.
    public static final TagKey<Timeline> IN_NETHER = create("in_nether");

    /// Tag `#minecraft:in_overworld`.
    public static final TagKey<Timeline> IN_OVERWORLD = create("in_overworld");

    /// Tag `#minecraft:universal`.
    public static final TagKey<Timeline> UNIVERSAL = create("universal");

    private TimelineTagKeys() {
        throw new UnsupportedOperationException("TimelineTagKeys cannot be instantiated.");
    }

    private static TagKey<Timeline> create(@KeyPattern final String value) {
        return TagKey.withRegistry(RegistryKey.TIMELINE, value);
    }
}
