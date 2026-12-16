package com.bestdaemon.returntosirandora.ui.utils;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator;
import com.badlogic.gdx.utils.Disposable;
import com.badlogic.gdx.utils.IntMap;

///import com.badlogic.gdx.utils.ObjectMap;
import com.bestdaemon.utils.Path;

public class FontManager implements Disposable {
    private final FreeTypeFontGenerator generator;

    /// private final ObjectMap<String, FreeTypeFontGenerator> generatorsCache = new ObjectMap<>();
    private final IntMap<BitmapFont> fontCache = new IntMap<>();

    public static final int SIZE2 = 2;
    public static final int SIZE4 = 4;
    public static final int SIZE8 = 8;
    public static final int SIZE16 = 16;
    public static final int SIZE32 = 32;
    public static final int SIZE64 = 64;
    public static final int SIZE128 = 128;

    public static final FontManager instance = new FontManager();

    private FontManager(){
        generator = new FreeTypeFontGenerator(Path.font("PixelFont.ttf"));
    }


    public BitmapFont getFont(int size){
        if (fontCache.containsKey(size)) {
            return fontCache.get(size);
        }

        FreeTypeFontGenerator.FreeTypeFontParameter parameter = new FreeTypeFontGenerator.FreeTypeFontParameter();
        parameter.size = size;
        parameter.borderWidth = size / 16f;

        parameter.minFilter = Texture.TextureFilter.Nearest;
        parameter.magFilter = Texture.TextureFilter.Nearest;

        BitmapFont newFont = generator.generateFont(parameter);
        fontCache.put(size, newFont);

        return newFont;
    }

    @Override
    public void dispose() {
        generator.dispose();
        for (BitmapFont font : fontCache.values()) {
            font.dispose();
        }
        fontCache.clear();
    }
}
