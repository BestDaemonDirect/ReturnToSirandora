package com.bestdaemon.returntosirandora.tiles;

import com.bestdaemon.returntosirandora.charactersLogic.Character;

public class FastTile extends TileBlock{
    public FastTile(float x, float y, float w, float h){
        super(x, y, w, h);
    }

    @Override 
    public void collisionWithX(Character player){
        if (!hitbox.overlaps(player.getHitbox())){
            player.speedPercept.reset();;
            return;
        }

        player.speedPercept.increase(0.25f);
    }

    @Override 
    public void collisionWithY(Character player){
        if (!hitbox.overlaps(player.getHitbox())){
            player.speedPercept.reset();;
            return;
        }

        player.speedPercept.increase(0.25f);
    }
}
