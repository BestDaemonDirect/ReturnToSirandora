package com.bestdaemon.returntosirandora.ui;

import java.util.ArrayList;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;

public class DrawableManager {
    private final ArrayList<Texture> textures = new ArrayList<>();

    public DrawableManager() {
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

    public void dispose() {
        for (Texture texture : textures) {
            texture.dispose();
        }

        textures.clear();
    }
}
