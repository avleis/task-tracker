import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    kotlin("jvm") version "2.4.21"
    application
}

group = "org.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(kotlin("test"))
    implementation(kotlin("reflect"))
}

application {
    mainClass = "org.example.MainKt"
}

java {
    targetCompatibility = JavaVersion.VERSION_25
}

kotlin {
    compilerOptions {
        jvmTarget.set(JvmTarget.JVM_25)
    }
}

tasks.test {
    useJUnitPlatform()
    // FileTaskRepository writes Tasks.txt to the working directory: keep tests away from the real one
    workingDir = temporaryDir
}

tasks.named<JavaExec>("run") {
    standardInput = System.`in`
}
