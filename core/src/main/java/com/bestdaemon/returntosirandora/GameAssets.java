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

public class GameAssets {
    public static GameAssets instance;
    public static Texture DEFAULT;

    private final AssetManager assetManager;

    private final ObjectMap<String, String> musicSnapshot;
    private final ObjectMap<String, String> soundSnapshot;
    private final ObjectMap<String, String> atlasSnapshot;

    public static void init(){
        instance = new GameAssets();

        Pixmap pixel = new Pixmap(1, 1, Pixmap.Format.RGB888);
        pixel.setColor(1, 1, 1, 1);
        pixel.fill();

        DEFAULT = new Texture(pixel);

        pixel.dispose();
    }

    public static void dispose(){
        instance.assetManager.dispose();
        DEFAULT.dispose();
    }


    public GameAssets(){
        // Best collections
        musicSnapshot = new ObjectMap<>();
        soundSnapshot = new ObjectMap<>();
        atlasSnapshot = new ObjectMap<>();

        assetManager = new AssetManager();

    }

    public AssetManager getAssetManager(){
        return assetManager;
    }

    public void finishAllWork(){
        assetManager.finishLoading();
    }

    public boolean update(){
        return assetManager.update();
    }

    public void registerMusic(String key, FileHandle path){
        if (!musicSnapshot.containsKey(key)){
            musicSnapshot.put(key, path.path());
            assetManager.load(path.path(), Music.class);
        }

    }

    public Music getMusic(String key){
        String path = musicSnapshot.get(key);
        if (path == null){
            Logs.warning(String.format("Music id doesn`t exist: %s", key));
            return null;
        }

        return assetManager.get(path, Music.class);
    }


    public void registerSound(String key, FileHandle path){
        if (!soundSnapshot.containsKey(key)){
            soundSnapshot.put(key, path.path());
            assetManager.load(path.path(), Sound.class);
        }
    }

    public Sound getSound(String key){
        String path = soundSnapshot.get(key);
        if (path == null){
            Logs.warning(String.format("Sound id doesn`t exist: %s", key));
            return null;
        }

        return assetManager.get(path, Sound.class);
    }


    public void registerAtlas(String key, FileHandle path){
        if (!atlasSnapshot.containsKey(key)){
            atlasSnapshot.put(key, path.path());
            assetManager.load(path.path(), TextureAtlas.class);
        }

    }

    public TextureAtlas getAtlas(String key){
        String path = atlasSnapshot.get(key);
        if (path == null){
            Logs.warning(String.format("Atlas id doesn`t exist: %s", key));
            return null;
        }

        return assetManager.get(path, TextureAtlas.class);
    }

}
