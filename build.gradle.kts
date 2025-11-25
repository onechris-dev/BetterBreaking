plugins {
    id("java")
}

group = "dev.onechris.extension.betterbreaking"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()

    maven("https://repo.opencollab.dev/main/")
}

dependencies {
    compileOnly("org.geysermc.geyser:api:2.9.1-SNAPSHOT")
}