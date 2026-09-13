package com.bestdaemon.returntosirandora.utils;

import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.assets.AssetLoaderParameters;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;

public class UAssets {

    private static final AssetManager manager = new AssetManager();
    public static final Texture BASE = getOneXOneTexture();

    private static Texture getOneXOneTexture(){
        Pixmap pixmap = new Pixmap(1, 1, Pixmap.Format.RGB888);
        pixmap.setColor(1, 1, 1, 1);
        pixmap.drawPixel(0, 0);

        Texture texture = new Texture(pixmap);
        pixmap.dispose();

        return texture;

    }

    public static boolean isReady() {
        return manager.update();
    }

    public static void finishLoading() {
        manager.finishLoading();
    }

    public static <T> void load(FileHandle path, Class<T> type) {
        manager.load(path.path(), type);
    }

    public static <T> void load(FileHandle path, Class<T> type, AssetLoaderParameters<T> params){
        manager.load(path.path(), type, params);
    }

    public static <T> void unload(FileHandle path) {
        manager.unload(path.path());
    }

    public static <T> T get(FileHandle path, Class<T> type) {
        return manager.get(path.path(), type);
    }

    public static void dispose() {
        BASE.dispose();

        manager.dispose();
    }
}
