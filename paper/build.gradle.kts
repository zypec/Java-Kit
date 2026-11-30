plugins {
    id("java")
    id("io.papermc.paperweight.userdev") version "2.0.0-beta.24"
}

description = "JKit Paper Module"

dependencies {
    implementation(project(":common"))

    paperweight.paperDevBundle("26.3.build.+")
}
