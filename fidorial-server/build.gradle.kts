import com.github.spotbugs.snom.Confidence
import com.github.spotbugs.snom.Effort
import com.github.spotbugs.snom.SpotBugsTask
import fr.euphyllia.fidorial.gradle.libraries.GenerateApiPackageIndexTask
import fr.euphyllia.fidorial.gradle.libraries.PrepareBootstrapPayloadTask
import fr.euphyllia.fidorial.gradle.libraries.VerifyBootstrapModuleTask
import fr.fidorial.registrygen.task.GenerateBlockEntityTypeBlocksTask
import fr.fidorial.registrygen.task.GenerateBlockStatesTask
import fr.fidorial.registrygen.task.GenerateItemPropertiesTask

plugins {
    idea
    alias(libs.plugins.blossom)
    id("fidorial-spotless")
    id("fidorial-build-conventions")
    id("fr.fidorial.dependency-patcher") version "1.3.1"
    id("fr.fidorial.registry-generator")
    id("com.github.spotbugs") version "6.5.13"
}

val apiSurface =
    configurations.dependencyScope("apiSurface") {
        description = "fidorial-api and everything it re-exports to plugins"
    }

val bootstrapLauncher =
    configurations.dependencyScope("bootstrapLauncher") {
        description = "The launcher classes that sit at the root of the release jar"
    }

configurations.implementation {
    extendsFrom(apiSurface, bootstrapLauncher)
}

repositories {
    maven("https://repo.faststats.dev/releases")
    maven("https://repo.lucko.me/")
    // This is temporary, just until Spark publishes to the main repository.
    maven("https://repo.euphyllia.moe/repository/maven-snapshots/") {
        name = "euphylliaSnapshots"
        mavenContent {
            snapshotsOnly()
            includeModule("me.lucko", "spark-common")
        }
    }
}

dependencies {
    apiSurface(projects.fidorialApi) {
        exclude(group = "net.kyori", module = "adventure-api")
        exclude(group = "com.mojang", module = "brigadier")
    }

    implementation(libs.faststats.config)
    implementation(libs.faststats.core)
    implementation(libs.jline.ffm)
    implementation(libs.jline.reader)
    implementation(libs.log4j.core)
    implementation(libs.pearl.console.log4j)
    runtimeOnly(libs.log4j.slf4j2.impl)
    implementation(libs.bundles.netty)
    implementation(libs.classgraph)
    implementation(projects.fidorialAuth)
    implementation(libs.dfu)
    implementation(libs.lz4.java)
    implementation(libs.zstd.jni)
    implementation(libs.crumple)
    implementation(libs.spark.common) {
        exclude(group = "net.kyori", module = "adventure-api")
        exclude(group = "net.kyori", module = "adventure-key")
        exclude(group = "net.kyori", module = "adventure-text-serializer-gson")
        exclude(group = "net.kyori", module = "adventure-text-serializer-legacy")
        exclude(group = "com.google.code.gson", module = "gson")
        exclude(group = "com.google.guava", module = "guava")
        exclude(group = "org.jspecify", module = "jspecify")
    }
    implementation(libs.spark.api)
    implementation(libs.bundles.leafpile)
    runtimeOnly(libs.jna) // of concurrentutil: a patched library comes without its dependencies

    compileOnly(libs.spotbugs.annotations)
    runtimeOnly(libs.jetbrains.annotations)

    for (platform in listOf("linux-x86_64", "linux-aarch_64")) {
        runtimeOnly(variantOf(libs.netty.epoll) { classifier(platform) })
        runtimeOnly(variantOf(libs.netty.iouring) { classifier(platform) })
    }
    for (platform in listOf("osx-x86_64", "osx-aarch_64")) {
        runtimeOnly(variantOf(libs.netty.kqueue) { classifier(platform) })
    }

    annotationProcessor(projects.fidorialAnnotationProcessor)

    bootstrapLauncher(projects.fidorialBootstrap)
}

fidorialBuild {
    readUnnamedModules = setOf("fr.fidorial", "fr.fidorial.server")
}

spotbugs {
    showProgress = true
    showStackTraces = true
    effort = Effort.MAX
    reportLevel = Confidence.HIGH
}

tasks.spotbugsMain {
    auxClassPaths.from(configurations.runtimeClasspath)
    reports.register("html") {
        required = true
        outputLocation = layout.buildDirectory.file("reports/spotbugs.html")
        setStylesheet("fancy-hist.xsl")
    }
}

