
plugins {
    java
    application
}

val gdxVersion = providers.gradleProperty("gdxVersion").get()

val assetsDir = rootProject.layout.projectDirectory.dir("assets")

sourceSets {
    main {
        resources {
            srcDir(assetsDir)
        }
    }
}

dependencies {
    implementation(project(":core"))

    implementation("com.badlogicgames.gdx:gdx-backend-lwjgl3:$gdxVersion")

    runtimeOnly("com.badlogicgames.gdx:gdx-platform:$gdxVersion:natives-desktop")
    runtimeOnly("com.badlogicgames.gdx:gdx-box2d-platform:$gdxVersion:natives-desktop")

    runtimeOnly("com.badlogicgames.gdx:gdx-freetype-platform:$gdxVersion:natives-desktop")
}

application {
    mainClass.set("com.bestdaemon.returntosirandora.DesktopLauncher")
}

tasks.named<JavaExec>("run") {
    workingDir = rootProject.projectDir
}

tasks.jar {
    archiveFileName.set("ReturnToSirandora.jar")
    duplicatesStrategy = DuplicatesStrategy.EXCLUDE

    val resourcesPath = sourceSets.main.get().output.resourcesDir!!.toPath()
    exclude { it.file.toPath().startsWith(resourcesPath) }

    from(assetsDir) {
        into("assets")
    }

    from({
        configurations.runtimeClasspath.get().map {
            if (it.isDirectory) it else zipTree(it)
        }
    })

    exclude(
        "META-INF/INDEX.LIST",
        "META-INF/*.SF",
        "META-INF/*.DSA",
        "META-INF/*.RSA"
    )

    manifest {
        attributes("Main-Class" to application.mainClass.get())
    }
}
