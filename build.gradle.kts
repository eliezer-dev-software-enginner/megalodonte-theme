plugins {
    id("java-library")
    id("maven-publish")
}

val jitpackBuild = System.getenv("JITPACK") == "true"
group = if (jitpackBuild) System.getenv("GROUP") else "megalodonte"
version = if (jitpackBuild) System.getenv("VERSION") else "1.0.0-beta"

repositories {
    mavenCentral()
    mavenLocal()
    if (jitpackBuild) maven { url = uri("https://jitpack.io") }
}

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(25))
    }
}

dependencies {
    // Dependências de teste (mantidas)
    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")

    // Mockito
    testImplementation("org.mockito:mockito-core:5.10.0")
    testImplementation("org.mockito:mockito-junit-jupiter:5.10.0")

    api(if (jitpackBuild) "com.github.eliezer-dev-software-enginner:megalodonte-core:0.0.0"
        else "megalodonte:megalodonte-core:1.0.0-beta")
}

//tasks.test {
//    useJUnitPlatform()
//}

tasks.test {
    useJUnitPlatform()
}

tasks.withType<JavaCompile>().configureEach { options.release.set(17) }

tasks.jar {
    archiveBaseName.set("megalodonte-theme")

    manifest {
        attributes(
            "Implementation-Title" to "Megalodonte base theme",
            "Implementation-Version" to project.version
        )
    }
}

// Configuração de Publicação (mantida)
publishing {
    publications {
        create<MavenPublication>("mavenJava") {
            from(components["java"])
            artifactId = "megalodonte-theme"
        }
    }
}
