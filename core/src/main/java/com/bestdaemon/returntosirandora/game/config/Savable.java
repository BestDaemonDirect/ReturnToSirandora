package com.bestdaemon.returntosirandora.game.config;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.files.FileHandle;
import com.bestdaemon.utils.JsonUtils;
import com.bestdaemon.utils.OSUtils;

public abstract class Savable<T extends Savable<T>> {
    private static final String LOCAL_DIR = "ReturnToSirandora/";

    protected abstract void loadData(T data);
    protected abstract Class<T> getType();
    protected abstract String getPath();

    public void load(){
        FileHandle file = getFile(getPath());

        if (!file.exists()){
            save();
            return;
        }

        T data = JsonUtils.fromJson(getType(), file);
        loadData(data);
    }

    public void save(){
        FileHandle file = getFile(getPath());

        JsonUtils.toJson(this, getType(), file);

    }

    public static FileHandle getFile(String file){
        if (OSUtils.isMobile() && Gdx.files != null){
            if (Gdx.files.isExternalStorageAvailable()){
                return Gdx.files.external(LOCAL_DIR + file);
            }

            return Gdx.files.local(LOCAL_DIR + file);
        }

        return new FileHandle(LOCAL_DIR + file);
    }
}
