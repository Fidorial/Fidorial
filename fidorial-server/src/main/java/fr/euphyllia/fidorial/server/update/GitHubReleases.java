package fr.euphyllia.fidorial.server.update;

import com.google.common.base.Preconditions;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import fr.euphyllia.fidorial.server.VersionConstants;
import org.jspecify.annotations.Nullable;

import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Reads the builds published as releases of the Fidorial repository, through the GitHub REST API. Only the latest
 * page of releases is read: it holds the latest builds of every Minecraft version still built.
 *
 * <p>GitHub lets an address make 60 requests an hour without a token. The answer is asked again with its
 * {@code ETag}, so that an unchanged list costs nothing. Not safe for use by several threads at once.</p>
 */
public final class GitHubReleases {

    public static final URI RELEASES = URI.create("https://api.github.com/repos/Fidorial/Fidorial/releases?per_page=100");

    private static final Duration TIMEOUT = Duration.ofSeconds(20);
    private static final int OK = 200;
    private static final int NOT_MODIFIED = 304;

    private final HttpClient client;
    private final URI releases;
    private @Nullable String etag;
    private List<PublishedBuild> known = List.of();

    public GitHubReleases(final HttpClient client) {
        this(client, RELEASES);
    }

    /**
     * @param client   the client asking for the releases
     * @param releases the address answering as the GitHub "list releases" endpoint, {@link #RELEASES} but in tests
     */
    public GitHubReleases(final HttpClient client, final URI releases) {
        Preconditions.checkArgument(client != null, "The HTTP client must not be null");
        Preconditions.checkArgument(releases != null, "The address of the releases must not be null");
        this.client = client;
        this.releases = releases;
    }

    /**
     * {@return the builds published on GitHub}
     *
     * @throws IOException          if GitHub cannot be reached, or does not answer with a list of releases
     * @throws InterruptedException if the thread is interrupted while waiting for GitHub
     */
    public List<PublishedBuild> fetch() throws IOException, InterruptedException {
        final HttpRequest.Builder request = HttpRequest.newBuilder(releases)
                .timeout(TIMEOUT)
                .header("Accept", "application/vnd.github+json")
                .header("X-GitHub-Api-Version", "2022-11-28")
                .header("User-Agent", "Fidorial/" + VersionConstants.SERVER_VERSION)
                .GET();
        final String previous = etag;
        if (previous != null) {
            request.header("If-None-Match", previous);
        }
        final HttpResponse<String> response = client.send(request.build(),
                HttpResponse.BodyHandlers.ofString(StandardCharsets.UTF_8));
        if (response.statusCode() == NOT_MODIFIED && previous != null) {
            return known;
        }
        if (response.statusCode() != OK) {
            final boolean limited = response.headers().firstValue("x-ratelimit-remaining").filter("0"::equals).isPresent();
            throw new IOException("GitHub answered " + response.statusCode()
                    + (limited ? " (too many requests from this address for now)" : ""));
        }
        final List<PublishedBuild> builds;
        try {
            builds = List.copyOf(parse(response.body()));
        } catch (final JsonParseException | IllegalStateException | UnsupportedOperationException e) {
            throw new IOException("GitHub answered with something else than a list of releases", e);
        }
        known = builds;
        etag = response.headers().firstValue("ETag").orElse(null);
        return builds;
    }

    /**
     * {@return the builds of a GitHub "list releases" answer, leaving out drafts and the releases that are not builds}
     *
     * @param json the answer
     * @throws JsonParseException    if the answer is not JSON
     * @throws IllegalStateException if the answer is not a list of releases
     */
    public static List<PublishedBuild> parse(final String json) {
        final JsonArray releases = JsonParser.parseString(json).getAsJsonArray();
        final List<PublishedBuild> builds = new ArrayList<>(releases.size());
        for (final JsonElement element : releases) {
            final JsonObject release = element.getAsJsonObject();
            if (bool(release, "draft")) {
                continue;
            }
            final Optional<String> tag = string(release, "tag_name");
            final Optional<URI> page = string(release, "html_url").flatMap(GitHubReleases::uri);
            if (tag.isPresent() && page.isPresent()) {
                PublishedBuild.fromTag(tag.get(), page.get()).ifPresent(builds::add);
            }
        }
        return builds;
    }

    private static boolean bool(final JsonObject object, final String field) {
        final JsonElement value = object.get(field);
        return value != null && value.isJsonPrimitive() && value.getAsJsonPrimitive().isBoolean() && value.getAsBoolean();
    }

    private static Optional<String> string(final JsonObject object, final String field) {
        final JsonElement value = object.get(field);
        return value != null && value.isJsonPrimitive() && value.getAsJsonPrimitive().isString()
                ? Optional.of(value.getAsString())
                : Optional.empty();
    }

    private static Optional<URI> uri(final String address) {
        try {
            return Optional.of(new URI(address));
        } catch (final URISyntaxException notAnAddress) {
            return Optional.empty();
        }
    }
}
