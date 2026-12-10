# Fidorial

A Minecraft Java server written from scratch in Java 25: no Mojang code, no fork. Targets Minecraft **26.4**
(protocol 778, data version 5136, see `gradle.properties`). Regionised multithreading inspired by Folia. Plugins
subscribe to **events** and replace **services**; there is no Mixin/Forge/Fabric layer.

## Modules

| Module | What it is |
|---|---|
| `fidorial-api` | Public plugin API (`module fr.fidorial`, packages `fr.fidorial.*`). MIT. |
| `fidorial-server` | The server (`module fr.fidorial.server`, packages `fr.euphyllia.fidorial.server.*`). GPLv3. Also holds `alternate/current/wire` (port of Alternate Current). |
| `fidorial-bootstrap` | Zero-dependency launcher. The release jar holds only Fidorial's code plus `META-INF/fidorial/{bundled,libraries}.list`; libraries are downloaded and SHA-256 checked into `./libraries` at first boot, then a JPMS layer is built. |
| `fidorial-auth` | Mojang session/profile calls and the X25519 + HKDF login key exchange (since 26.4-snapshot-9), AES/CFB8 per direction. |
| `fidorial-registry-generator` | Included Gradle build. Downloads the vanilla server jar, runs its data generator, merges the `Fidorial/minecraft-data` fork (`ver/26.4`), writes Java (JavaPoet) and JSON datasets. |
| `fidorial-annotation-processor` | Generates `BlockTraitIndex` from `@BlockTrait`; warns on `@NeedsToBeRevisited`. |
| `fidorial-test-plugin` | Reference plugin exercising the API, plus plugin-side scenario tests. |
| `build-logic` | Convention plugins (Java 25 toolchain, Spotless, plugin library lock, API package index, bootstrap payload). |

`fidorial-server/patches/` patches Brigadier (Adventure interop, `removeChild`), adventure-api (one export) and
configurate-extra-dfu (error messages, DFU 10) through the `fr.fidorial.dependency-patcher` Gradle plugin.

## Generated code: do not edit

- `*/src/generated/**` (~98k lines of Java + JSON datasets in `fidorial-server/src/generated/resources/fidorial-data/`)
  is produced by the registry generator and committed. Regenerate with `generateAll` on `:fidorial-api` /
  `:fidorial-server` (needs network: Mojang manifest + GitHub).
- Spotless skips `src/generated/**`.

## Commands (Windows: use `.\gradlew.bat`)

```
./gradlew :fidorial-server:run              # dev server in fidorial-server/run, deploys the test plugin
./gradlew :fidorial-server:runLauncher      # same, through the bootstrap jar like production
./gradlew :fidorial-server:bootstrapJar     # distributable jar -> fidorial-server/build/libs/Fidorial-<version>.jar
./gradlew :fidorial-server:testScenarios    # scenario tests against a real headless server
./gradlew :fidorial-server:testScenarios -PregionSectionShift=0   # every chunk border is a section border
./gradlew spotlessApply                     # format before committing; CI runs spotlessCheck via `build`
./gradlew build                             # compile + spotless + SpotBugs + scenario tests + verifications
```

There is no `shadowJar` on the server (the README is outdated there). Version strings come from
`settings.gradle.kts`: `<mc>-local+<fidorial>` locally, `<mc>-build.<BUILD_NUMBER>+<fidorial>` in CI.

## Code conventions

- Spotless rewrites code: it adds `final` to every parameter and local that is never reassigned (custom
  `FinalizeVariables` step), removes unused imports, forbids wildcard imports, orders imports (others, then
  `javax|java`, then static). Palantir formatting is disabled. Write code that already looks like this.
- Every module is `@NullMarked` (JSpecify): non-null by default, mark `@Nullable` explicitly.
- All text is Adventure `Component`; translations live in `en_us` / `fr_fr`. Logs are in English.
- Javadoc on API types and methods, with `@since`. API types must not leak server classes.
- Changes inside patched dependencies are wrapped in `// Fidorial start - <why>` / `// Fidorial end - <why>`.
- A plugin should only need `fidorial-api`; needing a server class means the API has a gap.

## Architecture you need before touching anything

### Lifecycle
`FidorialServer` builds modules in a fixed order: Telemetry, Registry, Worker, Moderation, Player, Entity, Debug,
World, Map, Command, Network, Plugin, UpdateChecker. `ModuleManager` runs `registerServices` then `load` on all,
then `start` on all, posts `ServerStartedEvent`, calls `onStarted`; shutdown runs `stop` then `close` in reverse.
Consequence: a plugin's `onLoad` runs with the overworld already open but before the Nether/End and the tick
handlers exist; `onEnable` runs once everything is started. `GameBootstrap` fills static block/item tables once
per JVM.

