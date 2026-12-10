plugins {
    application
}

dependencies {
    implementation(project(":api"))
}

application {
    mainClass.set("com.arcane.server.ArcaneBootstrap")
}

tasks.jar {
    archiveBaseName.set("arcane-server")
    archiveClassifier.set("") // produces arcane-server-1.0.0-SNAPSHOT.jar

    manifest {
        attributes(
            "Main-Class" to "com.arcane.server.ArcaneBootstrap",
            "Implementation-Title" to "Arcane Server",
            "Implementation-Version" to project.version
        )
    }

    // Simple fat-ish jar (includes api classes)
    from(configurations.runtimeClasspath.get().map { if (it.isDirectory) it else zipTree(it) })

    duplicatesStrategy = DuplicatesStrategy.EXCLUDE
}

tasks.named<Jar>("jar") {
    // Ensure the jar is built when we run build
}