tasks {
    compileJava {
        options.javaModuleMainClass = "fr.euphyllia.fidorial.server.Main"
    }
}

sourceSets.main {
    blossom.javaSources {
        property("minecraftVersionId", providers.gradleProperty("minecraftVersion"))
        property("minecraftVersionName", providers.gradleProperty("minecraftVersionName"))
        property(
            "isRelease",
            providers
                .gradleProperty("minecraftVersion")
                .map { it.matches(Regex("\\d+\\.\\d+(?:\\.\\d+)?")).toString() },
        ) // MAJOR.MINOR or MAJOR.MINOR.PATCH
        property("fidorialVersion", providers.gradleProperty("fidorialVersion"))
        property("protocolVersion", providers.gradleProperty("protocolVersion"))
        property("dataVersion", providers.gradleProperty("dataVersion"))
        property("serverVersion", project.version.toString())
        property(
            "buildNumber",
            providers
                .environmentVariable("BUILD_NUMBER")
                .map { it.trim() }
                .filter { it.toIntOrNull() != null }
                .orElse("-1"),
        )
    }
    blossom.resources {
        property("sparkVersion", libs.versions.spark.asProvider())
    }
}

val generatedSources = layout.projectDirectory.dir("src/generated/java")

java {
    sourceSets.main {
        java.srcDirs(generatedSources)
        resources.srcDirs(layout.projectDirectory.dir("src/generated/resources"))
    }
}

idea {
    module {
        generatedSourceDirs.add(generatedSources.asFile)
    }
}

val apiSurfaceResolvable =
    configurations.resolvable("apiSurfaceResolvable") {
        extendsFrom(apiSurface)
    }

val generateApiPackageIndex =
    tasks.register<GenerateApiPackageIndexTask>("generateApiPackageIndex") {
        group = "build"
        description = "Records which packages plugins must always load from the server."
        apiSurface.from(apiSurfaceResolvable)
        apiSurface.from(
            configurations.runtimeClasspath.map {
                // patched dependencies that are a part of the API
                it.filter { file -> file.name.startsWith("adventure-api-") || file.name.startsWith("brigadier-") }
            },
        )
        outputDirectory.set(layout.buildDirectory.dir("generated/fidorial-api-index"))
    }

sourceSets.main {
    resources.srcDir(generateApiPackageIndex)
}

val bootstrapPayload =
    tasks.register<PrepareBootstrapPayloadTask>("prepareBootstrapPayload") {
        group = "build"
        description = "Splits the runtime classpath into bundled jars and downloadable libraries."

        runtime.setFrom(configurations.runtimeClasspath.map { it.incoming.artifacts })

        extraBundled.from(tasks.jar)

        pinSnapshots.set(false)

        repositories.set(emptyList())

        outputDirectory.set(layout.buildDirectory.dir("bootstrap-payload"))
    }

val bootstrapLauncherResolvable =
    configurations.resolvable("bootstrapLauncherResolvable") {
        isTransitive = false
        extendsFrom(bootstrapLauncher)
    }

val bootstrapJar =
    tasks.register<Jar>("bootstrapJar") {
        group = "build"
        description = "The distributable server jar: launcher + Fidorial's own code, no third-party libraries."

        archiveBaseName.set("Fidorial")
        archiveClassifier.set("")

        from(zipTree(bootstrapLauncherResolvable.flatMap { it.elements.map { it.single().asFile } }))
        into("META-INF/fidorial") {
            from(bootstrapPayload)
        }

        manifest {
            attributes(
                "Main-Class" to "fr.euphyllia.fidorial.bootstrap.Main",
                "Enable-Native-Access" to "ALL-UNNAMED",
                "Implementation-Title" to "Fidorial",
                "Implementation-Version" to project.version,
            )
        }
    }

tasks.assemble {
    dependsOn(bootstrapJar)
}

tasks.register<JavaExec>("run") {
    description = "Spin up a test server without assembling a jar"
    standardInput = System.`in`
    classpath(tasks.jar, configurations.runtimeClasspath)
    mainModule.set("fr.fidorial.server")
    workingDir = project.file("run")
    jvmArgs(
        "--add-modules",
        "ALL-MODULE-PATH",
        "--illegal-native-access=allow", // not relevant for dev and the launcher auto-allows native access for loaded modules
        "-DFidorial.logLevel=TRACE",
        "-XX:+UnlockDiagnosticVMOptions",
        "-XX:+DebugNonSafepoints",
    )
    dependsOn(":fidorial-test-plugin:deployToRun")
    doFirst {
        workingDir.mkdirs()
    }
}

