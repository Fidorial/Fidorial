package fr.fidorial.registrygen.model;

/// Per-entity metadata sourced from PrismarineJS's `minecraft-data` entities report.
///
/// Mojang's registry report carries the wire ID but no hitbox, so the dimensions come
/// from here. The `id` field is Prismarine's own numbering and is deliberately
/// ignored: the only authority for a network ID is `registries.json`.
///
/// @param name        unnamespaced entity identifier, e.g. `"zombie"`
/// @param displayName the English name, e.g. `"Zombie"`
/// @param width       hitbox width in blocks
/// @param height      hitbox height in blocks
/// @param type        Prismarine's loose classification: `animal`, `hostile`,
///                    `water_creature`, `ambient`, `projectile`,
///                    `mob`, `passive`, `living`, `player` or
///                    `other`
///
/// @since 0.1.0
public record PrismarineEntityDefinition(
        String name,
        String displayName,
        float width,
        float height,
        String type) {
}
