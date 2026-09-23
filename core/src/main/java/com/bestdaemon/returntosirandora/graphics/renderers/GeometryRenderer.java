package com.bestdaemon.returntosirandora.graphics.renderers;


import com.badlogic.gdx.graphics.glutils.ShapeRenderer;

public class GeometryRenderer {
    private final ShapeRenderer shapeRenderer;

    public GeometryRenderer(){
        shapeRenderer = new ShapeRenderer();

    }


    public void dispose(){
        shapeRenderer.dispose();
    }
}