package fr.fidorial.world.structure;

import fr.fidorial.math.BlockPosition;
import fr.fidorial.math.Position;
import fr.fidorial.world.World;
import net.kyori.adventure.key.Key;
import org.jspecify.annotations.Nullable;

import java.nio.file.Path;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.CompletableFuture;

/// Entry point to the structures of the server: those of the data packs, and the templates plugins read
/// from files or copy from worlds.
///
/// @since 0.1.0
public interface StructureManager {

    /// @return the loaded packs, in load order (later packs override earlier ones)
    List<Datapack> datapacks();

    /// @return every template identifier available
    Set<Key> templates();

    /// Loads (or returns the cached) template.
    ///
    /// @param key the template identifier
    /// @return the template, empty when unknown or unreadable
    Optional<StructureTemplate> template(Key key);

    /// Reads a template from a `.nbt` file, as a structure block saves it, compressed or not. The template
    /// stays apart from those of the data packs: [#templates()] does not list it. The blocks this server
    /// does not know are left out of it.
    ///
    /// @param key  the name of the template, for instance `myplugin:island`
    /// @param file the file
    /// @return a future completing with the template, or completing exceptionally with an
    ///         [java.io.UncheckedIOException] when the file cannot be read
    /// @since 0.1.0
    CompletableFuture<StructureTemplate> load(Key key, Path file);

    /// @return every jigsaw structure identifier available (`worldgen/structure`)
    Set<Key> structures();

    /// Pastes a template into a world.
    ///
    /// @param world    the target world
    /// @param origin   the lowest corner before rotation
    /// @param template the template identifier
    /// @param rotation the rotation to apply around `origin`
    /// @return the number of blocks written, completed once every chunk has been updated
    CompletableFuture<Integer> placeTemplate(World world, Position origin, Key template, StructureRotation rotation);

    /// Places a template in a world, each chunk it covers on the thread owning that chunk, loading it when
    /// needed. Its entities come once its blocks are placed, those the server cannot create left out.
    ///
    /// @param world     the world
    /// @param origin    the lowest corner of the template before it turns
    /// @param template  a template of this server, from [#template(Key)] or [#load(Key, Path)]
    /// @param placement how to place it
    /// @return a future completing with the number of blocks written, once every chunk is updated
    /// @throws IllegalArgumentException if the template does not come from this server
    /// @since 0.1.0
    CompletableFuture<Integer> placeTemplate(World world, Position origin, StructureTemplate template, StructurePlacement placement);

    /// Copies a part of a world into a template, as a structure block saves it: the blocks of the part with
    /// their block entities, structure voids left out, and if asked the entities standing in it, players left
    /// out. Each chunk is read on the thread owning it, loading it when needed.
    ///
    /// @param key      the name of the template, for instance `myplugin:island`
    /// @param world    the world
    /// @param from     a corner of the part
    /// @param to       the opposite corner, inside the part as well
    /// @param entities whether the entities of the part come into the template
    /// @return a future completing with the template
    /// @since 0.1.0
    CompletableFuture<StructureTemplate> copy(Key key, World world, BlockPosition from, BlockPosition to, boolean entities);

    /// Writes a template to a `.nbt` file, compressed as a structure block saves it, making the folders up to
    /// it when needed.
    ///
    /// @param template a template of this server
    /// @param file     the file, replaced if it exists
    /// @return a future completing once the file is written, or completing exceptionally with an
    ///         [java.io.UncheckedIOException] when it cannot be
    /// @throws IllegalArgumentException if the template does not come from this server
    /// @since 0.1.0
    CompletableFuture<@Nullable Void> write(StructureTemplate template, Path file);

    /// Assembles and places a jigsaw structure. The biome filter of the
    /// structure is ignored.
    ///
    /// @param world     the target world
    /// @param position  the block whose chunk hosts the structure start
    /// @param structure the structure identifier
    /// @return the number of pieces placed, `0` when the structure could not be assembled
    CompletableFuture<Integer> placeStructure(World world, Position position, Key structure);

    /// Searches the nearest start of a structure that world generation would place.
    ///
    /// @param world       the world to search
    /// @param origin      the search centre
    /// @param structure   the structure identifier
    /// @param radiusCells how many placement cells to scan around the origin
    /// @return the start position, or empty when none was found in range
    CompletableFuture<Optional<BlockPosition>> locate(World world, Position origin, Key structure, int radiusCells);

    /// Reads the datapacks again. Chunks generated from now on use the new content; chunks already
    /// generated keep what they have.
    ///
    /// @return completed once the new content is live
    CompletableFuture<@Nullable Void> reload();
}
