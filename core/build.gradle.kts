plugins {
    java
}

val pixscapeVersion = "0.2.5-SNAPSHOT"
val libgdxVersion = "1.13.5"

dependencies {
    // Libgdx
    implementation("com.badlogicgames.gdx:gdx:$libgdxVersion")
    implementation("com.badlogicgames.gdx:gdx-freetype:$libgdxVersion")
    implementation("com.badlogicgames.gdx:gdx-backend-lwjgl3:$libgdxVersion")
    implementation("com.badlogicgames.gdx:gdx-box2d:${libgdxVersion}")
    runtimeOnly("com.badlogicgames.gdx:gdx-platform:$libgdxVersion:natives-desktop")

    // Pixscape
    implementation("games.pixscape:pixscape-runtime:$pixscapeVersion")

}