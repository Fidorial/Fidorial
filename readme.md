<div align="center">
  <h1>Fidorial</h1>

  <p>
    <em>A Minecraft server written from scratch in Java — no Mojang code, no fork.</em><br/>
    <em>Fidorial is an independent project, not affiliated with, associated with, or endorsed by Mojang Studios or Microsoft. Minecraft is a trademark of Mojang Studios, owned by Microsoft.</em>
  </p>

[![Minecraft](https://img.shields.io/badge/Minecraft-26.4.1-blue.svg)](https://github.com/Euphillya/Fidorial)
[![Java](https://img.shields.io/badge/Java-25+-orange.svg)](https://www.oracle.com/java/)
[![Licence](https://img.shields.io/badge/license-MIT%20%2F%20GPLv3-blue)](LICENCE.md)
[![Servers](https://img.shields.io/endpoint?url=https%3A%2F%2Ffaststats.dev%2Fapi%2Fshields%2Ffidorial%3Fmetric%3Dservers&style=flat)](https://faststats.dev/project/fidorial)
[![Downloads](https://img.shields.io/endpoint?url=https%3A%2F%2Ffaststats.dev%2Fapi%2Fshields%2Ffidorial%3Fmetric%3Ddownloads&style=flat)](https://faststats.dev/project/fidorial)

[Documentation](https://www.fidorial.moe/) • [Discord](https://discord.gg/uUJQEB7XNN) • [Français](readme.fr.md)

[![Servers & Players](https://faststats.dev/embed/default:d01e30ea-8ddc-40f6-b773-24d369336950:servers-and-players.svg?w=960&h=340&theme=dark)](https://faststats.dev/project/fidorial/minecraft-plugin)

</div>

---

Fidorial is built on a regionized, multithreaded foundation designed from day one for people who want to
modify the game. There is no Forge, no Fabric, no Mixin: plugins observe **events** and replace **services**,
so a plugin can swap an entire subsystem without patching a single line of server code.

> ⚠️ **Early stage.** Gameplay coverage is still partial and everything can change, including the plugin API.

## Features

**Protocol & network**

- Hand-written implementation of Minecraft **26.4.1** (protocol **779**): handshake, status, login, configuration, play
- Mojang authentication, packet encryption and compression; offline mode for testing
- Velocity modern forwarding (`proxy-mode=VELOCITY`)
- PROXY protocol v1/v2 for HAProxy and the load balancers that speak it (`network.proxy-protocol`),
  with an optional list of trusted proxy addresses
- Connection events for bridges: the handshake (rewritten host name, real address, asynchronous checks) and the pre-login
- Netty with epoll, kqueue and optional io_uring transports

**World**

- Multiple worlds, Anvil persistence (region files, NBT), asynchronous chunk loading and streaming around players
- Noise-generated overworld: terrain modeled by density functions, multi-noise biomes, aquifers, surface rules,
  sculptors, ores, trees, plants, geodes, concretions, crevasses, and ice; plugins query it via the `NoiseTerrains`
  service or provide their own `WorldGenerator` (developed with Claude AI, the complete algorithm is derived from
  minecraft.wiki but is not the same as in vanilla). No structures will be added to Fidorial due to copyright reasons.
  If you wish to add any, you must create a datapack yourself.
- Block placement and breaking, block entities, containers, ender chests, chests (trapped and copper ones
  included) joining into large chests, and barrels of 1 to 6 rows set per world (choosing the rows is inspired by
  Purpur), with comparators and loot tables, explosions
- Water and lava simulation: sources, downward-first flow, per-fluid drop-off, obsidian and cobblestone interaction
- Block and sky light engine
- Redstone: dust, torches, repeaters, comparators, observers, levers, buttons, lamps, doors, pistons and sticky
  pistons (slime and honey blocks, quasi-connectivity, block dropping), dispensers and droppers (the behaviour of each
  item read from the `minecraft:dispense_behavior` registry: dropping, shooting arrows and ice balls, shearing,
  equipping, growing plants, filling the container they face) and more, in vanilla update order; [Alternate Current](https://github.com/SpaceWalkerRS/alternate-current) can drive the dust instead,
  per world (`redstone.dust-implementation` in the world configuration), and plugins observe or cancel what redstone
  does through events
- Day/night cycle and vanilla-style weather, both persisted in `level.dat`

**Entities & gameplay**

- ~90 entity types with their variants and metadata, spawnable with `/summon`
- Goal-based AI (stroll, panic, tempt, follow parent, melee attack, break door…) with A\* pathfinding on a dedicated
  worker pool
- Combat: damage, knockback, death, respawn, PvP switch
- Four game modes, creative inventory, per-player persistence of inventory, ender chest and player data
- Ender chests of 1 to 6 rows chosen by permission (`fidorial.enderchest.rows.<one…six>`, inspired by Purpur), the
  rows a player no longer sees cleared or kept as configured
- Chat, boss bars, sounds, and translations (`en_us`, `fr_fr`)

**Platform**

- Folia-inspired regionized scheduler: regions form around what is loaded, merging when they come close and
  splitting when they move apart, each ticking at 20 TPS on its own thread; they are made of sections (32×32 chunks
  by default, configurable with `threading.region-section-shift`)
- Brigadier commands, in game and in an interactive console with completion and highlighting: `/gamemode` (`/gm`),
  `/weather` (`/w`), `/time`, `/gamerule`, `/summon`, `/tps`, `/tpsbar`, `/op`, `/deop`, `/bossbar`, `/stop` (`/s`)
- Permission system with operator list and plugin-declared nodes
- Plugin API based on JPMS modules, with [Adventure](https://docs.advntr.dev/) for all text
- Scenario test harness running against a real server
- Pseudonymous metrics via [FastStats](https://faststats.dev/project/fidorial/minecraft-plugin)
- Update notices: the console and operators are told when a newer build for the same Minecraft version, or a
  build for a newer Minecraft version, is out on the [download page](https://www.fidorial.moe/download/); `/version`
  (`/ver`) checks on demand, and `update-checker` in `config/fidorial.yaml` turns it off

## Getting started

Requires **Java 25** or newer.

```bash
git clone https://github.com/Euphillya/Fidorial.git
cd Fidorial
./gradlew build
java -jar fidorial-server/build/libs/Fidorial-*.jar
```

## Writing a plugin

The API is published on [repo.euphyllia.moe](https://repo.euphyllia.moe) and provided by the server at runtime:

```kotlin
repositories {
  maven("https://repo.euphyllia.moe/repository/maven-public/")
}

dependencies {
  compileOnly("fr.fidorial:fidorial-api:26.4-rc-1-build.+")
}
```

## Project structure

| Module                        | Purpose                                                                                       |
|-------------------------------|-----------------------------------------------------------------------------------------------|
| `fidorial-api`                | Public API: events, services, plugins, commands, entities, scheduler, registries, world types |
| `fidorial-auth`               | Mojang session service and encryption utilities                                               |
| `fidorial-server`             | The server itself: network, protocol, world, entities, AI, commands                           |
| `fidorial-registry-generator` | Gradle plugin generating registries and packet catalogs from the vanilla data reports         |
| `fidorial-test-plugin`        | Reference plugin exercising the API (custom generator, commands, scenario tests)              |
| `build-logic`                 | Shared Gradle conventions (Spotless, toolchain)                                               |

Plugins should only import from `fidorial-api`. Needing something out of `fidorial-server` is a gap in the
API — please open an issue.

## Development

```bash
./gradlew :fidorial-server:run          # run a dev server (deploys the test plugin)
./gradlew :fidorial-server:testScenarios # scenario tests against a real server
./gradlew spotlessApply                  # format (Palantir Java Format)
./gradlew spotlessCheck                  # what CI enforces
```

CI builds on JDK 25, checks formatting, runs the tests and publishes the fat jar: a prerelease on every push
to `master`, a stable release on `v*` tags.

## Contributing

Contributions are open to everyone — code, testing, documentation or ideas. Pull requests and issues are
welcome on [GitHub](https://github.com/Euphillya/Fidorial), and discussion happens on
[Discord](https://discord.gg/uUJQEB7XNN).

## Thanks to PaperMC

Fidorial builds on several projects from the [PaperMC](https://papermc.io/) team and its developers:

- [Adventure](https://github.com/PaperMC/adventure): all text and NBT, in the server and in the plugin API
- [adventurex](https://github.com/PaperMC/adventurex) (`nbt-dfu`): reads and writes NBT through DataFixerUpper codecs
- [crumple](https://github.com/PaperMC/crumple): protocol compression (libdeflate) and encryption, native with Java
  fallbacks
- [LeafPile](https://github.com/Tuinity/LeafPile), by Spottedleaf: thread-safe collections and executors
  (`concurrentutil`), and the converter Fidorial's data fixers are built on (`converter`)
- [Pearl](https://github.com/PaperMC/pearl): the interactive console, with logs scrolling above the prompt

The regionized scheduler is also inspired by [Folia](https://github.com/PaperMC/Folia).

## License

MIT © 2026 Euphyllia Bierque, except `fidorial-server`, licensed under the GPLv3: see [LICENCE.md](LICENCE.md).