val runLauncher =
    tasks.register<JavaExec>("runLauncher") {
        description = "Launches a test server using the bootstrap jar, like in production"
        standardInput = System.`in`
        classpath(bootstrapJar)
        mainModule.set("fr.fidorial.bootstrap")
        workingDir = project.file("run")
        jvmArgs(
            "--enable-native-access=fr.fidorial.bootstrap,ALL-UNNAMED",
            "-DFidorial.logLevel=TRACE",
            "-XX:+UnlockDiagnosticVMOptions",
            "-XX:+DebugNonSafepoints",
        )
        dependsOn(":fidorial-test-plugin:deployToRun")
        doFirst {
            workingDir.mkdirs()
        }
    }

val testScenarios =
    tasks.register<JavaExec>("testScenarios") {
        description = "Run scenario tests against a real server"
        group = "verification"

        val pluginsDir = layout.projectDirectory.dir("run/plugins").asFile

        standardInput = System.`in`
        classpath(sourceSets.main.map { it.runtimeClasspath })
        workingDir = layout.projectDirectory.file("build/tmp/scenario-tests").asFile
        jvmArgs =
            listOfNotNull(
                "--enable-native-access=ALL-UNNAMED",
                "-DFidorial.logLevel=DEBUG",
                // -PregionSectionShift=0: sections of a single chunk, so that every chunk border is a section border
                providers.gradleProperty("regionSectionShift").orNull?.let { "-DFidorial.regionSectionShift=$it" },
            )
        mainClass = "fr.euphyllia.fidorial.server.testing.ScenarioTestMain"
        args = listOf("fr.euphyllia.fidorial.server.tests", "fr.euphyllia.fidorial.testplugin.tests")
        dependsOn(":fidorial-test-plugin:deployToRun")
        doFirst {
            workingDir.deleteRecursively()
            workingDir.mkdirs()
            pluginsDir.resolve("TestPlugin.jar").copyTo(workingDir.resolve("plugins/TestPlugin.jar"))
        }
    }

tasks.test {
    dependsOn(testScenarios)
}

val verifyRegistryDataset =
    tasks.register("verifyRegistryDataset") {
        group = "verification"
        description = "Fails if the generated registry dataset is missing from the packaged resources."

        dependsOn(tasks.processResources)

        val datasetDirectory =
            sourceSets.main
                .get()
                .output.resourcesDir!!
                .resolve("fidorial-data")
        val expected = listOf("registries_dynamic.json")

        doLast {
            val missing = expected.filter { datasetDirectory.resolve(it).length() <= 2 }
            if (missing.isNotEmpty()) {
                throw GradleException(
                    "Registry dataset missing or empty: ${missing.joinToString()}. " +
                        "Run ':fidorial-api:generateRegistries'.",
                )
            }
        }
    }

val verifyBootstrapModule =
    tasks.register<VerifyBootstrapModuleTask>("verifyBootstrapModule") {
        group = "verification"
        description = "Verifies that the bootstrap contains the required JDK modules for the server to boot."
        layer.from(tasks.jar, configurations.runtimeClasspath)
        bootstrap.from(bootstrapLauncherResolvable)
    }

tasks.check {
    dependsOn(verifyRegistryDataset, verifyBootstrapModule)
}

tasks.withType<GenerateBlockStatesTask>().configureEach {
    blockPackage.set("fr.fidorial.world.block")
    blockTypeKeysPackage.set("fr.fidorial.registry.keys")
}

tasks.withType<GenerateItemPropertiesTask>().configureEach {
    itemKeysPackage.set("fr.fidorial.registry.keys")
}

tasks.withType<GenerateBlockEntityTypeBlocksTask>().configureEach {
    blockTypeKeysPackage.set("fr.fidorial.registry.keys")
    blockEntityTypeKeysPackage.set("fr.fidorial.registry.keys")
}

