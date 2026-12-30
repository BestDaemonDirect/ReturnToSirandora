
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


tasks.register<Exec>("packageWindows") {
    group = "distribution"
    description = "Create desktop application"
    dependsOn(tasks.jar)

    val appName = providers.gradleProperty("appName").get()
    val appVer = providers.gradleProperty("appVersion").get()
    val appVendor = providers.gradleProperty("appVendor").get()
    val packageType = providers.gradleProperty("packageType").getOrElse("app-image")

    val appDescription = providers.gradleProperty("appDescription").getOrElse("")
    val iconPath = providers.gradleProperty("appIcon").get()
    val iconFile = rootProject.file(iconPath)

    val osName = System.getProperty("os.name").lowercase()
    val isWindows = osName.startsWith("windows")
    val isMac = osName.startsWith("mac")

    val jarFile = tasks.jar.get().archiveFile.get().asFile
    val inputDir = layout.buildDirectory.dir("jpackage-input").get().asFile
    val destDir = layout.buildDirectory.dir("jpackage").get().asFile

    doFirst {
        inputDir.deleteRecursively()
        destDir.deleteRecursively()
        jarFile.copyTo(inputDir.resolve(jarFile.name))
    }

    val jdkDir = javaToolchains.launcherFor(java.toolchain)
        .get().metadata.installationPath
    val tool = if (isWindows) "bin/jpackage.exe" else "bin/jpackage"
    executable = jdkDir.file(tool).asFile.absolutePath

    args(
        "--type", packageType,
        "--name", appName,
        "--app-version", appVer,
        "--vendor", appVendor,
        "--description", appDescription,
        "--icon", iconFile.absolutePath,
        "--input", inputDir.absolutePath,
        "--main-jar", jarFile.name,
        "--main-class", application.mainClass.get(),
        "--dest", destDir.absolutePath
    )

    if (isMac) args("--java-options", "-XstartOnFirstThread")

    if (isWindows && packageType != "app-image") {
        args("--win-menu", "--win-shortcut", "--win-dir-chooser")
    }
}