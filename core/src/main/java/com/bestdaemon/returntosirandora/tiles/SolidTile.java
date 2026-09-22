package com.bestdaemon.returntosirandora.tiles;

import com.badlogic.gdx.math.Rectangle;
import com.bestdaemon.returntosirandora.charactersLogic.Character;
import com.bestdaemon.utils.ULogs;

public class SolidTile extends TileBlock{
    protected boolean forGhost;

    public SolidTile(float x, float y, float w, float h) {
        this(x, y, w, h, true);
    }

    public SolidTile(float x, float y, float w, float h, boolean forGhost){
        super(x, y, w, h);
        this.forGhost = forGhost;
    }


    @Override
    public void enter(Character player){
        
        
    }

    @Override
    public void exit(Character player){
        
    }




    @Override 
    public boolean collisionWithX(Character player) {
        if (forGhost && player.isGhost) return false;

        Rectangle playerHitbox = player.getHitbox();
        float dx = player.getVelocity().x;

        
        if (hitbox.overlaps(playerHitbox)) {
            if (dx > 0) {
                playerHitbox.x = hitbox.x - playerHitbox.width;
            }

            else if (dx < 0) {
                playerHitbox.x = hitbox.x + hitbox.width;
            }

            player.getVelocity().x = 0;

            return true;
        }

        return false;

    }

    @Override 
    public boolean collisionWithY(Character player) {
        if (forGhost && player.isGhost) return false;

        Rectangle playerHitbox = player.getHitbox();
        float dy = player.getVelocity().y;

        if (hitbox.overlaps(playerHitbox)) {

            if (dy > 0) {
                playerHitbox.y = hitbox.y - playerHitbox.height;
            }

            else if (dy < 0) {
                playerHitbox.y = hitbox.y + hitbox.height;
            }

            player.getVelocity().y = 0;
            return true;
        }

        return false;
    }
}
