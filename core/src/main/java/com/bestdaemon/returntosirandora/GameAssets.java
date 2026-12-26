package com.bestdaemon.returntosirandora;

import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.utils.ObjectMap;

import com.bestdaemon.utils.Logs;

public class GameAssets extends AssetManager{

    public static Texture DEFAULT;
    private static GameAssets instance;

    private final ObjectMap<String, String> musicSnapshot = new ObjectMap<>();
    private final ObjectMap<String, String> soundSnapshot = new ObjectMap<>();
    private final ObjectMap<String, String> atlasSnapshot = new ObjectMap<>();
    private final ObjectMap<String, String> texSnapshot = new ObjectMap<>();

    public static void create(){
        if (instance != null){
            return;
        }

        instance = new GameAssets();

        Pixmap pixel = new Pixmap(1, 1, Pixmap.Format.RGB888);
        pixel.setColor(1, 1, 1, 1);
        pixel.fill();

        DEFAULT = new Texture(pixel);

        pixel.dispose();

    }


    public static void destroy(){
        if (instance == null) return;

        instance.dispose();
        instance = null;

        if (DEFAULT != null) {
            DEFAULT.dispose();
            DEFAULT = null;
        }
    }

    public static boolean control() {
        return instance != null && instance.update(8);
    }

    public static float progress() {
        return instance == null ? 0f : instance.getProgress();
    }

    public static AssetManager getInstance(){
        return instance;
    }

    public static void fastFinish(){
        if (instance != null) {
            instance.finishLoading();
        }
    }

    // 1. Load
    public static void registerMusic(String key, FileHandle path){
        instance.registerResource(key, path, Music.class);
    }

    public static void registerSound(String key, FileHandle path){
        instance.registerResource(key, path, Sound.class);
    }

    public static void registerAtlas(String key, FileHandle path){
        instance.registerResource(key, path, TextureAtlas.class);
    }

    public static void registerTexture(String key, FileHandle path){
        instance.registerResource(key, path, Texture.class);
    }

    // 2. Get
    public static Music getMusic(String key){
        return instance.getResource(key, Music.class);
    }

    public static Sound getSound(String key){
        return instance.getResource(key, Sound.class);
    }

    public static TextureAtlas getAtlas(String key){
        return instance.getResource(key, TextureAtlas.class);
    }

    public static Texture getTexture(String key){
        return instance.getResource(key, Texture.class);
    }

    // 3. Destroy
    public static void destroyMusic(String key){
        instance.destroyResource(key, Music.class);
    }

    public static void destroySound(String key){
        instance.destroyResource(key, Sound.class);
    }

    public static void destroyAtlas(String key){
        instance.destroyResource(key, TextureAtlas.class);
    }

    public static void destroyTexture(String key){
        instance.destroyResource(key, Texture.class);
    }


    // 4. Basic methods
    private GameAssets(){
    }


    private <T> ObjectMap<String, String> getSnapshot(Class<T> type) {
        if (type == Music.class) return musicSnapshot;
        if (type == Sound.class) return soundSnapshot;
        if (type == TextureAtlas.class) return atlasSnapshot;
        if (type == Texture.class) return texSnapshot;

        throw new IllegalArgumentException("Unsupported resource type: " + type.getSimpleName());
    }

    private <T> void registerResource(String key, FileHandle path, Class<T> type) {
        ObjectMap<String, String> snapshot = getSnapshot(type);

        if (snapshot.containsKey(key)) {
            return;
        }

        if (!path.exists()) {
            Logs.warning("GameAssets",
                    String.format("Resource path not found (%s): %s", type.getSimpleName(), path.path()));

            return;
        }

        String resourcePath = path.path();

        snapshot.put(key, resourcePath);
        load(resourcePath, type);

    }

    private <T> void destroyResource(String key, Class<T> type) {
        ObjectMap<String, String> snapshot = getSnapshot(type);

        String path = snapshot.remove(key);

        if (path == null) {
            Logs.warning("GameAssets",
                    String.format("Resource id doesn't exist (%s): %s", type.getSimpleName(), key));

            return;
        }

        unload(path);

    }

    private <T> T getResource(String key, Class<T> type) {
        ObjectMap<String, String> snapshot = getSnapshot(type);

        String path = snapshot.get(key);

        if (path == null) {
            Logs.warning("GameAssets",
                    String.format("Resource id doesn't exist (%s): %s", type.getSimpleName(), key));

            return null;
        }

        if (!isLoaded(path, type)) {
            Logs.warning("GameAssets",
                    String.format("Resource isn't loaded (%s): %s", type.getSimpleName(), key));

            return null;
        }

        return get(path, type);
    }


}
