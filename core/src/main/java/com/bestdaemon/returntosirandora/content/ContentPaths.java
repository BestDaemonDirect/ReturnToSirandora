package com.bestdaemon.returntosirandora.content;

import com.badlogic.gdx.files.FileHandle;
import com.bestdaemon.utils.Path;


public class ContentPaths{
    public static final String NOT_BETTER_ID = "none";

    public static final String STRING_NULL_TMX = "not-even-exists.tmx";

    public static final String STRING_DEFAULT_ATLAS = "spritesheet/characters/test/test.atlas";
    public static final String STRING_DEFAULT_CHR_ICON_ID = "UnnamedUI";
    public static final String STRING_DEFAULT_CHR_PORTRAIT_ID = "UnnamedIcon";
    public static final String STRING_DEFAULT_CHR_ABILITY_ICON_ID = "abilityUndefined";


    public static final FileHandle PIXEL_FONT = Path.font("PixelFont.ttf");

    public static final FileHandle DEFAULT_CHARACTER_SPRITES = Path.images("spritesheet/characters/test.atlas");


    public static final FileHandle UI_ATLAS = Path.images("ui.atlas");
    public static final FileHandle CHARACTER_ABILITY_ICONS = Path.images("abilities.atlas");



}