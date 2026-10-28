package com.bestdaemon.returntosirandora;

import com.badlogic.gdx.Graphics.DisplayMode;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3Application;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3ApplicationConfiguration;
import com.bestdaemon.returntosirandora.game.Options;

public class DesktopLauncher {
    public static void main(String[] args) {

        Options.loadOptions();

        DisplayMode defaultMode = Lwjgl3ApplicationConfiguration.getDisplayMode();

        Lwjgl3ApplicationConfiguration config = new Lwjgl3ApplicationConfiguration();
        config.setTitle("Return to Sirandora");

        config.setWindowedMode((int) (defaultMode.width * 0.8f), (int) (defaultMode.height * 0.8f));
        if (Options.instance.fullscreen) {
            config.setFullscreenMode(defaultMode);
        }

        
        config.setIdleFPS(10);
        config.setForegroundFPS(Options.instance.fpsLimit);
        config.useVsync(Options.instance.vsyncEnabled);
        config.setOpenGLEmulation(Lwjgl3ApplicationConfiguration.GLEmulation.GL30, 3, 2);

        config.setWindowIcon("assets/icon16.png", "assets/icon32.png", "assets/icon64.png", "assets/icon128.png",
                "assets/icon256.png");

        GameApplication.DEBUG = Options.instance.debugEnabled;
        new Lwjgl3Application(new GameApplication(), config);
    }
}
