package com.bestdaemon.returntosirandora.graphics.renderers;

import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.bestdaemon.returntosirandora.world.tiles.TileBlock;

public class SpriteObjectRenderer {
    protected Sprite sprite = new Sprite();

    public void render(TileBlock object, SpriteBatch batch){
        TextureRegion region = object.getRegion();

        if (region == null){return;}

        sprite.setRegion(region);

        sprite.setSize(object.getRenderWidth(), object.getRenderHeight());
        sprite.setPosition(object.getX(), object.getY());

        sprite.setFlip(object.isFlipX(), object.isFlipY());
        sprite.setAlpha(object.getAlpha());

        sprite.draw(batch);
    }
}
