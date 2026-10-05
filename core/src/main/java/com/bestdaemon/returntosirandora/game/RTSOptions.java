package com.bestdaemon.returntosirandora.game;

import com.badlogic.gdx.files.FileHandle;
import com.bestdaemon.utils.JsonUtils;

public class RTSOptions {
    private static final String OPTION_JSON = "config/settings.json";
    public static RTSOptions instance = new RTSOptions();

    public boolean vsyncEnabled = true;
    public boolean fullscreen = false;

    public int fpsLimit = 120;

    public float musicVolume = 0.7f;
    public float sfxVolume = 1.0f;

    public boolean debugEnabled = false;

    private RTSOptions() {
    }

    public static void loadOptions() {
        FileHandle file = new FileHandle(OPTION_JSON);

        if (!file.exists()) {
            saveOptions();
            return;
        }

        instance = JsonUtils.fromJson(RTSOptions.class, file);

    }

    public static void saveOptions() {
        if (RTSOptions.instance == null) {
            return;
        }

        FileHandle file = new FileHandle(OPTION_JSON);
        JsonUtils.toJson(instance, RTSOptions.class, file);

    }

}
