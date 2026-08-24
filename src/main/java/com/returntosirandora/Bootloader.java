package com.returntosirandora;

import java.util.HashMap;
import java.util.Map;

import com.returntosirandora.characters.content.Characters;

public class Bootloader {
    public static final String START_SCENE = "menu";
    public static final HashMap<String, String> SCENES = new HashMap<>(Map.of(
            "menu", "com.returntosirandora.scenes.Menu",
            "loadingGame", "com.returntosirandora.scenes.LoadingScene$LoadingGame",
            "loadingMenu", "com.returntosirandora.scenes.LoadingScene$LoadingMenu",
            "match", "com.returntosirandora.scenes.GamePlay"));

    public static void init() {
        Characters.init();
    }

}
