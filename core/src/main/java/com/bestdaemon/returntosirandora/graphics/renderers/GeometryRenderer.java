package com.bestdaemon.returntosirandora.graphics.renderers;


import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Rectangle;

public class GeometryRenderer {
    private final ShapeRenderer shapeRenderer;

    public GeometryRenderer(){
        shapeRenderer = new ShapeRenderer();

    }

    public ShapeRenderer getShapeRenderer(){return shapeRenderer;}


    public void renderRect(Rectangle rect){
        shapeRenderer.begin(ShapeRenderer.ShapeType.Line);

        shapeRenderer.setColor(1, 0, 0, 1);

        shapeRenderer.rect(rect.x, rect.y, rect.width, rect.height);

        shapeRenderer.end();
    }


    public void dispose(){
        shapeRenderer.dispose();
    }
}