package com.returntosirandora.utils;

import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;

public class SafeLoad {
    private static final Texture ERROR = createErrorTexture();

    private SafeLoad() {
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

    public static Texture image(FileHandle imageFile) {
        if (imageFile.exists()) {
            return new Texture(imageFile);
        }

        return ERROR;
    }

    public static Texture pixmap(int width, int height, Color color) {
        Pixmap pixmap = new Pixmap(width, height, Pixmap.Format.RGBA8888);
        pixmap.setColor(color);
        pixmap.fill();

        Texture texture = new Texture(pixmap);
        pixmap.dispose();

        return texture;
    }

    public static Texture pixmap(int width, int height, float r, float g, float b) {
        Pixmap pixmap = new Pixmap(width, height, Pixmap.Format.RGBA8888);
        pixmap.setColor(r, g, b, 1.0f);
        pixmap.fill();

        Texture texture = new Texture(pixmap);
        pixmap.dispose();

        return texture;
    }

    public static void dispose(Texture texture) {
        if (texture == ERROR) {
            return;
        }

        texture.dispose();
    }
}
