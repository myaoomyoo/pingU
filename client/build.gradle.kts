plugins {
    kotlin("jvm")
    application
}

application {
    mainClass.set("com.pingu.client.ClientKt")
}

dependencies {
    implementation(project(":common"))
    implementation("io.ktor:ktor-client-core:2.3.6")
    implementation("io.ktor:ktor-client-cio:2.3.6")
    implementation("io.ktor:ktor-client-websockets:2.3.6")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.7.3")
    implementation("com.googlecode.lanterna:lanterna:3.1.2")
    implementation("org.jetbrains.kotlinx:kotlinx-serialization-json:1.6.0")
}
