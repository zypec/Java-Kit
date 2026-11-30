plugins {
    id("java")
}

group = "dev.zypec.jkit"
version = "1.0.0"

subprojects {
    apply { plugin("java") }

    repositories {
        mavenCentral()
    }

    dependencies {
        // JUnit
        testImplementation(platform("org.junit:junit-bom:6.0.0"))
        testImplementation("org.junit.jupiter:junit-jupiter")
        testRuntimeOnly("org.junit.platform:junit-platform-launcher")

        // Lombok
        compileOnly("org.projectlombok:lombok:1.18.48")
        annotationProcessor("org.projectlombok:lombok:1.18.48")

        testCompileOnly("org.projectlombok:lombok:1.18.48")
        testAnnotationProcessor("org.projectlombok:lombok:1.18.48")

        // Gson
        compileOnly("com.google.code.gson:gson:2.15.0")
        testImplementation("com.google.code.gson:gson:2.15.0")

        // Adventure
        implementation("net.kyori:adventure-api:5.2.0")
        testImplementation("net.kyori:adventure-api:5.2.0")
        implementation("net.kyori:adventure-text-minimessage:5.2.0")
        testImplementation("net.kyori:adventure-text-minimessage:5.2.0")
        testImplementation("net.kyori:adventure-text-serializer-plain:5.2.0")
    }
}

tasks.test {
    useJUnitPlatform()
}
