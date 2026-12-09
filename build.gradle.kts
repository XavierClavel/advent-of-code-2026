plugins {
    kotlin("jvm") version "2.2.20"
}

group = "org.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(kotlin("test"))
}

tasks.test {
    useJUnitPlatform()
}
kotlin {
    jvmToolchain(17)
}

val gitCryptUnlocked = providers.exec {
    commandLine("git", "config", "--get", "filter.git-crypt.clean")
    isIgnoreExitValue = true
}.result.get().exitValue == 0

check(gitCryptUnlocked) {
    "git-crypt is not unlocked in this clone, so puzzle inputs would be committed unencrypted. " +
        "Run: git-crypt unlock /path/to/advent-of-code-2026.key"
}
