package com.returntosirandora.utils;

import com.badlogic.gdx.graphics.glutils.ShapeRenderer;

public class DebugShapeRenderer {
    private ShapeRenderer shapeRenderer;

    public DebugShapeRenderer() {
        shapeRenderer = new ShapeRenderer();
    }

    public void render() {
        shapeRenderer.begin();

        shapeRenderer.rect(100, 100, 100, 100);

        shapeRenderer.end();
    }

    public void dispose() {
        shapeRenderer.dispose();
    }
}
