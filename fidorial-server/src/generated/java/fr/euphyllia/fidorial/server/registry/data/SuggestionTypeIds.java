package fr.euphyllia.fidorial.server.registry.data;

import fr.fidorial.annotation.MinecraftData;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import net.kyori.adventure.key.Key;

/// Network IDs for entries in the `minecraft:command_suggestion_type` registry.
///
/// Generated from Mojang's registry report; do not edit.
@MinecraftData
public interface SuggestionTypeIds {
    /// Returned by [#id(Key)] when the identifier is unknown.
    int UNKNOWN = -1;

    /// `minecraft:ask_server`
    int ASK_SERVER_SUGGESTION_ID = 0;

    /// `minecraft:available_sounds`
    int AVAILABLE_SOUNDS_SUGGESTION_ID = 1;

    /// `minecraft:literal`
    int LITERAL_SUGGESTION_ID = 4;

    /// `minecraft:post_effects`
    int POST_EFFECTS_SUGGESTION_ID = 3;

    /// `minecraft:summonable_entities`
    int SUMMONABLE_ENTITIES_SUGGESTION_ID = 2;

    /// Identifier to protocol ID lookup table.
    Object2IntMap<Key> BY_IDENTIFIER = new Object2IntOpenHashMap<>(
        new Key[] {
            Key.key("ask_server"),
            Key.key("available_sounds"),
            Key.key("literal"),
            Key.key("post_effects"),
            Key.key("summonable_entities")
        },
        new int[] {
            ASK_SERVER_SUGGESTION_ID,
            AVAILABLE_SOUNDS_SUGGESTION_ID,
            LITERAL_SUGGESTION_ID,
            POST_EFFECTS_SUGGESTION_ID,
            SUMMONABLE_ENTITIES_SUGGESTION_ID
        }
    );

    /// Resolves the protocol ID for a namespaced identifier.
    ///
    /// @param identifier namespaced identifier, e.g. `Key.key("minecraft", "chest")`
    /// @return the protocol ID, or [#UNKNOWN] when the identifier is unknown
    static int id(final Key identifier) {
        return BY_IDENTIFIER.getOrDefault(identifier, UNKNOWN);
    }
}
