package com.bestdaemon.returntosirandora.tiles;

import com.badlogic.gdx.math.Rectangle;
import com.bestdaemon.returntosirandora.charactersLogic.Character;

public abstract class TileBlock {
    protected Rectangle hitbox;

    public TileBlock(float x, float y, float w, float h){
        hitbox = new Rectangle(x, y, w, h);
    }

    abstract public void collisionWithX(Character player);
    abstract public void collisionWithY(Character player);
}
