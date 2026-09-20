package com.bestdaemon.returntosirandora.ui;

import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture.TextureFilter;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator;
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator.FreeTypeFontParameter;
import com.bestdaemon.returntosirandora.content.ContentPaths;

public class TrueTypeFont {
    private static final String CYRILLIC = "АБВГДЕЁЖЗИЙКЛМНОПРСТУФХЦЧШЩЪЫЬЭЮЯабвгдеёжзийклмнопрстуфхцчшщъыьэюя";

    public static final String CHARS = FreeTypeFontGenerator.DEFAULT_CHARS + CYRILLIC;

    public static BitmapFont getFont(int fontSize){
        BitmapFont font = getFont(fontSize, Color.WHITE, Color.BLACK);
        return font;
    }


    public static BitmapFont getFont(int fontSize, Color fontColor, Color backFontColor) {

        BitmapFont font = getFont(ContentPaths.PIXEL_FONT, fontSize, fontColor, backFontColor);

        return font;
    }


    public static BitmapFont getFont(FileHandle fontPath, int fontSize, Color fontColor, Color bFontColor) {

        FreeTypeFontGenerator generator = new FreeTypeFontGenerator(fontPath);

        FreeTypeFontParameter parameter = new FreeTypeFontParameter();

        parameter.size = fontSize;
        parameter.color = fontColor;
        parameter.characters = CHARS;

        parameter.hinting = FreeTypeFontGenerator.Hinting.None;
        parameter.minFilter = TextureFilter.Nearest;
        parameter.magFilter = TextureFilter.Nearest;
        parameter.genMipMaps = false;

        parameter.borderStraight = true;
        parameter.borderWidth = Math.max(1f, fontSize / 16f);

        parameter.borderColor = bFontColor == null ? Color.BLACK : bFontColor;

        BitmapFont font = generator.generateFont(parameter);

        generator.dispose();

        return font;
    }

}
