package fr.fidorial.registrygen.model;

/// Per-block lighting data sourced from PrismarineJS's `minecraft-data` blocks report.
///
/// Mojang's own reports don't expose light emission or opacity, so this is sourced from an
/// independent, community-maintained project instead.
///
/// @param name        unnamespaced block identifier, e.g. `"oak_log"`
/// @param emitLight   light level emitted by the block, `0-15`
/// @param filterLight light removed by the block as it passes through it, `0-15` (opacity)
/// @since 0.1.0
public record PrismarineBlockLightPropertiesDefinition(String name, int emitLight, int filterLight) {
}
