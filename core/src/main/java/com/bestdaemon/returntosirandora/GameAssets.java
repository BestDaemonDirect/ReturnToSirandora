package com.bestdaemon.returntosirandora;

import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.utils.ObjectMap;
import com.bestdaemon.utils.Logs;

public class GameAssets {
    public static GameAssets instance;

    private final AssetManager assetManager;

    private final ObjectMap<String, String> musicSnapshot;
    private final ObjectMap<String, String> soundSnapshot;
    private final ObjectMap<String, String> atlasSnapshot;

    public static void init(){
        instance = new GameAssets();
    }

    public static void dispose(){
        instance.assetManager.dispose();
    }

    public GameAssets(){
        // Best collections
        musicSnapshot = new ObjectMap<>();
        soundSnapshot = new ObjectMap<>();
        atlasSnapshot = new ObjectMap<>();

        assetManager = new AssetManager();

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
            Logs.warning(String.format("Music its null: %s", key));
            return null;
        }

        return assetManager.get(path, Music.class);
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
            Logs.warning(String.format("Atlas its null: %s", key));
            return null;
        }

        return assetManager.get(path, TextureAtlas.class);
    }

}
