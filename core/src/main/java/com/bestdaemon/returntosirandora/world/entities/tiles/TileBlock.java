package com.bestdaemon.returntosirandora.world.entities.tiles;

import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Rectangle;
import com.bestdaemon.returntosirandora.charactersLogic.Character;
import com.bestdaemon.returntosirandora.world.entities.Entity;

public class TileBlock extends Entity {
    private TextureRegion region;
   
    public TileBlock(float x, float y, float w, float h){
        hitbox = new Rectangle(x, y, w, h);
    }

    public void setContent(TextureRegion region, float renderWidth, float renderHeight, float offsetX, float offsetY){
        this.renderWidth = renderWidth;
        this.renderHeight = renderHeight;

        this.renderOffsetX = offsetX;
        this.renderOffsetY = offsetY;

        this.region = region;
    }

    @Override
    public TextureRegion getRegion(float deltaTime){
        return region;
    }



    public void enter(Character player){}
    public void exit(Character player){}

    public boolean collisionWithX(Character player){return hitbox.overlaps(player.getHitbox());}
    public boolean collisionWithY(Character player){return hitbox.overlaps(player.getHitbox());}
}
