package fr.euphyllia.fidorial.server.tests;

import fr.euphyllia.fidorial.server.moderation.FidorialBanManager;
import fr.euphyllia.fidorial.server.moderation.FidorialWhitelist;
import fr.euphyllia.fidorial.server.permission.OperatorList;
import fr.fidorial.entity.player.profile.PlayerProfile;
import fr.fidorial.moderation.BanEntry;
import fr.fidorial.testing.ScenarioTestHelper;
import fr.fidorial.testing.annotation.ScenarioTest;

import java.io.IOException;
import java.net.InetAddress;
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
