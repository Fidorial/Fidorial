package fr.euphyllia.fidorial.server.world.structure.layout;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import fr.euphyllia.fidorial.server.world.structure.worldgen.HeightProvider;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/**
 * Reads the settings of the structure types laid out from templates.
 */
public final class LayoutParser {

    /**
     * The types {@link #parse} understands, without their namespace.
     */
    public static final Set<String> TYPES = Set.of("igloo", "shipwreck", "ocean_ruin", "nether_fossil", "ruined_portal",
            "woodland_mansion", "end_city");

    private LayoutParser() {
    }

    /**
     * {@return the layout of a structure, or {@code null} if its type is not one of {@link #TYPES}}
     *
     * @param type   the type of the structure, without its namespace
     * @param object the structure, as in {@code worldgen/structure}
     */
    public static @Nullable StructureLayout parse(final String type, final JsonObject object) {
        return switch (type) {
            case "igloo" -> new IglooLayout();
            case "shipwreck" -> new ShipwreckLayout(bool(object, "is_beached", false));
            case "ocean_ruin" -> new OceanRuinLayout(
                    "warm".equals(string(object, "biome_temp", "cold")),
                    number(object, "large_probability", 0.0F),
                    number(object, "cluster_probability", 0.0F));
            case "nether_fossil" -> new NetherFossilLayout(object.has("height")
                    ? HeightProvider.parse(object.get("height"))
                    : (random, minY, height) -> random.nextIntBetweenInclusive(32, minY + height - 3));
            case "ruined_portal" -> new RuinedPortalLayout(setups(object));
            case "woodland_mansion" -> new MansionLayout();
            case "end_city" -> new EndCityLayout();
            default -> null;
        };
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
