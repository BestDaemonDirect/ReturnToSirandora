package com.returntosirandora.utils;

import com.badlogic.gdx.Gdx;

public class AppFunc {
    public static void setFps(int fps) {
        Gdx.graphics.setForegroundFPS(fps);
    }

    public static void setVsync(boolean vsync) {
        Gdx.graphics.setVSync(vsync);
    }

    public static void fullscreenOn() {
        Gdx.graphics.setFullscreenMode(Gdx.graphics.getDisplayMode());
    }

    public static void fullscreenOff() {
        Gdx.graphics.setWindowedMode(800, 600);
    }

}
