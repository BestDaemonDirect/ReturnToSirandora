package com.returntosirandora.utils;

import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;

public class UAssets {
    private static AssetManager manager = new AssetManager();

    public static boolean isReady() {
        return manager.update();
    }

    public static void finishLoading() {
        manager.finishLoading();
    }

    public static void unloadAtlas(FileHandle atlasPath) {
        manager.unload(atlasPath.path());
    }

    public static void loadAtlas(FileHandle atlasPath) {
        manager.load(atlasPath.path(), TextureAtlas.class);
    }

    public static TextureAtlas getAtlas(FileHandle atlasPath) {
        return manager.get(atlasPath.path(), TextureAtlas.class);
    }

    public static void dispose() {
        manager.dispose();
    }
}
