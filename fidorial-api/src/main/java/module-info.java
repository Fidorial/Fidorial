import fr.fidorial.plugin.Plugin;
import fr.fidorial.plugin.PluginContext;
import org.jspecify.annotations.NullMarked;

/// Public API for writing Fidorial plugins.
///
/// Fidorial has no Forge, no Fabric and no Mixin. A plugin implements
/// [Plugin], receives a
/// [PluginContext] on load, then _subscribes to
/// events_ and _registers services_ from there.
///
/// # Getting started
///
/// - [fr.fidorial.plugin] — plugin entry point and context
/// - [fr.fidorial.event] — observe and cancel server events
/// - [fr.fidorial.service] — replace default server behaviour
/// - [fr.fidorial.entity.mob] — bend the built-in mobs, or write new ones
/// - [fr.fidorial.scheduler] — hand long work off the region threads
/// - [fr.fidorial.dialog] — show modal windows and read what players fill in
/// - [fr.fidorial.recipe] — crafting recipes, several items per slot included
/// - [fr.fidorial.registry.keys] — generated keys for blocks, items and more
/// - [fr.fidorial.world.redstone] — redstone signals, the blocks taking part in them, and the
///   engine driving them
/// - [fr.fidorial.world.farming] — soil, the plants growing on it, and the engine making
///   them grow
/// - [fr.fidorial.world.portal] — portals: their types, read from the data packs or
///   registered by plugins, their frames, and the engine sending entities from one world to the
///   other
///
/// # Threading
///
/// The world is split into independent 32×32-chunk regions, each ticking at
/// 20 TPS on its own thread. Event listeners run on the thread of the region
/// owning the block or entity — never block inside one, hand long work to the
/// [scheduler][fr.fidorial.scheduler].
///
/// # Nullability
///
/// This module is [NullMarked]: every type is
/// non-null unless explicitly annotated `@Nullable`.
///
/// @see <a href="https://fidorial.euphyllia.moe">Documentation</a>
/// @see <a href="https://github.com/Euphillya/Fidorial">GitHub</a>
@NullMarked
module fr.fidorial {
    exports fr.fidorial.annotation;
    exports fr.fidorial.attribute;
    exports fr.fidorial.chat;
    exports fr.fidorial.combat;
    exports fr.fidorial.command;
    exports fr.fidorial.dialog;
    exports fr.fidorial.entity.ai;
    exports fr.fidorial.entity.effect;
    exports fr.fidorial.entity.mob;
    exports fr.fidorial.entity.mob.ambient;
    exports fr.fidorial.entity.mob.creature;
    exports fr.fidorial.entity.mob.monster;
    exports fr.fidorial.entity.projectile;
    exports fr.fidorial.entity.variant;
    exports fr.fidorial.entity;
    exports fr.fidorial.event.chat;
    exports fr.fidorial.event.dialog;
    exports fr.fidorial.event.entity;
    exports fr.fidorial.event.farming;
    exports fr.fidorial.event.fluid;
    exports fr.fidorial.event.gamerule;
    exports fr.fidorial.event.inventory;
    exports fr.fidorial.event.map;
    exports fr.fidorial.event.mob;
    exports fr.fidorial.event.player;
    exports fr.fidorial.event.portal;
    exports fr.fidorial.event.redstone;
    exports fr.fidorial.event.server;
    exports fr.fidorial.event;
    exports fr.fidorial.gamerule;
    exports fr.fidorial.inventory;
    exports fr.fidorial.map;
    exports fr.fidorial.math;
    exports fr.fidorial.messaging;
    exports fr.fidorial.permission;
    exports fr.fidorial.plugin;
    exports fr.fidorial.recipe;
    exports fr.fidorial.registry.data;
    exports fr.fidorial.registry.keys;
    exports fr.fidorial.registry;
    exports fr.fidorial.scheduler;
    exports fr.fidorial.service;
    exports fr.fidorial.sound;
    exports fr.fidorial.status;
    exports fr.fidorial.storage.player;
    exports fr.fidorial.version;
    exports fr.fidorial.world.border;
    exports fr.fidorial.world.block.data.type;
    exports fr.fidorial.world.block.data;
    exports fr.fidorial.world.block;
    exports fr.fidorial.world.block.property;
    exports fr.fidorial.world.fluid;
    exports fr.fidorial.world.generation;
    exports fr.fidorial.world.portal;
    exports fr.fidorial.world.redstone;
    exports fr.fidorial.world.structure;
    exports fr.fidorial.world.tick;
    exports fr.fidorial.world.time;
    exports fr.fidorial.world.weather;
    exports fr.fidorial.world;
    exports fr.fidorial;
    exports fr.fidorial.command.argument;
    exports fr.fidorial.command.argument.resolvers;
    exports fr.fidorial.world.entity;
    exports fr.fidorial.protocol;
    exports fr.fidorial.world.light;
    exports fr.fidorial.testing;
    exports fr.fidorial.testing.annotation;
    exports fr.fidorial.moderation;
    exports fr.fidorial.command.argument.custom;
    exports fr.fidorial.world.biome;
    exports fr.fidorial.world.environment;
    exports fr.fidorial.world.farming;
    exports fr.fidorial.world.dimension;
    exports fr.fidorial.world.dimension.types;
    exports fr.fidorial.item;
    exports fr.fidorial.item.data;
    exports fr.fidorial.item.component;
    exports fr.fidorial.item.enchantment;
    exports fr.fidorial.event.block;
    exports fr.fidorial.event.connection;
    exports fr.fidorial.network;
    exports fr.fidorial.command.serializers;
    exports fr.fidorial.nbt;
    exports fr.fidorial.entity.player;
    exports fr.fidorial.entity.player.profile;

    uses fr.fidorial.command.argument.Arguments;
    uses fr.fidorial.command.serializers.MessageComponentSerializer;
    uses fr.fidorial.recipe.RecipeFactory;

    requires com.google.common;
    requires com.google.gson;
    requires transitive com.google.guice;
    requires transitive jakarta.inject;
    requires transitive java.desktop;
    requires transitive net.kyori.adventure.api;
    requires transitive net.kyori.adventure.key;
    requires transitive net.kyori.adventure.nbt;
    requires transitive net.kyori.adventure.text.logger.slf4j;
    requires transitive net.kyori.adventure.text.minimessage;
    requires transitive net.kyori.adventure.text.serializer.plain;

    requires static org.jetbrains.annotations;
    requires static org.jspecify;
    requires com.google.j2objc.annotations;
}
