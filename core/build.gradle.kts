plugins {
    java
}

val gdxVersion = providers.gradleProperty("gdxVersion").get()
val pixscapeVersion = providers.gradleProperty("pixscapeVersion").get()

dependencies {
    // Libgdx
    implementation("com.badlogicgames.gdx:gdx:$gdxVersion")
    implementation("com.badlogicgames.gdx:gdx-freetype:$gdxVersion")
    implementation("com.badlogicgames.gdx:gdx-backend-lwjgl3:$gdxVersion")
    implementation("com.badlogicgames.gdx:gdx-box2d:$gdxVersion")

    // Pixscape
    implementation("games.pixscape:pixscape-runtime:$pixscapeVersion")

}