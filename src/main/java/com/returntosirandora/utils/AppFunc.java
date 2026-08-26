package com.returntosirandora.utils;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.utils.ScreenUtils;

public class AppFunc {
    private static boolean isDebug = false;

    private AppFunc() {
    }

    public static void exit() {
        Gdx.app.exit();
    }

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

    public static void clear(float r, float g, float b) {
        ScreenUtils.clear(r, g, b, 1f);
    }

    public static void clear(Color color) {
        ScreenUtils.clear(color);
    }

    public static void debugStage(Stage stage) {
        if (Gdx.input.isKeyJustPressed(Input.Keys.F3)) {
            isDebug = !isDebug;
            stage.setDebugAll(isDebug);
        }
    }

}
