plugins {
    java
}

allprojects {
    group = "com.arcane"
    version = "1.0.0-SNAPSHOT"

    repositories {
        mavenCentral()
    }
}

subprojects {
    apply(plugin = "java")

    java {
        // Use toolchain so it works cleanly with Java 17–25+
        toolchain {
            languageVersion.set(JavaLanguageVersion.of(17))
        }
    }

    tasks.withType<JavaCompile> {
        options.encoding = "UTF-8"
        options.release.set(17) // Still produce Java 17 bytecode for maximum compatibility
    }
}
