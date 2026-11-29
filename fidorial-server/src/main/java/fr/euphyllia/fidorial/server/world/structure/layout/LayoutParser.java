package fr.euphyllia.fidorial.server.world.structure.layout;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import fr.euphyllia.fidorial.server.world.structure.worldgen.HeightProvider;
import net.kyori.adventure.key.Key;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;

/**
 * Reads the settings of the structure types laid out from templates, or drawn in code for those whose buildings no
 * data pack provides.
 */
public final class LayoutParser {

    /**
     * The structure types laid out without jigsaw pools, each with how its settings are read.
     */
    private static final Map<Key, Function<JsonObject, StructureLayout>> LAYOUTS = Map.ofEntries(
            layout("igloo", object -> new IglooLayout()),
            layout("shipwreck", object -> new ShipwreckLayout(bool(object, "is_beached", false))),
            layout("ocean_ruin", object -> new OceanRuinLayout(
                    "warm".equals(string(object, "biome_temp", "cold")),
                    number(object, "large_probability", 0.0F),
                    number(object, "cluster_probability", 0.0F))),
            layout("nether_fossil", object -> new NetherFossilLayout(object.has("height")
                    ? HeightProvider.parse(object.get("height"))
                    : (random, minY, height) -> random.nextIntBetweenInclusive(32, minY + height - 3))),
            layout("ruined_portal", object -> new RuinedPortalLayout(setups(object))),
            layout("woodland_mansion", object -> new MansionLayout()),
            layout("end_city", object -> new EndCityLayout()),
            layout("buried_treasure", object -> new BuriedTreasureLayout()),
            layout("swamp_hut", object -> new SwampHutLayout()),
            layout("desert_pyramid", object -> new DesertPyramidLayout()),
            layout("jungle_temple", object -> new JungleTempleLayout()),
            layout("mineshaft", object -> new MineshaftLayout(
                    MineshaftLayout.Kind.byName(string(object, "mineshaft_type", "normal")))));

    /**
     * The types {@link #parse} understands.
     */
    public static final Set<Key> TYPES = LAYOUTS.keySet();

    private LayoutParser() {
    }

    /**
     * {@return the layout of a structure, or {@code null} if its type is not one of {@link #TYPES}}
     *
     * @param type   the type of the structure
     * @param object the structure, as in {@code worldgen/structure}
     */
    public static @Nullable StructureLayout parse(final Key type, final JsonObject object) {
        final Function<JsonObject, StructureLayout> layout = LAYOUTS.get(type);
        return layout == null ? null : layout.apply(object);
    }

    private static Map.Entry<Key, Function<JsonObject, StructureLayout>> layout(final String type,
                                                                                final Function<JsonObject, StructureLayout> layout) {
        return Map.entry(Key.key(type), layout);
    }

    private static List<RuinedPortalLayout.Setup> setups(final JsonObject object) {
        final List<RuinedPortalLayout.Setup> setups = new ArrayList<>();
        if (!object.has("setups")) {
            return setups;
        }
        for (final JsonElement element : object.getAsJsonArray("setups")) {
            final JsonObject setup = element.getAsJsonObject();
            setups.add(new RuinedPortalLayout.Setup(
                    RuinedPortalLayout.Placement.byName(string(setup, "placement", "on_land_surface")),
                    number(setup, "air_pocket_probability", 0.0F),
                    number(setup, "mossiness", 0.0F),
                    bool(setup, "overgrown", false),
                    bool(setup, "vines", false),
                    bool(setup, "can_be_cold", false),
                    bool(setup, "replace_with_blackstone", false),
                    number(setup, "weight", 1.0F)));
        }
        return setups;
    }

    private static String string(final JsonObject object, final String member, final String fallback) {
        final JsonElement element = object.get(member);
        return element == null || element.isJsonNull() ? fallback : element.getAsString();
    }

    private static float number(final JsonObject object, final String member, final float fallback) {
        final JsonElement element = object.get(member);
        return element == null || element.isJsonNull() ? fallback : element.getAsFloat();
    }

    private static boolean bool(final JsonObject object, final String member, final boolean fallback) {
        final JsonElement element = object.get(member);
        return (element == null || element.isJsonNull()) ? fallback : element.getAsBoolean();
    }
}