fidorialRegistryGenerator {
    minecraftVersion.set(providers.gradleProperty("minecraftVersion"))
    prismarineMinecraftData.set("26.4.1")
    prismarineDataRepository.set("Fidorial/minecraft-data") // PrismarineJS/minecraft-data
    prismarineDataRef.set("ver/26.4.1") // master

    generatedPackage.set(
        "fr.euphyllia.fidorial.server",
    )

    registryDataPackage.set(
        "fr.euphyllia.fidorial.server.registry.data",
    )

    registryKeysPackage.set(
        "fr.euphyllia.fidorial.server.registry.keys",
    )

    generatedSourcesDirectory.set(
        layout.projectDirectory.dir(
            "src/generated/java",
        ),
    )

    dataGeneratorArguments.set(
        listOf("--reports", "--server"),
    )

    recipesDataset.set(
        layout.projectDirectory.file("src/generated/resources/fidorial-data/recipes.json"),
    )

    lootTablesDataset.set(
        layout.projectDirectory.file("src/generated/resources/fidorial-data/loot_tables.json"),
    )

    blockMiningDataset.set(
        layout.projectDirectory.file("src/generated/resources/fidorial-data/block_mining.json"),
    )

    itemCombatDataset.set(
        layout.projectDirectory.file("src/generated/resources/fidorial-data/item_combat.json"),
    )

    itemDispenseDataset.set(
        layout.projectDirectory.file("src/generated/resources/fidorial-data/item_dispense.json"),
    )

    blockSupportDataset.set(
        layout.projectDirectory.file("src/generated/resources/fidorial-data/block_support.json"),
    )

    blockCollisionDataset.set(
        layout.projectDirectory.file("src/generated/resources/fidorial-data/block_collision.json"),
    )

    blockLightDataset.set(
        layout.projectDirectory.file("src/generated/resources/fidorial-data/block_light.json"),
    )

    blockItemsDataset.set(
        layout.projectDirectory.file("src/generated/resources/fidorial-data/block_items.json"),
    )

    worldgenDataset.set(
        layout.projectDirectory.file("src/generated/resources/fidorial-data/worldgen.json"),
    )

    registries.set(
        mapOf(
            "minecraft:command_argument_type" to "ArgumentType",
            "minecraft:command_suggestion_type" to "SuggestionType",
            "minecraft:entity_type" to "EntityType",
        ),
    )

    protocolIdRegistries.set(
        listOf(
            "minecraft:command_argument_type",
            "minecraft:command_suggestion_type",
            "minecraft:entity_type",
        ),
    )

    registryValuesPackage.set("fr.euphyllia.fidorial.server.registry.data")

    registryKeyClass.set("fr.euphyllia.fidorial.server.registry.ServerRegistryKey")
    serverOnlyRegistries = true
    generateRegistryKey = true
    generatePacketCatalogs = true
    generateBlockStates = true
}

dependencyPatcher {
    patchSet("brigadier") {
        library.set(libs.brigadier)
        autoRebuild = true
        dependencies {
            compileOnly(libs.adventure.api)
            compileOnly(libs.adventure.text.serializer.plain)
        }
    }

    patchSet("configurate-extra-dfu") {
        library.set(libs.configurate.extra.dfu)
        autoRebuild = true
        dependencies {
            compileOnly(libs.dfu)
            compileOnly(libs.configurate.yaml)
            compileOnly(libs.slf4j.api)
        }
    }

    patchSet("concurrentutil") {
        library.set(libs.leafpile.concurrentutil)
        autoRebuild = true
        dependencies {
            compileOnly(libs.leafpile.common)
            compileOnly(libs.fastutil)
            compileOnly(libs.jna)
            compileOnly(libs.slf4j.api)
        }
    }

    patchSet("adventure-api") {
        library.set(libs.adventure.api)
        module = "net.kyori.adventure.api"
        autoRebuild = true
        dependencies {
            compileOnly(libs.adventure.key)
            compileOnly(libs.jspecify)
            compileOnly(libs.jetbrains.annotations)
        }
    }

    patchSet("adventure-nbt-dfu") {
        library.set(libs.adventure.nbt.dfu)
        autoRebuild = true
        dependencies {
            compileOnly(libs.dfu)
            compileOnly(libs.adventure.nbt.asProvider())
        }
    }
}

// dependency patcher creates additional source sets
tasks.withType<JavaCompile>().configureEach {
    if (name.contains("Workspace") || name.contains("Patch")) {
        options.isWarnings = false
    }
}

tasks.withType<SpotBugsTask>().configureEach {
    if (name.contains("Workspace") || name.contains("Patch")) {
        enabled = false
    }
}
