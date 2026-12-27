/// The blocks redstone circuits are made of, and those that react to a signal: one class per kind of block, all
/// attached by [BuiltinRedstone].
///
/// A class is both the [BlockBehaviour] of its block, how it is placed and used, and its [RedstoneBehaviour], what it
/// emits and how it follows what is around it. What a block remembers is in its state or its block entity, so that
/// it is saved with its chunk; nothing is kept beside them but the turns of the redstone torches of the last
/// seconds, in [TorchBurnouts].
///
/// What they have in common is in [RedstoneBlock], then in [SignalBlock] for those that give a signal and in
/// [PoweredBlock] for those that do something of the one they get as soon as it comes or goes.
///
/// - Wires and logic: [RedstoneDustBlock], which gets its power as
///   [Alternate Current][fr.euphyllia.fidorial.server.world.block.redstone.alternatecurrent] has it, [RepeaterBlock],
///   [ComparatorBlock], [RedstoneTorchBlock], [ObserverBlock];
/// - what gives a signal: [LeverBlock], [ButtonBlock], [PressurePlateBlock], [TripwireBlock] and
///   [TripwireHookBlock], [TargetBlock], [DaylightDetectorBlock], [LightningRodBlock], [RedstoneSourceBlock],
///   [EmittingBlock];
/// - what a comparator reads: [MeasuredBlock], next to the containers;
/// - what a signal works: [PistonBlock], [RedstoneLampBlock], [CopperBulbBlock], [DoorBlock], [TrapdoorBlock],
///   [FenceGateBlock], [NoteBlockBlock], [BellBlock], [TntBlock], [RailBlock], [MobHeadBlock].
///
/// Hoppers, dispensers, droppers, crafters and trapped chests are with the other containers.
///
/// The rules come from the wiki, as told in the package of [the engine][fr.euphyllia.fidorial.server.world.redstone].
package fr.euphyllia.fidorial.server.world.block.redstone;

import fr.fidorial.world.block.BlockBehaviour;
import fr.fidorial.world.redstone.RedstoneBehaviour;
