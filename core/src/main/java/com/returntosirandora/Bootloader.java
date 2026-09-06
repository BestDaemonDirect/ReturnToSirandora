package com.returntosirandora;

import java.util.HashMap;
import java.util.Map;

import com.returntosirandora.characters.content.CharacterAbilities;
import com.returntosirandora.characters.content.CharacterSkins;
import com.returntosirandora.characters.content.Characters;
import com.returntosirandora.characters.defenition.CharacterDescription;
import com.returntosirandora.content.maps.Worlds;
import com.returntosirandora.content.titles.Titles;

import com.returntosirandora.utils.UAssets;
import com.returntosirandora.utils.UPath;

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

        UAssets.loadAtlas(UPath.images(Characters.get("lou").getAtlasPath()));

        UAssets.finishLoading();

    }

    public static void dispose() {
        UAssets.dispose();
    }

}
