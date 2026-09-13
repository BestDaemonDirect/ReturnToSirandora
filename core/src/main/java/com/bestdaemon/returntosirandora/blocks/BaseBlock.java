package com.bestdaemon.returntosirandora.blocks;

import com.badlogic.gdx.math.Rectangle;
import com.bestdaemon.returntosirandora.charactersLogic.Character;

public class BaseBlock implements TileBlock{
    protected Rectangle hitbox;

    public BaseBlock(float x, float y, float w, float h) {
        hitbox = new Rectangle(x, y, w, h);
    }

    @Override 
    public void collisionWithX(Character player) {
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
        }

    }

    @Override 
    public void collisionWithY(Character player) {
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
        }
    }
}
