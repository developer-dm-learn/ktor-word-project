plugins {
    alias(libs.plugins.kotlin.jvm)
    alias(libs.plugins.ktor)
}

group = "com.example"
version = "0.0.1"

application {
    mainClass = "io.ktor.server.netty.EngineMain"
}

val ktor_version = "3.4.2"

dependencies {
    implementation("io.ktor:ktor-server-core-jvm:${ktor_version}")
    implementation("io.ktor:ktor-server-netty-jvm:${ktor_version}")
// Для staticResources
    implementation("io.ktor:ktor-server-http-redirect-jvm:${ktor_version}")
// Для preCompressed / CompressedFileType
    implementation("io.ktor:ktor-server-compression-jvm:${ktor_version}")
// Для default (defaultResource)
    implementation("io.ktor:ktor-server-default-headers-jvm:${ktor_version}")
    implementation(libs.ktor.server.core)
    implementation(libs.ktor.server.netty)
    implementation(libs.logback.classic)
    implementation(libs.ktor.server.core)
    implementation(libs.ktor.server.config.yaml)
    testImplementation(libs.ktor.server.test.host)
    testImplementation(libs.kotlin.test.junit)
}
