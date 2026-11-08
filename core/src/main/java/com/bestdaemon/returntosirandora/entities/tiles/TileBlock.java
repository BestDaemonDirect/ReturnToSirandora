package com.bestdaemon.returntosirandora.entities.tiles;

import com.badlogic.gdx.math.Rectangle;
import com.bestdaemon.returntosirandora.character.Character;
import com.bestdaemon.returntosirandora.entities.Entity;

public class TileBlock extends Entity {
    private final String group;

    public TileBlock(float x, float y, float w, float h){
        this(x, y, w, h, "none");
    }
   
    public TileBlock(float x, float y, float w, float h, String group){
        hitbox = new Rectangle(x, y, w, h);

        this.group = group;
    }

    public String getGroup(){
        return group;
    }

    public void enter(Character player){}
    public void exit(Character player){}

    public void collideWithMe(Character player, float deltaTime){}

    public boolean collideWithX(Character player){return hitbox.overlaps(player.getHitbox());}
    public boolean collideWithY(Character player){return hitbox.overlaps(player.getHitbox());}
}
