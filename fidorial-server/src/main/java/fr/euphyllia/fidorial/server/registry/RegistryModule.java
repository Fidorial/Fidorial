package fr.euphyllia.fidorial.server.registry;

import fr.euphyllia.fidorial.server.bootstrap.GameBootstrap;
import fr.euphyllia.fidorial.server.datapack.DatapackContents;
import fr.euphyllia.fidorial.server.datapack.DatapackLoader;
import fr.euphyllia.fidorial.server.entity.effect.FidorialMobEffectRegistry;
import fr.euphyllia.fidorial.server.entity.mob.FidorialMobRegistry;
import fr.euphyllia.fidorial.server.item.FidorialItemRegistry;
import fr.euphyllia.fidorial.server.item.enchantment.FidorialEnchantments;
import fr.euphyllia.fidorial.server.lifecycle.ServerModule;
import fr.euphyllia.fidorial.server.lifecycle.ServiceRegistrar;
import fr.euphyllia.fidorial.server.permission.FidorialPermissionRegistry;
import fr.euphyllia.fidorial.server.recipe.FidorialRecipeRegistry;
import fr.euphyllia.fidorial.server.recipe.VanillaRecipeLoader;
import fr.euphyllia.fidorial.server.translation.BuiltInTranslationStore;
import fr.euphyllia.fidorial.server.world.BlockStateRegistry;
import fr.euphyllia.fidorial.server.world.block.BarrelBlock;
import fr.euphyllia.fidorial.server.world.block.FidorialBlockRegistry;
import fr.euphyllia.fidorial.server.world.block.chest.ChestBlocks;
import fr.euphyllia.fidorial.server.world.block.dispenser.DispenserBlock;
import fr.euphyllia.fidorial.server.world.block.farming.BuiltinFarming;
import fr.euphyllia.fidorial.server.world.block.hopper.HopperBlock;
import fr.euphyllia.fidorial.server.world.block.redstone.BuiltinRedstone;
import fr.euphyllia.fidorial.server.world.farming.FidorialFarmingRegistry;
import fr.euphyllia.fidorial.server.world.fluid.BubbleColumnBlock;
import fr.euphyllia.fidorial.server.world.fluid.FluidBlock;
import fr.euphyllia.fidorial.server.world.loot.BlockLootTables;
import fr.euphyllia.fidorial.server.world.portal.BuiltinPortals;
import fr.euphyllia.fidorial.server.world.portal.FidorialPortalRegistry;
import fr.euphyllia.fidorial.server.world.redstone.FidorialRedstoneRegistry;
import fr.fidorial.entity.mob.MobRegistry;
import fr.fidorial.permission.PermissionRegistry;
import fr.fidorial.plugin.Plugin;
import fr.fidorial.registry.GameRegistries;
import fr.fidorial.registry.RegistryKey;
import fr.fidorial.registry.data.Item;
import fr.fidorial.registry.keys.BlockTransformerKeys;
import fr.fidorial.registry.keys.ItemTagKeys;
import fr.fidorial.world.block.BlockType;
import net.kyori.adventure.key.Key;
import net.kyori.adventure.text.logger.slf4j.ComponentLogger;
import org.jspecify.annotations.Nullable;

import java.io.IOException;
import java.nio.file.Path;

/**
 * Game data: the registries, filled with the vanilla data as soon as the module is built so that
 * commands can use them, then with the data packs on load; and the content defined in code: blocks,
 * items, mobs, effects, permissions, recipes, redstone, farming behaviours, portals and translations.
 *
 * <p>This is the server's implementation of the {@link GameRegistries} API.</p>
 */
public final class RegistryModule implements ServerModule, GameRegistries {

    private static final ComponentLogger LOGGER = ComponentLogger.logger(RegistryModule.class);

    private final Path datapacksFolder;
    private final DatapackLoader datapackLoader = new DatapackLoader();
    private final ServerRegistries registries = ServerRegistries.load();
    private final FidorialEnchantments enchantments = new FidorialEnchantments(registries);
    private final FidorialBlockRegistry blocks = GameBootstrap.blockRegistry();
    private final BlockStateRegistry blockStates = new BlockStateRegistry(blocks);
    private final FidorialItemRegistry items = new FidorialItemRegistry();
    private final FidorialMobRegistry mobs = new FidorialMobRegistry();
    private final FidorialMobEffectRegistry effects = new FidorialMobEffectRegistry();
    private final FidorialPermissionRegistry permissions = new FidorialPermissionRegistry();
    private final BuiltInTranslationStore translations = new BuiltInTranslationStore();
    private final FidorialRecipeRegistry recipes =
            new FidorialRecipeRegistry((tag, item) -> registries.registry(RegistryKey.ITEM).isTagged(item, tag));
    private final FidorialRedstoneRegistry redstone = new FidorialRedstoneRegistry();
    private final FidorialFarmingRegistry farming = new FidorialFarmingRegistry();
    private final FidorialPortalRegistry portals = new FidorialPortalRegistry(registries);
    private volatile DatapackContents datapacks = DatapackContents.empty();

