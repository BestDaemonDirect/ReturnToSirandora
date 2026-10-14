package com.bestdaemon.returntosirandora.graphics.renderers;

import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.bestdaemon.returntosirandora.world.entities.Entity;

public class ObjectRenderer {
    protected Sprite sprite = new Sprite();

    public void render(Entity object, SpriteBatch batch, float deltaTime){
        TextureRegion region = object.getRegion(deltaTime);

        if (region == null){
            return;
        }

        sprite.setRegion(region);

        sprite.setSize(object.getRenderWidth(), object.getRenderHeight());
        sprite.setPosition(object.getX() - object.getOffsetX(), object.getY() - object.getOffsetY());

        sprite.setFlip(object.isFlipX(), object.isFlipY());

        sprite.setColor(object.r, object.g, object.b, object.a);

        sprite.draw(batch);

    }
}
