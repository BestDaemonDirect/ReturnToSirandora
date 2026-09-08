package com.returntosirandora;

import java.util.HashMap;
import java.util.Map;

import com.returntosirandora.characters.content.CharacterAbilities;
import com.returntosirandora.characters.content.CharacterSkins;
import com.returntosirandora.characters.content.Characters;
import com.returntosirandora.characters.defenition.CharacterDescription;
import com.returntosirandora.content.maps.Maps;
import com.returntosirandora.content.titles.Titles;

import com.returntosirandora.utils.UAssets;
import com.returntosirandora.utils.UPath;

public class Bootloader {
    public static final String START_SCENE = "menu";
    public static final HashMap<String, String> SCENES = new HashMap<>(Map.of(
            "load-menu", "com.returntosirandora.scenes.LoadMenu",
            "load-game", "com.returntosirandora.scenes.LoadGame",

            "menu", "com.returntosirandora.scenes.Menu",
            "match", "com.returntosirandora.scenes.GamePlay"));

    public static void init() {
        Characters.init();
        CharacterSkins.init();
        CharacterAbilities.init();
        Titles.init();
        Maps.init();

        UAssets.loadAtlas(UPath.images(Characters.get("lou").getAtlasPath()));
        UAssets.loadAtlas(UPath.images("atlas/classification/classification.atlas"));
        UAssets.loadAtlas(UPath.images("atlas/portrait/characters-portrait.atlas"));

        UAssets.finishLoading();

    }

    public static void dispose() {
        UAssets.dispose();
    }

}
