package com.returntosirandora.ui;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;

public class DrawableManager {
    private final ArrayList<Texture> textures = new ArrayList<>();
    private final Map<String, Texture> textureCache = new HashMap<>();
    private static final Texture ERROR = createErrorTexture();

    public DrawableManager() {
    }

    private static Texture createErrorTexture() {
        Pixmap pixmap = new Pixmap(256, 256, Pixmap.Format.RGBA8888);

        for (int y = 0; y < pixmap.getHeight(); y++) {
            for (int x = 0; x < pixmap.getWidth(); x++) {

                float t = (float) y / pixmap.getHeight();

                int r = (int) (20 + t * 80);
                int g = (int) (5 + t * 10);
                int b = (int) (25 + t * 100);

                pixmap.setColor(r / 255f, g / 255f, b / 255f, 1f);
                pixmap.drawPixel(x, y);
            }
        }

        Texture texture = new Texture(pixmap);
        pixmap.dispose();

        return texture;
    }

    public TextureRegionDrawable getDrawable(int width, int height, Color color) {
        Pixmap pixmap = new Pixmap(width, height, Pixmap.Format.RGB888);
        pixmap.setColor(color);
        pixmap.fill();

        Texture texture = new Texture(pixmap);
        textures.add(texture);
        pixmap.dispose();

        return new TextureRegionDrawable(texture);
    }

    public TextureRegionDrawable getDrawable(int width, int height, float r, float g, float b) {
        return getDrawable(width, height, new Color(r, g, b, 1.0f));
    }

    public TextureRegionDrawable getDrawable(FileHandle path) {
        String key = path.path();

        Texture texture = textureCache.get(key);

        if (texture == null) {
            if (path.exists()) {
                texture = new Texture(path);
                textureCache.put(key, texture);
            } else {
                texture = ERROR;
            }
        }

        return new TextureRegionDrawable(texture);
    }

    public void dispose() {
        for (Texture texture : textures) {
            texture.dispose();
        }

        for (Texture texture : textureCache.values()) {
            texture.dispose();
        }

        textures.clear();
    }
}
