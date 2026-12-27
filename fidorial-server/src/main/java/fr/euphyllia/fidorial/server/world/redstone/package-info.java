/// The redstone of the server: how signals are read, the order the updates of a change spread in, and the block
/// events pistons move on.
///
/// What each block does with a signal is in [its own package][fr.euphyllia.fidorial.server.world.block.redstone].
///
/// # Where the rules come from
///
/// The pages of the [Minecraft Wiki](https://minecraft.wiki), and neither the code of the game nor that of another
/// server. Every class names the pages it follows, above all:
///
/// - [Redstone mechanics](https://minecraft.wiki/w/Redstone_mechanics): strong and weak power, and which blocks
///   conduct it;
/// - [Block update](https://minecraft.wiki/w/Block_update): which blocks hear of a change, and in which order;
/// - [Tick](https://minecraft.wiki/w/Tick): scheduled ticks, block events, and the order of a game tick;
/// - [Redstone components](https://minecraft.wiki/w/Redstone_components), and the page of each of them.
///
/// Where the wiki is silent, the official client was run and looked at from the outside, never opened: what it makes
/// of a piston pushing a block, where it draws dust, what it lets a player place, which instrument it gives a note
/// block. Whatever neither tells is a choice of Fidorial.
///
/// Redstone dust is apart: how its power spreads, and the order it tells the blocks around in, are those of
/// [Alternate Current][fr.euphyllia.fidorial.server.world.block.redstone.alternatecurrent], a mod under the MIT licence.
///
/// # A game tick
///
/// On every game tick, a region runs, one step after the other for all its sections:
///
/// 1. the block ticks due, by priority then in the order they were scheduled, and the fluid ticks due;
/// 2. the block events, those they queue included: pistons start to move;
/// 3. the entities, then the blocks they touch;
/// 4. the block entities: hoppers, blocks on the move, daylight detectors;
/// 5. the memory of the torches that burn out, then farming.
///
/// What players do runs before all of that, which is the same as at the end of the game tick before.
///
/// # Regions and chunks
///
/// What is loaded and lies close together is one region, ticked by one thread: a circuit crosses its chunks and its
/// sections without noticing them. Two regions always have chunks that are not loaded between them, and merge once what
/// is loaded joins them. What waits in a section, scheduled ticks and block events, stays with it whatever region runs
/// it, and keeps it ticking even if no player nor mob is there; so do its block entities and its entities.
///
/// So a circuit never meets another region, but it does meet chunks that are not loaded: those nobody sees are
/// unloaded every few seconds. Nothing is known of what is there. A block within two blocks of such a chunk, as far as a
/// signal reaches, waits for it rather than taking it for empty: it hears of no update, and its ticks are put off. Once
/// the chunk is loaded, the block catches up, then the blocks of that chunk are told of what they missed. It is saved
/// with its own chunk meanwhile. In a chunk kept loaded on purpose, blocks do not wait for chunks that may never be loaded:
/// they go on as if nothing were there, and catch up all the same.
///
/// This border is a choice of Fidorial. The game loads such a chunk for a moment, says
/// [Chunk](https://minecraft.wiki/w/Chunk), so that updates go on through it: here, the whole region would have to stop
/// until it is read.
package fr.euphyllia.fidorial.server.world.redstone;
