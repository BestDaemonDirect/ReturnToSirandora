package com.bestdaemon.returntosirandora;

import java.util.HashMap;
import java.util.Map;

import com.badlogic.gdx.graphics.g2d.TextureAtlas;


import com.bestdaemon.returntosirandora.characters.content.CharacterAbilities;
import com.bestdaemon.returntosirandora.characters.content.CharacterSkins;
import com.bestdaemon.returntosirandora.characters.content.Characters;
import com.bestdaemon.returntosirandora.characters.defenition.CharacterDescription;
import com.bestdaemon.returntosirandora.content.ContentPaths;
import com.bestdaemon.returntosirandora.content.maps.Maps;
import com.bestdaemon.returntosirandora.content.titles.Titles;
import com.bestdaemon.utils.UAssets;
import com.bestdaemon.utils.UPath;

public class Bootloader {

    public static final String START_SCENE = "match";
    public static final HashMap<String, String> SCENES = new HashMap<>(Map.of(
            "load-menu", "com.bestdaemon.returntosirandora.scenes.LoadMenu",
            "load-game", "com.bestdaemon.returntosirandora.scenes.LoadGame",
            "menu", "com.bestdaemon.returntosirandora.scenes.Menu",
            "match", "com.bestdaemon.returntosirandora.scenes.GamePlay"));

    public static void init() {
        Characters.init();
        CharacterSkins.init();
        CharacterAbilities.init();
        Titles.init();
        Maps.init();


        UAssets.load(UPath.images(CharacterDescription.DEFAULT_ATLAS_PATH), TextureAtlas.class);

        UAssets.load(ContentPaths.UI_ATLAS, TextureAtlas.class);
        UAssets.load(ContentPaths.CLASSIFICATION_ATLAS, TextureAtlas.class);
        UAssets.load(ContentPaths.CHARACTER_PORTRAIT_ATLAS, TextureAtlas.class);
        UAssets.load(ContentPaths.CHARACTER_ABILITY_ATLAS, TextureAtlas.class);
        UAssets.load(ContentPaths.CHARACTER_MODIFICATOR_ATLAS, TextureAtlas.class);

        UAssets.finishLoading();

    }

    public static void dispose() {
        UAssets.dispose();
    }

}