    /**
     * @param datapacksFolder the folder of the data packs
     */
    public RegistryModule(final Path datapacksFolder) {
        this.datapacksFolder = datapacksFolder;
        ChestBlocks.ALL.forEach(chest -> redstone.attachVanilla(chest.key(), chest));
        redstone.attachVanilla(BarrelBlock.KEY, BarrelBlock.INSTANCE);
        redstone.attachVanilla(HopperBlock.KEY, HopperBlock.INSTANCE);
        DispenserBlock.ALL.forEach(dispenser -> redstone.attachVanilla(dispenser.key(), dispenser));
        redstone.attachVanilla(FluidBlock.WATER.key(), FluidBlock.WATER);
        redstone.attachVanilla(FluidBlock.LAVA.key(), FluidBlock.LAVA);
        redstone.attachVanilla(BubbleColumnBlock.KEY, BubbleColumnBlock.INSTANCE);
        BuiltinRedstone.attach(redstone);
    }

    @Override
    public void registerServices(final ServiceRegistrar services) {
        services.provide(PermissionRegistry.class, permissions);
        services.provide(MobRegistry.class, mobs);
    }

    @Override
    public void load() {
        bootstrapFarming();
        BuiltinPortals.register(portals);
        translations.load();

        try {
            reloadDatapacks();
        } catch (final IOException failure) {
            LOGGER.error("[datapacks] Unable to read {}, only the bundled datapacks are loaded", datapacksFolder, failure);
            datapacks = datapackLoader.bundled();
            registries.applyDatapackTags(datapacks);
        }

        final VanillaRecipeLoader loader = new VanillaRecipeLoader(registries.registry(RegistryKey.ITEM)::contains);
        recipes.loadVanilla(loader.load());
        LOGGER.info("Loaded {} vanilla crafting recipes, {} other vanilla recipes are not supported yet",
                recipes.recipes().size(), loader.skipped().values().stream().mapToInt(Integer::intValue).sum());
    }

    /**
     * Farming reads tags and loot tables: both go through the registries, so that what a data pack
     * adds to a tag counts from the next time the tag is read.
     */
    private void bootstrapFarming() {
        final ServerRegistry<Item> itemRegistry = registries.registry(RegistryKey.ITEM);
        final ServerRegistry<BlockType> blockRegistry = registries.registry(RegistryKey.BLOCK);
        BlockLootTables.bootstrap(itemRegistry::contains, itemRegistry::isTagged, blockRegistry::isTagged);
        farming.blockTags(blockRegistry::isTagged);
        farming.hoeTag(itemRegistry::isTagged, ItemTagKeys.HOES);
        BuiltinFarming.attach(farming);
        final int tillages = BuiltinFarming.declareTillage(
                farming, registries.registry(RegistryKey.BLOCK_TRANSFORMER).data(BlockTransformerKeys.HOE));
        LOGGER.debug("{} blocks take part in farming, hoes follow {} rules", farming.blocks().size(), tillages);
    }

    /**
     * Reads the data packs again and applies their tags.
     * Clients are resynced if a tag of a synced registry changed.
     *
     * @throws IOException if the data packs cannot be read
     */
    public void reloadDatapacks() throws IOException {
        datapacks = datapackLoader.load(datapacksFolder);
        registries.applyDatapackTags(datapacks);
    }

    /**
     * Once started, changing a client-synchronised registry sends the players back to the
     * configuration phase to resync them.
     *
     * @param started whether players may be connected
     */
    public void setStarted(final boolean started) {
        registries.setStarted(started);
    }

    /**
     * Removes what a plugin added to the registries.
     */
    public void unregisterAll(final Plugin plugin) {
        registries.unregisterAll(plugin);
        enchantments.detachAll(plugin);
        recipes.unregisterAll(plugin);
        redstone.detachAll(plugin);
        farming.detachAll(plugin);
        portals.unregisterAll(plugin);
    }

    @Override
    public <T> ServerRegistry<T> registry(final RegistryKey<T> key) {
        return registries.registry(key);
    }

    @Override
    public <T> WritableServerRegistry<T> writable(final RegistryKey<T> key) {
        return registries.writable(key);
    }

    /**
     * {@return the registry named {@code name}, {@code null} if there is none}
     */
    public @Nullable ServerRegistry<?> registry(final Key name) {
        return registries.registry(name);
    }

    public ServerRegistries serverRegistries() {
        return registries;
    }

    /**
     * {@return the data packs, read on load and on every reload}
     */
    public DatapackContents datapacks() {
        return datapacks;
    }

    @Override
    public FidorialEnchantments enchantments() {
        return enchantments;
    }

    public FidorialBlockRegistry blocks() {
        return blocks;
    }

    public BlockStateRegistry blockStates() {
        return blockStates;
    }

    @Override
    public FidorialItemRegistry items() {
        return items;
    }

    @Override
    public FidorialRecipeRegistry recipes() {
        return recipes;
    }

    @Override
    public FidorialRedstoneRegistry redstone() {
        return redstone;
    }

    @Override
    public FidorialFarmingRegistry farming() {
        return farming;
    }

    @Override
    public FidorialPortalRegistry portals() {
        return portals;
    }

    @Override
    public FidorialMobRegistry mobs() {
        return mobs;
    }

    @Override
    public FidorialMobEffectRegistry effects() {
        return effects;
    }

    @Override
    public FidorialPermissionRegistry permissions() {
        return permissions;
    }

    public BuiltInTranslationStore translations() {
        return translations;
    }
}
