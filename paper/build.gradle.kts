plugins {
    java
}

group = "com.zhanganzhi.mcdrcommandbridge"
version = "1.0.0" // x-release-please-version

repositories {
    mavenCentral()
    maven("https://repo.papermc.io/repository/maven-public/")
}

dependencies {
    compileOnly("io.papermc.paper:paper-api:26.4.1.build.93-beta")
}

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(25)
    }
}

tasks.withType<JavaCompile>().configureEach {
    options.encoding = "UTF-8"
    options.release = 25
}

tasks.processResources {
    filesMatching("plugin.yml") {
        expand("version" to project.version)
    }
}

val mcTarget = providers.gradleProperty("mcTarget").orElse("26.4.1")

tasks.jar {
    archiveFileName.set("MCDRCommandBridge-Paper-${project.version}+${mcTarget.get()}.jar")
}
