plugins {
    java
    application
}



dependencies {
    implementation(project(":core"))

    implementation("com.badlogicgames.gdx:gdx-backend-lwjgl3:1.13.5")

    runtimeOnly("com.badlogicgames.gdx:gdx-platform:1.13.5:natives-desktop")

    implementation("com.badlogicgames.gdx:gdx-freetype:1.13.5")
    implementation("com.badlogicgames.gdx:gdx-freetype-platform:1.13.5:natives-desktop")
}

application {
    mainClass.set("com.bestdaemon.returntosirandora.DesktopLauncher")
}

tasks.jar {
    archiveFileName.set("ReturnToSirandora.jar")

    duplicatesStrategy = DuplicatesStrategy.EXCLUDE

    dependsOn(configurations.runtimeClasspath)

    from(
        configurations.runtimeClasspath.get().map {
            if (it.isDirectory) it else zipTree(it)
        }
    )

    exclude(
        "META-INF/INDEX.LIST",
        "META-INF/*.SF",
        "META-INF/*.DSA",
        "META-INF/*.RSA"
    )

    manifest {
        attributes(
            "Main-Class" to application.mainClass.get()
        )
    }
}