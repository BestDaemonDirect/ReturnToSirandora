package com.returntosirandora;

import java.util.HashMap;
import java.util.Map;

import com.badlogic.gdx.graphics.g2d.TextureAtlas;


import com.returntosirandora.characters.content.CharacterAbilities;
import com.returntosirandora.characters.content.CharacterSkins;
import com.returntosirandora.characters.content.Characters;
import com.returntosirandora.characters.defenition.CharacterDescription;
import com.returntosirandora.content.ContentPaths;
import com.returntosirandora.content.maps.Maps;
import com.returntosirandora.content.titles.Titles;
import com.returntosirandora.utils.UAssets;
import com.returntosirandora.utils.UPath;

public class Bootloader {

    public static final String START_SCENE = "match";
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


        UAssets.load(UPath.images(CharacterDescription.getDefaultAtlasPath()), TextureAtlas.class);

        UAssets.load(ContentPaths.UI_ATLAS, TextureAtlas.class);
        UAssets.load(ContentPaths.CLASSIFICATION_ATLAS, TextureAtlas.class);
        UAssets.load(ContentPaths.CHARACTER_PORTRAIT_ATLAS, TextureAtlas.class);

        UAssets.finishLoading();

    }

    public static void dispose() {
        UAssets.dispose();
    }

}
