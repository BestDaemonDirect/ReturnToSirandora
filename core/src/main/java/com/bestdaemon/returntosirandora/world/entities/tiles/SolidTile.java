package com.bestdaemon.returntosirandora.world.entities.tiles;

import com.badlogic.gdx.math.Rectangle;
import com.bestdaemon.returntosirandora.character.Character;

public class SolidTile extends TileBlock{


    public SolidTile(float x, float y, float w, float h){
        super(x, y, w, h, "solid");
    }


    @Override 
    public boolean collisionWithX(Character player) {
        if (player.isGhost()) return false;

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
        if (player.isGhost()) return false;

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
