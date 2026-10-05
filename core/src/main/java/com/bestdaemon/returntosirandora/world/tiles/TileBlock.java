package com.bestdaemon.returntosirandora.world.tiles;

import com.badlogic.gdx.math.Rectangle;
import com.bestdaemon.returntosirandora.charactersLogic.Character;

public class TileBlock {
    

    protected Rectangle hitbox;
   
    public TileBlock(float x, float y, float w, float h){
        hitbox = new Rectangle(x, y, w, h);
    }



    public void enter(Character player){}
    public void exit(Character player){}

    public boolean collisionWithX(Character player){return hitbox.overlaps(player.getHitbox());}
    public boolean collisionWithY(Character player){return hitbox.overlaps(player.getHitbox());}
}
