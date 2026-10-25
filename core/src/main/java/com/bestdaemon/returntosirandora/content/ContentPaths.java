package com.bestdaemon.returntosirandora.content;

import com.badlogic.gdx.files.FileHandle;
import com.bestdaemon.utils.UPath;


public class ContentPaths{
    public static final String NOT_BETTER_ID = "none";

    public static final String STRING_NULL_MUSIC = "not-even-exists.ogg";
    public static final String STRING_NULL_TMX = "not-even-exists.tmx";

    public static final String STRING_DEFAULT_ATLAS = "spritesheet/characters/test/test.atlas";
    public static final String STRING_DEFAULT_PORTRAIT_ID = "chrUndefined";

    public static final String STRING_DEFAULT_ABILITY_ICON_ID = "abilityUndefined";
    public static final String STRING_DEFAULT_EFFECT_ICON_ID = "modUndefined";



    public static final FileHandle PIXEL_FONT = UPath.font("PixelFont.ttf");


    public static final FileHandle BASIC_FEAR_VERT = UPath.shader("basic_fear.vert");
    public static final FileHandle BASIC_FEAR_FRAG = UPath.shader("basic_fear.frag");


    public static final FileHandle MENU_THEME = UPath.music("menu.ogg");

    public static final FileHandle TILE_SHEET_ATLAS = UPath.images("tilesheet/tiles.atlas");

    public static final FileHandle UI_ATLAS = UPath.images("ui/ui.atlas");
    public static final FileHandle CHARACTER_CLASS_ATLAS = UPath.images("classification/classification.atlas");

    public static final FileHandle CHARACTER_PORTRAIT_ATLAS = UPath.images("portrait/characters-portrait.atlas");
    public static final FileHandle CHARACTER_EFFECT_ATLAS = UPath.images("modificators/icons.atlas");
    public static final FileHandle CHARACTER_ABILITY_ATLAS = UPath.images("abilityicons/icons.atlas");



}