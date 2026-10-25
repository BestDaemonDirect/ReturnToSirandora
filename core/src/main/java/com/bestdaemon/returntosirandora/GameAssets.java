package com.bestdaemon.returntosirandora;

import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.utils.ObjectMap;

public class GameAssets {
    public static GameAssets instance;

    private AssetManager assetManager;

    private ObjectMap<String, String> musicSnapshot;
    private ObjectMap<String, String> soundSnapshot;
    private ObjectMap<String, String> atlasSnapshot;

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
        if (path == null) return null;

        return assetManager.get(path, Music.class);
    }

}
