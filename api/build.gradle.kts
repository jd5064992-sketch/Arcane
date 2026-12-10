plugins {
    `java-library`
}

dependencies {
    // API module has no external dependencies for now
}

tasks.jar {
    archiveBaseName.set("arcane-api")
}
