plugins {
    id("fidorial-spotless")
    id("fidorial-build-conventions")
}

description = "Zero-dependency launcher: resolves Fidorial's runtime libraries, then hands over to the server."

tasks.compileJava {
    options.javaModuleMainClass = "fr.euphyllia.fidorial.bootstrap.Main"
}

dependencies {
    compileOnly(libs.jspecify)
}
