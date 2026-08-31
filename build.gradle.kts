val gdxVersion = "1.13.5"

plugins {
    java
    application
    id("com.gradleup.shadow") version "9.1.0"
}


repositories {
    mavenCentral()
}

tasks.jar {
    manifest {
        attributes["Main-Class"] = "Main"
    }
}

sourceSets {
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


tasks.shadowJar {
    archiveBaseName.set("JavaLove")
    archiveClassifier.set("")
    
    manifest {
        attributes["Main-Class"] = "Main"
    }
}

tasks.register<JavaExec>("pack") {
    group = "tools"
    description = "Pack game textures"

    dependsOn("toolsClasses")

    classpath = sourceSets["tools"].runtimeClasspath

    mainClass.set("Main")
}
