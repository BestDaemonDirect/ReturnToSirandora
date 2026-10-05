package com.bestdaemon.utils;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.files.FileHandle;

public class UPath {
    private static final FileHandle ASSETS = Gdx.files.internal("assets");

    private UPath() {

    }

    public static FileHandle root(String path){
        return ASSETS.child(path);
    }

    public static FileHandle meta(String path) {
        return ASSETS.child("meta").child(path);
    }

    public static FileHandle maps(String path) {
        return ASSETS.child("maps").child(path);
    }

    public static FileHandle music(String path) {
        return ASSETS.child("music").child(path);
    }

    public static FileHandle shader(String path) {
        return ASSETS.child("shaders").child(path);
    }

    public static FileHandle images(String path) {
        return ASSETS.child("images").child(path);
    }

    public static FileHandle font(String path) {
        return ASSETS.child("fonts").child(path);
    }

    public static FileHandle sound(String path) {
        return ASSETS.child("sound").child(path);
    }
}
