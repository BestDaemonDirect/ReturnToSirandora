val gdxVersion = "1.13.5"

plugins {
    java
    application
}


repositories {
    mavenCentral()
}

sourceSets {
    create("server") {
        java.srcDir("server/src/main/java")
        resources.srcDir("server/src/main/resources")
    }

    create("tools") {
        java.srcDir("tools/src/main/java")
        resources.srcDir("tools/src/main/resources")
    }
}


dependencies {
    implementation("com.google.code.gson:gson:2.13.2")
    
    implementation("com.badlogicgames.gdx:gdx:$gdxVersion")
    implementation("com.badlogicgames.gdx:gdx-backend-lwjgl3:$gdxVersion")

    implementation("com.badlogicgames.gdx:gdx-freetype:$gdxVersion")
    implementation("com.badlogicgames.gdx:gdx-freetype-platform:$gdxVersion:natives-desktop")

    runtimeOnly("com.badlogicgames.gdx:gdx-platform:$gdxVersion:natives-desktop")

    add("toolsImplementation", "com.badlogicgames.gdx:gdx:$gdxVersion")
    add("toolsImplementation", "com.badlogicgames.gdx:gdx-tools:$gdxVersion")


}



application {
    mainClass.set("Main")
}

tasks.register<JavaExec>("pack") {
    group = "tools"
    description = "Pack game textures"

    dependsOn("toolsClasses")

    classpath = sourceSets["tools"].runtimeClasspath

    mainClass.set("Main")
}

tasks.register<JavaExec>("server") {
    group = "server"
    description = "Run game server"

    dependsOn("serverClasses")

    classpath = sourceSets["server"].runtimeClasspath

    mainClass.set("Main")
}