### Threading (the core of the project)
- `schedulers/ThreadedRegionRegionizer` (built on SpottedLeaf's concurrentutil): a world is cut into **sections**
  of `2^shift` chunks (default 32x32, `threading.region-section-shift`). A section is occupied while it has a loaded
  chunk, a ticket or work; it keeps a margin of >= 8 chunks. Neighbouring sections form a **region** ticked by one
  thread at 20 TPS. Regions merge when neither runs (else `TRANSIENT` + merge at end of tick) and split at end of
  tick when >= 1/6 of their sections are dead.
- Per tick: immediate tasks (max 4096), delayed tasks, then tick handlers phase by phase over all active sections:
  entities -> scheduled ticks (blocks then fluids) -> redstone block events -> moving pistons -> ticking block
  entities (hoppers) -> farming. Keep that order when adding a handler (`registerTickHandler`).
- Other pools: chunk workers (load/generate a whole chunk), light workers, AI workers (A* pathfinding), the
  day/night thread, the auto-save thread (every `auto-save-seconds`, default 5).
- **Ownership is enforced**: `ThreadContexts.checkOwnedByCurrentThread(...)` throws `ThreadViolationException`.
  Mutate a block/entity only on the thread owning its chunk. To get there use `entity.execute(...)`,
  `chunk.execute(...)` (both `SchedulerSource`) or `regionizer.execute/runOrExecute(world, chunkPos, task)`.
  `EntityTaskQueue` follows an entity across regions.
- Network: Netty decodes packets on its event loop; play handlers hop to the player's region with
  `player.execute(...)`. Never block a region thread or a Netty thread (Mojang auth runs on a virtual thread).
- Reads (block state, signals) are allowed from any thread; chunk data uses `StampedLock`-guarded containers.

### Services and events
- `SimpleServiceRegistry`: highest priority wins; server defaults are registered at `LOWEST`. The server looks up
  `services.find(X).orElse(builtin)` at each use for `WorldGenerator`, `RedstoneEngine`, `FarmingEngine`,
  `PortalEngine`, `CombatService`, `BossBarRegistry`, `PlayerInventoryStorage`, `PlayerDataStorage`,
  `PlayerEnderChestStorage`. Also provided: `NoiseTerrains`, `FluidManager`, `WeatherManager`, `GameRules`,
  `StructureManager`, `MobRegistry`, spark.
- `SimpleEventBus`: listeners resolved by event type hierarchy, cached, sorted `LOWEST..MONITOR`, every listener
  sees cancelled events. The owner of a subscription is captured from a ThreadLocal set only during a plugin's
  `onLoad`/`onEnable`.

### Plugins
Jar with `fidorial.json` at the root (Gson -> `PluginMeta`: id, name, version, main, authors, depends, permissions,
repositories). Libraries declared through the `fidorialLibrary` configuration are locked at build time into
`META-INF/fidorial/libraries.list` and downloaded by the server. `PluginClassLoader` is child-first except for the
API packages (`META-INF/fidorial/api-packages.list`), which always come from the server. Plugins run in the unnamed
module: their `module-info` only matters at compile time. Load order is a topological sort on `depends`.

### World
Anvil storage (vanilla compressions + lz4/zstd), datafixers for 1.21.11 -> 26.3 -> 26.4. Noise generation is
order-dependent: a feature crossing into an already generated neighbour sees what is there. Structure algorithms
(jigsaw, mansion, mineshaft...) are in code; their templates must come from data packs in `world/datapacks`.
Config: `config/fidorial.yaml` + `config/worlds/` (DFU codecs over Configurate, see `codecs/uniform`).

## Tests
- Scenario tests are methods annotated `@ScenarioTest`, run by `ScenarioTestMain` on a headless server: server-side
  in `fidorial-server/src/main/java/fr/euphyllia/fidorial/server/tests`, plugin-side in
  `fidorial-test-plugin/.../testplugin/tests`. They live in `src/main`, so they ship in the jar. There are no JUnit
  tests.
- Add a scenario test for any gameplay or threading change; use `ScenarioTestHelper` assertions and sequences.

## Navigating the code with Graphify
A code graph is built in `graphify-out/` (git-ignored; generated code excluded by `.graphifyignore`). Prefer it to
broad greps:
```
py -m graphify def NAME                 # where NAME is defined
py -m graphify outline path/to/File.java
py -m graphify callers Class.method     # callers, with an rg cross-check
py -m graphify chain From.method To.method
py -m graphify query "question" --seed ClassName --budget 1500
py -m graphify update .                 # refresh after edits (no LLM, a few seconds)
```
The graph misses calls made through a variable (`w.saveDirty()`) and does not tell overloads apart: when it
reports "graph-miss" or "ambiguous", confirm with a search. Free-text queries without `--seed` are keyword-based
and unreliable.

## Known issues (Dec 2026, verify before relying on them)
- `ServerWorld.saveDirty()` saves a chunk *then* clears its dirty mark, so an edit in between can be lost;
  `unloadUnusedChunks()` does not re-check `dirty` after the async light flush.
- No keep-alive timeout and no read timeout in `ClientConnection`: a silent client is never disconnected.
- `SimpleEventBus`: subscriptions made outside `onLoad`/`onEnable` have no owner and survive a plugin's disable.
- On plugin disable, `RegistryModule.unregisterAll` does not remove mobs, effects or commands.
- Player movement is not validated server-side (`PlayPacketHandler.onMoved`).
- Cross-region races already flagged: `CombatEngine` FIXMEs, `ServerWorldManager.unloadWorld`;
  `teleportWithinWorld` keeps touching the player after moving it into a section another region may own.
- `ScenarioTestMain` exits with the failure count, so 256 failures exit 0.
- README is outdated on `shadowJar`, on `proxy-mode=VELOCITY` (now `network.proxy.mode: velocity` + `secret` in
  `config/fidorial.yaml`), on Palantir formatting and on the command list.
