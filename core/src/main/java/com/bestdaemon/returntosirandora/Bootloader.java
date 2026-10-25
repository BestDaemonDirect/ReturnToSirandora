package com.bestdaemon.returntosirandora;


import com.badlogic.gdx.graphics.g2d.TextureAtlas;

import com.bestdaemon.returntosirandora.content.Characters;
import com.bestdaemon.returntosirandora.content.ContentPaths;
import com.bestdaemon.returntosirandora.content.Worlds;
import com.bestdaemon.returntosirandora.content.Titles;
import com.bestdaemon.returntosirandora.ui.FontManager;
import com.bestdaemon.utils.UAssets;
import com.bestdaemon.utils.UPath;

public class Bootloader {

    public static final String START_SCENE = "match";
    public static final boolean IS_PRODUCTION = false;

    public static void init() {
        Characters.init();
        Titles.init();
        Worlds.init();

        GameAssets.init();

        // World
        GameAssets.instance.registerMusic("fallen-garden", UPath.music("world/fallen-garden.ogg"));
        GameAssets.instance.registerMusic("final-castle", UPath.music("world/castle.ogg"));

        // Chase
        GameAssets.instance.registerMusic("dreadmatrix:chase", UPath.music("chase/dreadmatrix.ogg"));
        GameAssets.instance.registerMusic("fred:chase", UPath.music("chase/fred.ogg"));

        // Protector save him\her
        GameAssets.instance.registerMusic("hank:save", UPath.music("psh/hank.ogg"));

        // Lms
        GameAssets.instance.registerMusic("hank:dreadmatrix", UPath.music("chase/catch-player.ogg"));
        GameAssets.instance.registerMusic("lou:fred", UPath.music("lps/false-persception.ogg"));

        GameAssets.instance.registerMusic("0:lms", UPath.music("lps/good-luck.ogg"));
        GameAssets.instance.registerMusic("1:lms", UPath.music("lps/flower-girl.ogg"));

        //

        GameAssets.instance.finishAllWork();

        UAssets.load(ContentPaths.TILE_SHEET_ATLAS, TextureAtlas.class);
        UAssets.load(UPath.images(ContentPaths.STRING_DEFAULT_ATLAS), TextureAtlas.class);

        UAssets.load(ContentPaths.UI_ATLAS, TextureAtlas.class);
        UAssets.load(ContentPaths.CHARACTER_CLASS_ATLAS, TextureAtlas.class);
        UAssets.load(ContentPaths.CHARACTER_PORTRAIT_ATLAS, TextureAtlas.class);
        UAssets.load(ContentPaths.CHARACTER_ABILITY_ATLAS, TextureAtlas.class);
        UAssets.load(ContentPaths.CHARACTER_EFFECT_ATLAS, TextureAtlas.class);

        UAssets.finishLoading();

    }

    public static void dispose() {
        GameAssets.dispose();
        UAssets.dispose();
        FontManager.instance.dispose();
    }

}
