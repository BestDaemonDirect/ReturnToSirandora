package com.bestdaemon.returntosirandora.content;

import com.badlogic.gdx.files.FileHandle;
import com.bestdaemon.utils.Path;


public class ContentPaths{
    public static final String NOT_BETTER_ID = "none";

    public static final String STRING_NULL_TMX = "not-even-exists.tmx";

    public static final String STRING_DEFAULT_ATLAS = "spritesheet/characters/test/test.atlas";
    public static final String STRING_DEFAULT_PORTRAIT_ID = "chrUndefined";

    public static final String STRING_DEFAULT_ABILITY_ICON_ID = "abilityUndefined";
    public static final String STRING_DEFAULT_EFFECT_ICON_ID = "modUndefined";



    public static final FileHandle PIXEL_FONT = Path.font("PixelFont.ttf");


    public static final FileHandle BASIC_FEAR_VERT = Path.shader("basic_fear.vert");
    public static final FileHandle BASIC_FEAR_FRAG = Path.shader("basic_fear.frag");


    public static final FileHandle MENU_THEME = Path.music("menu.ogg");

    public static final FileHandle DEFAULT_CHARACTER_SPRITES = Path.images("spritesheet/characters/test.atlas");

    public static final FileHandle TILE_SHEET_ATLAS = Path.images("tilesheet/tiles.atlas");

    public static final FileHandle UI_ATLAS = Path.images("ui/ui.atlas");
    public static final FileHandle CHARACTER_CLASS_ATLAS = Path.images("classification/classification.atlas");

    public static final FileHandle CHARACTER_PORTRAIT_ATLAS = Path.images("portrait/characters-portrait.atlas");
    public static final FileHandle CHARACTER_EFFECT_ATLAS = Path.images("modificators/icons.atlas");
    public static final FileHandle CHARACTER_ABILITY_ICONS = Path.images("abilityicons/icons.atlas");



}