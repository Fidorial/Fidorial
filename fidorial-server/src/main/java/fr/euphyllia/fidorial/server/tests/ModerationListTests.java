package fr.euphyllia.fidorial.server.tests;

import fr.euphyllia.fidorial.server.configuration.exception.InvalidConfigurationException;
import fr.euphyllia.fidorial.server.moderation.FidorialBanManager;
import fr.euphyllia.fidorial.server.moderation.FidorialWhitelist;
import fr.euphyllia.fidorial.server.permission.OperatorList;
import fr.fidorial.entity.player.profile.PlayerProfile;
import fr.fidorial.moderation.BanEntry;
import fr.fidorial.testing.ScenarioTestHelper;
import fr.fidorial.testing.annotation.ScenarioTest;

import java.io.IOException;
import java.net.InetAddress;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

/// The files of the whitelist, the operators and the bans.
@SuppressWarnings("unused")
public final class ModerationListTests {

    private ModerationListTests() {
    }

    /// A crash or a full disk may stop a save halfway: the previous list only survives it if the new one is
    /// written elsewhere, then takes its place.
    @ScenarioTest
    public static void aSaveLeavesThePreviousListAlone(final ScenarioTestHelper helper) throws IOException {
        final Path directory = Files.createTempDirectory("fidorial-moderation");
        final List<String> files = List.of("whitelist.json", "ops.json", "banned-players.json", "banned-ips.json");
        final FidorialWhitelist whitelist = new FidorialWhitelist(directory.resolve(files.get(0)));
        final OperatorList operators = new OperatorList(directory.resolve(files.get(1)));
        final FidorialBanManager bans = new FidorialBanManager(directory.resolve(files.get(2)), directory.resolve(files.get(3)));

        listPlayer(1, whitelist, operators, bans);
        for (final String file : files) {
            // a second name for the file as it is: it only changes if the file itself is written again
            Files.createLink(directory.resolve(file + ".previous"), directory.resolve(file));
        }
        listPlayer(2, whitelist, operators, bans);

        for (final String file : files) {
            final String previous = Files.readString(directory.resolve(file + ".previous"));
            final String saved = Files.readString(directory.resolve(file));
            helper.assertTrue(previous.contains("Player1") && !previous.contains("Player2"),
                    "Saving " + file + " should not write over the previous list, which now holds " + previous);
            helper.assertTrue(saved.contains("Player1") && saved.contains("Player2"),
                    file + " should hold both players, it holds " + saved);
        }
    }

    /// Several servers may share a list through links, which have to go on leading to it.
    @ScenarioTest
    public static void aListSharedThroughALinkStaysShared(final ScenarioTestHelper helper) throws IOException {
        final Path directory = Files.createTempDirectory("fidorial-moderation");
        final Path shared = Files.createDirectory(directory.resolve("shared")).resolve("whitelist.json");
        final Path link = directory.resolve("whitelist.json");
        try {
            Files.createSymbolicLink(link, shared);
        } catch (final IOException | UnsupportedOperationException noLinks) {
            return; // Windows only lets administrators create links
        }
        final FidorialWhitelist whitelist = new FidorialWhitelist(link);
        whitelist.add(player(1)); // creates the shared list
        whitelist.add(player(2)); // replaces it
        helper.assertTrue(Files.isSymbolicLink(link), "The link should not be replaced by a file of its own");
        final String saved = Files.readString(shared);
        helper.assertTrue(saved.contains("Player1") && saved.contains("Player2"),
                "The shared list should hold both players, it holds " + saved);
    }

