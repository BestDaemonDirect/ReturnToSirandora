package com.bestdaemon.returntosirandora.tiles;

import com.badlogic.gdx.math.Rectangle;
import com.bestdaemon.returntosirandora.charactersLogic.Character;

public abstract class TileBlock {
    protected Rectangle hitbox;

    public TileBlock(float x, float y, float w, float h){
        hitbox = new Rectangle(x, y, w, h);
    }


    public void enter(Character player){}
    public void exit(Character player){}

    public boolean collisionWithX(Character player){return false;}
    public boolean collisionWithY(Character player){return false;}
}
