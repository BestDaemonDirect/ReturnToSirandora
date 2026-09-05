plugins {
    java
    application
}

tasks.named<JavaExec>("run") {
    workingDir = rootProject.projectDir
}

dependencies {
    implementation(project(":core"))

    implementation("com.badlogicgames.gdx:gdx-backend-lwjgl3:1.13.5")

    runtimeOnly(
        "com.badlogicgames.gdx:gdx-platform:1.13.5:natives-desktop"
    )

    implementation("com.badlogicgames.gdx:gdx-freetype:1.13.5")

    implementation(
        "com.badlogicgames.gdx:gdx-freetype-platform:1.13.5:natives-desktop"
    )
}

application {
    mainClass.set("com.returntosirandora.DesktopLauncher")
}