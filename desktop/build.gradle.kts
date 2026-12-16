plugins {
    java
    application
}

sourceSets {
    main {
        resources {
            srcDir(rootProject.file("assets"))
        }
    }
}

val gdxVersion = providers.gradleProperty("gdxVersion").get()


dependencies {
    implementation(project(":core"))

    implementation("com.badlogicgames.gdx:gdx-backend-lwjgl3:$gdxVersion")

    runtimeOnly("com.badlogicgames.gdx:gdx-platform:$gdxVersion:natives-desktop")
    runtimeOnly("com.badlogicgames.gdx:gdx-box2d-platform:$gdxVersion:natives-desktop")

    implementation("com.badlogicgames.gdx:gdx-freetype-platform:$gdxVersion:natives-desktop")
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