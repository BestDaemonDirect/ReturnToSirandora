package com.bestdaemon.returntosirandora;



import com.bestdaemon.returntosirandora.content.Characters;
import com.bestdaemon.returntosirandora.content.ContentPaths;
import com.bestdaemon.returntosirandora.content.Worlds;
import com.bestdaemon.returntosirandora.content.Titles;
import com.bestdaemon.returntosirandora.ui.utils.FontManager;
import com.bestdaemon.utils.Path;

public class Bootloader {
    public static void init() {
        Characters.init();
        Titles.init();
        Worlds.init();

        GameAssets.init();

        // Fonts
        FontManager.instance.getFont(FontManager.SIZE2);
        FontManager.instance.getFont(FontManager.SIZE4);
        FontManager.instance.getFont(FontManager.SIZE8);
        FontManager.instance.getFont(FontManager.SIZE16);
        FontManager.instance.getFont(FontManager.SIZE32);
        FontManager.instance.getFont(FontManager.SIZE64);
        FontManager.instance.getFont(FontManager.SIZE128);

        // World
        GameAssets.instance.registerMusic("fallen-garden", Path.music("world/fallen-garden.ogg"));
        GameAssets.instance.registerMusic("final-castle", Path.music("world/castle.ogg"));

        // Chase
        GameAssets.instance.registerMusic("dreadmatrix:chase", Path.music("chase/dreadmatrix.ogg"));
        GameAssets.instance.registerMusic("fred:chase", Path.music("chase/fred.ogg"));

        // Protector save him\her
        GameAssets.instance.registerMusic("hank:save", Path.music("psh/hank.ogg"));

        // Lms
        GameAssets.instance.registerMusic("hank:dreadmatrix", Path.music("chase/catch-player.ogg"));
        GameAssets.instance.registerMusic("lou:fred", Path.music("lps/false-persception.ogg"));

        GameAssets.instance.registerMusic("0:lms", Path.music("lps/good-luck.ogg"));
        GameAssets.instance.registerMusic("1:lms", Path.music("lps/flower-girl.ogg"));

        // Spritesheet
        GameAssets.instance.registerAtlas("none", ContentPaths.DEFAULT_CHARACTER_SPRITES);

        GameAssets.instance.registerAtlas("ui", ContentPaths.UI_ATLAS);
        GameAssets.instance.registerAtlas("ability-icons", ContentPaths.CHARACTER_ABILITY_ICONS);

        GameAssets.instance.finishAllWork();

    }

    public static void dispose() {
        GameAssets.dispose();
        FontManager.instance.dispose();
    }

}
