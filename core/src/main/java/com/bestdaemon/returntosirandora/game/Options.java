package com.bestdaemon.returntosirandora.game;

import com.badlogic.gdx.files.FileHandle;
import com.bestdaemon.utils.JsonUtils;

public class Options {
    private static final String OPTION_JSON = "config/settings.json";
    public static Options instance = new Options();

    public boolean vsyncEnabled = true;
    public boolean fullscreen = false;

    public int fpsLimit = 120;

    public float musicVolume = 0.7f;
    public float sfxVolume = 1.0f;

    public boolean debugEnabled = false;

    private Options() {}


    public float getFpsMin(){
        return 1f / fpsLimit;
    }

    public static void loadOptions() {
        FileHandle file = new FileHandle(OPTION_JSON);

        if (!file.exists()) {
            saveOptions();
            return;
        }

        instance = JsonUtils.fromJson(Options.class, file);

    }

    public static void saveOptions() {
        if (Options.instance == null) {
            return;
        }

        FileHandle file = new FileHandle(OPTION_JSON);
        JsonUtils.toJson(instance, Options.class, file);

    }

}
