package com.returntosirandora;

import com.badlogic.gdx.Graphics.DisplayMode;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3Application;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3ApplicationConfiguration;
import com.returntosirandora.json.Johnson;

public class DesktopLauncher {
    public static void main(String[] args) {

        Johnson settings = new Johnson("config/settings.json");

        DisplayMode defaultMode = Lwjgl3ApplicationConfiguration.getDisplayMode();

        Lwjgl3ApplicationConfiguration config = new Lwjgl3ApplicationConfiguration();
        config.setTitle("Return to Sirandora");

        config.setWindowedMode((int) (defaultMode.width * 0.8f), (int) (defaultMode.height * 0.8f));
        if (settings.get("window.fullscreen", Boolean.class, false)) {
            config.setFullscreenMode(defaultMode);
        }

        config.setIdleFPS(10);
        config.setForegroundFPS(settings.get("window.fps", Integer.class, 60));
        config.useVsync(settings.get("window.vsync", Boolean.class, false));

        config.setWindowIcon("assets/icon16.png", "assets/icon32.png", "assets/icon64.png", "assets/icon128.png", "assets/icon256.png");

        new Lwjgl3Application(new GameApplication(settings), config);
    }
}