    /// Starting without a list that cannot be read would let in the players it keeps out, and the next save
    /// would lose what it holds.
    @ScenarioTest
    public static void aListThatCannotBeReadIsRefused(final ScenarioTestHelper helper) throws IOException {
        final Path directory = Files.createTempDirectory("fidorial-moderation");
        final Path none = directory.resolve("none.json");
        final Path file = directory.resolve("list.json");
        final Runnable whitelist = () -> new FidorialWhitelist(file).load();
        final Runnable operators = () -> new OperatorList(file).load();
        final Runnable profileBans = () -> new FidorialBanManager(file, none).load();
        final Runnable addressBans = () -> new FidorialBanManager(none, file).load();

        // a comma is missing at the end of the third line, which Gson notices on the next one
        assertRefused(helper, file, whitelist, "{\"enabled\": true,\n\"entries\": [\n" + entry(1) + "\n" + entry(2) + "]}", "line 4");
        assertRefused(helper, file, operators, "[\n\n" + entry(1) + "\n" + entry(2) + "]", "line 4");
        assertRefused(helper, file, profileBans, "[\n\n" + entry(1) + "\n" + entry(2) + "]", "line 4");
        assertRefused(helper, file, addressBans, "[\n\n" + entry(1) + "\n" + entry(2) + "]", "line 4");

        assertRefused(helper, file, whitelist, "{\"entries\": [{\"name\": \"Player1\"}]}", "Player1 has no uuid");
        assertRefused(helper, file, operators, "[{\"name\": \"Player1\"}]", "Player1 has no uuid");
        // every ban to correct is told at once
        assertRefused(helper, file, addressBans, """
                [{"ip": "127.0.0.1", "created": "2026-12-22"}, {"ip": "127.0.0.2"}]""", "2026-12-22", "127.0.0.2 has no creation date");

        Files.write(file, "[{\"name\": \"é\"}]".getBytes(StandardCharsets.ISO_8859_1));
        helper.assertTrue(refusal(operators).contains("UTF-8"), "The encoding expected should be told, not " + refusal(operators));
    }

    @ScenarioTest
    public static void aWhitelistReloadedWithAMistakeStaysInForce(final ScenarioTestHelper helper) throws IOException {
        final Path file = Files.createTempDirectory("fidorial-moderation").resolve("whitelist.json");
        final FidorialWhitelist whitelist = new FidorialWhitelist(file);
        whitelist.add(player(1));
        whitelist.enabled(true);
        Files.writeString(file, "{\"entries\": [" + entry(2) + entry(3) + "]}");
        helper.assertFalse(refusal(whitelist::load).isEmpty(), "The list should be refused");
        helper.assertTrue(whitelist.enabled() && whitelist.totalEntries() == 1 && whitelist.contains(player(1).uuid()),
                "The whitelist should stay as it was, it holds " + whitelist.entries().toList());
    }

    /// Whoever adds a player by hand gives its uuid and its name, as in the file of any other server.
    @ScenarioTest
    public static void aPlayerIsListedByItsUuidAndItsNameAlone(final ScenarioTestHelper helper) throws IOException {
        final Path file = Files.createTempDirectory("fidorial-moderation").resolve("whitelist.json");
        Files.writeString(file, "{\"enabled\": true, \"entries\": [" + entry(1) + "]}");
        final FidorialWhitelist whitelist = new FidorialWhitelist(file);
        whitelist.load();
        helper.assertTrue(whitelist.enabled() && whitelist.entries().toList().equals(List.of(player(1))),
                "The player should be listed, the whitelist holds " + whitelist.entries().toList());
    }

    /// Checks that a list holding `content` is refused for a reason that tells each of `reasons`, and that its
    /// file is left to be corrected.
    private static void assertRefused(final ScenarioTestHelper helper, final Path file, final Runnable load, final String content,
                                      final String... reasons) throws IOException {
        Files.writeString(file, content);
        final String refusal = refusal(load);
        for (final String reason : reasons) {
            helper.assertTrue(refusal.contains(file.toString()) && refusal.contains(reason),
                    content + " should be refused with its file and \"" + reason + "\", not with \"" + refusal + "\"");
        }
        helper.assertTrue(Files.readString(file).equals(content), "A list that is refused should be left as it is");
    }

    /// {@return why a list is refused, nothing if it is not}
    private static String refusal(final Runnable load) {
        try {
            load.run();
            return "";
        } catch (final InvalidConfigurationException refused) {
            return refused.getMessage();
        }
    }

    private static String entry(final int number) {
        return "{\"uuid\": \"" + player(number).uuid() + "\", \"name\": \"" + player(number).name() + "\"}";
    }

    private static void listPlayer(final int number, final FidorialWhitelist whitelist, final OperatorList operators,
                                   final FidorialBanManager bans) throws IOException {
        final PlayerProfile player = player(number);
        whitelist.add(player);
        operators.setOp(player.uuid(), player.name(), true);
        bans.ban(new BanEntry.Profile(player.uuid(), player.name(), null, null, Instant.now(), null));
        bans.ban(new BanEntry.Address(InetAddress.getByAddress(new byte[]{127, 0, 0, (byte) number}), player.name(), null, null,
                Instant.now(), null));
    }

    private static PlayerProfile player(final int number) {
        return new PlayerProfile(new UUID(0L, number), "Player" + number);
    }
}
