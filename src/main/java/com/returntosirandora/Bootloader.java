package com.returntosirandora;

import java.util.HashMap;
import java.util.Map;

import com.returntosirandora.characters.content.CharacterAbilities;
import com.returntosirandora.characters.content.CharacterSkins;
import com.returntosirandora.characters.content.Characters;
import com.returntosirandora.content.icons.Icons;
import com.returntosirandora.content.maps.Worlds;
import com.returntosirandora.content.titles.Titles;

public class Bootloader {
    public static final String START_SCENE = "match";
    public static final HashMap<String, String> SCENES = new HashMap<>(Map.of(
            "menu", "com.returntosirandora.scenes.Menu",
            "match", "com.returntosirandora.scenes.GamePlay"));

    public static void init() {
        Characters.init();
        CharacterSkins.init();
        CharacterAbilities.init();
        Worlds.init();
        Titles.init();
        Icons.init();
    }

}
