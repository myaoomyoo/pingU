plugins {
    kotlin("jvm")
    application
}

application {
    mainClass.set("com.pingu.server.ServerKt")
}

dependencies {
    implementation(project(":common"))
    implementation("io.ktor:ktor-server-core:2.3.6")
    implementation("io.ktor:ktor-server-cio:2.3.6")
    implementation("io.ktor:ktor-server-websockets:2.3.6")
    implementation("ch.qos.logback:logback-classic:1.4.11")
    implementation("org.jetbrains.kotlinx:kotlinx-serialization-json:1.6.0")
}
