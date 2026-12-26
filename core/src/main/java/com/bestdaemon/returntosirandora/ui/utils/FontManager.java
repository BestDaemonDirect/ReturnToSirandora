package com.bestdaemon.returntosirandora.ui.utils;

import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator;
import com.badlogic.gdx.utils.Disposable;
import com.badlogic.gdx.utils.ObjectMap;

import com.bestdaemon.utils.Logs;
import com.bestdaemon.utils.Path;

public class FontManager {
    public static final int SIZE8 = 8;
    public static final int SIZE16 = 16;
    public static final int SIZE32 = 32;
    public static final int SIZE64 = 64;
    public static final int SIZE128 = 128;

    private static final ObjectMap<String, FontSource> sources = new ObjectMap<>();
    private static boolean created;

    private FontManager(){}

    public static void create(){
        if (created) return;

        register("default", Path.font("pixel.fnt"));
        created = true;
    }

    public static void destroy(){
        if (!created) return;

        for (FontSource source : sources.values()) {
            source.dispose();
        }

        sources.clear();
        created = false;
    }


    public static void register(String name, FileHandle path) {
        if (sources.containsKey(name)) {
            Logs.warning("FontManager", name + " already exists.");
            return;
        }

        if (!path.exists()){
            Logs.warning("FontManager", "Path does not exists: " + path.path());
            return;
        }

        String extension = path.extension().toLowerCase();

        FontSource source;

        switch (extension) {
            case "ttf":
                source = new TtfSource(path);
                break;

            case "fnt":
                source = new FntSource(path);
                break;

            default:
                Logs.warning("FontManager", "Unsupported font format: " + extension);
                return;
        }

        sources.put(name, source);
    }


    public static BitmapFont getFont(int size) {
        return getFont("default", size);
    }

    public static BitmapFont getFont(String name, int size) {
        FontSource source = sources.get(name);

        if (source == null) {
            Logs.warning("FontManager", "Unknown font: " + name);
            return null;
        }

        return source.getFont(size);
    }



    private abstract static class FontSource implements Disposable{
        protected final ObjectMap<Integer, BitmapFont> cache = new ObjectMap<>();

        public BitmapFont getFont(int size) {
            BitmapFont font = cache.get(size);

            if (font != null) {
                return font;
            }

            font = createFont(size);
            cache.put(size, font);

            return font;
        }

        protected abstract BitmapFont createFont(int size);

        @Override
        public void dispose() {
            for (BitmapFont font : cache.values()) {
                font.dispose();
            }

            cache.clear();
        }
    }

    private static class TtfSource extends FontSource {

        private final FreeTypeFontGenerator generator;

        public TtfSource(FileHandle path) {
            generator = new FreeTypeFontGenerator(path);
        }

        @Override
        protected BitmapFont createFont(int size) {
            FreeTypeFontGenerator.FreeTypeFontParameter parameter =
                    new FreeTypeFontGenerator.FreeTypeFontParameter();

            parameter.size = size;
            parameter.borderWidth = size / 16f;

            return generator.generateFont(parameter);
        }

        @Override
        public void dispose() {
            super.dispose();
            generator.dispose();
        }
    }

    private static class FntSource extends FontSource {

        private final FileHandle path;

        public FntSource(FileHandle path) {
            this.path = path;
        }

        @Override
        protected BitmapFont createFont(int size) {
            BitmapFont font = new BitmapFont(path);

            float originalSize = font.getLineHeight();
            float scale = size / originalSize;

            font.getData().setScale(scale);

            return font;
        }
    }
}
