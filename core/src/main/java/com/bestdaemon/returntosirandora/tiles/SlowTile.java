package com.bestdaemon.returntosirandora.tiles;

import com.bestdaemon.returntosirandora.charactersLogic.Character;

public class SlowTile extends TileBlock{
    public SlowTile(float x, float y, float w, float h){
        super(x, y, w, h);
    }

    @Override 
    public boolean collisionWithX(Character player){
        return true;
    }

    @Override 
    public boolean collisionWithY(Character player){
        return true;
    }
}
