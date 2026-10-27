plugins {
    java
}

dependencies {
    implementation("com.google.code.gson:gson:2.13.2")

    implementation("com.badlogicgames.gdx:gdx:1.13.5")

    implementation("com.badlogicgames.gdx:gdx-freetype:1.13.5")

    implementation("com.badlogicgames.gdx:gdx-backend-lwjgl3:1.13.5")

    implementation("games.pixscape:pixscape-runtime:0.2.2")

    runtimeOnly("com.badlogicgames.gdx:gdx-platform:1.13.5:natives-desktop")
}