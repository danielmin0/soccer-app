plugins {
    kotlin("jvm") version "2.2.20"
    application
    jacoco
    id("org.jetbrains.dokka") version "1.9.10"
}

group = "ie.setu"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {

    testImplementation(kotlin("test"))
    testImplementation("org.junit.jupiter:junit-jupiter:5.10.0")

    implementation("com.thoughtworks.xstream:xstream:1.4.21")
        implementation("org.codehaus.jettison:jettison:1.5.4")
    }

kotlin {
    jvmToolchain(21)
}

application {
    mainClass.set("ie.setu.soccerapp.main.MainKt")
}

tasks.test {
    useJUnitPlatform()
    finalizedBy(tasks.jacocoTestReport)
}

tasks.jacocoTestReport {
    dependsOn(tasks.test)
}
