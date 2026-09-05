val gdxVersion = "1.13.5"

plugins {
    java
    application
    id("com.gradleup.shadow") version "9.1.0"
}


allprojects {
    repositories {
        mavenCentral()
    }
}


sourceSets {
    create("tools") {
        java.srcDir("tools/src/main/java")
        resources.srcDir("tools/src/main/resources")
    }
}


dependencies {
    add("toolsImplementation", "com.badlogicgames.gdx:gdx:$gdxVersion")
    add("toolsImplementation", "com.badlogicgames.gdx:gdx-tools:$gdxVersion")


}



application {
    mainClass.set("DesktopLauncher")
}




tasks.register<JavaExec>("pack") {
    group = "tools"
    description = "Pack game textures"

    dependsOn("toolsClasses")

    classpath = sourceSets["tools"].runtimeClasspath

    mainClass.set("Main")
}
