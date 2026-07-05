plugins {
    id("java-library")
    id("maven-publish")
    id("com.github.davidmc24.gradle.plugin.avro") version "1.9.1"
}

group = "com.nitin.kafka"
version = "1.0.0"

repositories {
    mavenCentral()
}

dependencies {
    implementation("org.apache.avro:avro:1.12.1")
    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

tasks.test {
    useJUnitPlatform()
}

publishing {
    publications {
        create<MavenPublication>("mavenJava") {
            from(components["java"])
        }
    }
}