plugins {
    id("java")
}

group = "dev.zypec.jkit"
version = "1.0.0"

repositories {
    mavenCentral()
}

dependencies {
    // JUnit
    testImplementation(platform("org.junit:junit-bom:6.0.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")

    // Adventure
    implementation("net.kyori:adventure-api:5.2.0")
}

tasks.test {
    useJUnitPlatform()
}
