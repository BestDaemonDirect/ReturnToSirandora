package com.bestdaemon.returntosirandora;


import com.badlogic.gdx.graphics.g2d.TextureAtlas;

import com.bestdaemon.returntosirandora.characters.Characters;
import com.bestdaemon.returntosirandora.content.ContentPaths;
import com.bestdaemon.returntosirandora.content.world.Worlds;
import com.bestdaemon.returntosirandora.content.titles.Titles;
import com.bestdaemon.utils.UAssets;
import com.bestdaemon.utils.UPath;

public class Bootloader {

    public static final String START_SCENE = "match";

    public static void init() {
        Characters.init();
        Titles.init();
        Worlds.init();


        UAssets.load(UPath.images(ContentPaths.STRING_DEFAULT_ATLAS), TextureAtlas.class);

        UAssets.load(ContentPaths.UI_ATLAS, TextureAtlas.class);
        UAssets.load(ContentPaths.CHARACTER_CLASS_ATLAS, TextureAtlas.class);
        UAssets.load(ContentPaths.CHARACTER_PORTRAIT_ATLAS, TextureAtlas.class);
        UAssets.load(ContentPaths.CHARACTER_ABILITY_ATLAS, TextureAtlas.class);
        UAssets.load(ContentPaths.CHARACTER_EFFECT_ATLAS, TextureAtlas.class);

        UAssets.finishLoading();

    }

    public static void dispose() {
        UAssets.dispose();
    }

}
