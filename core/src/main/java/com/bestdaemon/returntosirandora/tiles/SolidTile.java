package com.bestdaemon.returntosirandora.tiles;

import com.badlogic.gdx.math.Rectangle;
import com.bestdaemon.returntosirandora.charactersLogic.Character;

public class SolidTile implements TileBlock{
    protected Rectangle hitbox;
    protected boolean forGhost;

    public SolidTile(float x, float y, float w, float h) {
        hitbox = new Rectangle(x, y, w, h);
        forGhost = true;
    }

    public SolidTile(float x, float y, float w, float h, boolean forGhost){
        this(x, y, w, h);
        this.forGhost = forGhost;
    }

    @Override 
    public void collisionWithX(Character player) {
        if (forGhost && player.isGhost()) return;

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
        if (forGhost && player.isGhost()) return;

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
