plugins {
    idea
    `maven-publish`
    id("fidorial-spotless")
    id("fidorial-build-conventions")
    id("fr.fidorial.registry-generator")
}

dependencies {
    api(libs.adventure.text.serializer.ansi)
    api(libs.adventure.text.serializer.plain)
    api(libs.brigadier)
    api(libs.bundles.adventure)
    api(libs.gson)
    api(libs.guava)
    api(libs.jspecify)
    api(libs.slf4j.api)
    api(libs.fastutil)
    api(libs.configurate.yaml)
    compileOnly(libs.jetbrains.annotations)

    annotationProcessor(projects.fidorialAnnotationProcessor)
}

fidorialBuild {
    readUnnamedModules = setOf("fr.fidorial")
}

val generatedSources = layout.projectDirectory.dir("src/generated/java")

java {
    withJavadocJar()
    withSourcesJar()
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

val javadocStylesheet = layout.projectDirectory.file("src/main/javadoc/fidorial.css")
val javadocBrand =
    "<a class=\"fido-brand\" href=\"/\"><svg viewBox=\"0 0 32 32\" aria-hidden=\"true\">" +
        "<defs><linearGradient id=\"fido-g\" x1=\"0\" y1=\"0\" x2=\"1\" y2=\"1\">" +
        "<stop offset=\"0\" stop-color=\"#ff6fb5\"/><stop offset=\"1\" stop-color=\"#7a3cf0\"/>" +
        "</linearGradient></defs><rect width=\"32\" height=\"32\" rx=\"8\" fill=\"url(#fido-g)\"/>" +
        "<path d=\"M11 8h11v3.4h-7.2v3.4H21v3.3h-6.2V24H11z\" fill=\"#fff\"/></svg>" +
        "Fidorial <span>API</span></a>"

tasks.javadoc {
    val adventureVersion =
        libs.versions.adventure
            .asProvider()
            .get()
    val slf4jVersion = libs.versions.slf4j.get()
    val guavaVersion = libs.versions.guava.get()
    val gsonVersion = libs.versions.gson.get()
    val jetbrainsAnnotationsVersion =
        libs.versions.jetbrains.annotations
            .get()

    val opt = options as StandardJavadocDocletOptions

    opt.encoding = "UTF-8"
    opt.docEncoding = "UTF-8"
    opt.charSet = "UTF-8"
    opt.docTitle = "Fidorial API ${project.version}"
    opt.windowTitle = "fidorial-api ${project.version}"
    opt.addBooleanOption("html5", true)
    opt.noTimestamp(true)
    opt.addStringOption("Xdoclint:all,-missing", "-quiet")
    opt.tags("apiNote:a:API Note:")

    opt.links(
        "https://docs.oracle.com/en/java/javase/25/docs/api/",
        "https://jd.papermc.io/adventure/$adventureVersion/",
        "https://www.javadocs.dev/org.slf4j/slf4j-api/$slf4jVersion",
        "https://guava.dev/releases/$guavaVersion/api/docs/",
        "https://www.javadocs.dev/com.google.code.gson/gson/$gsonVersion",
        "https://www.javadocs.dev/org.jetbrains/annotations/$jetbrainsAnnotationsVersion/",
        "https://jspecify.dev/docs/api/",
    )

    opt.bottom(
        "MIT © 2026 Euphyllia Bierque — " +
            "<a href=\"https://www.fidorial.moe\">Documentation</a> · " +
            "<a href=\"https://github.com/Euphillya/Fidorial\">GitHub</a>",
    )

    inputs.file(javadocStylesheet)
    opt.addStringOption("-add-stylesheet", javadocStylesheet.asFile.absolutePath)
    opt.header(javadocBrand)
    opt.addBooleanOption("-syntax-highlight", true)
}

publishing {
    publications {
        register<MavenPublication>("maven") {
            from(components["java"])
            pom {
                name = "fidorial-api"
                description = "Plugin API for the Fidorial Minecraft server"
                url = "https://repo.euphyllia.moe"
            }
        }
    }
    repositories {
        maven {
            name = "Euphyllia"
            val releases = uri("https://repo.euphyllia.moe/repository/maven-releases/")
            val snapshots = uri("https://repo.euphyllia.moe/repository/maven-snapshots/")
            url = if (version.toString().endsWith("SNAPSHOT")) snapshots else releases
            credentials {
                username = providers.environmentVariable("NEXUS_USERNAME").orNull ?: ""
                password = providers.environmentVariable("NEXUS_PASSWORD").orNull ?: ""
            }
        }
    }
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

tasks.named("check") { dependsOn(verifyRegistryDataset) }

fidorialRegistryGenerator {
    minecraftVersion.set(providers.gradleProperty("minecraftVersion"))

    generatedSourcesDirectory.set(
        layout.projectDirectory.dir(
            "src/generated/java",
        ),
    )

    // "--server" additionally dumps the vanilla tag files the dataset is built from.
    dataGeneratorArguments.set(
        listOf("--reports", "--server"),
    )

    registriesDatasetDirectory.set(
        layout.projectDirectory.dir(
            "src/generated/resources/fidorial-data",
        ),
    )

    // FrozenRegistries is generated once, in fidorial-server, where the runtime reads it.
    frozenRegistries.set(emptyList())

    generateBlockProperties = true
}
