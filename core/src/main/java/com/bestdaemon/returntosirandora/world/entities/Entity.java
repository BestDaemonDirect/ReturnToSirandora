package com.bestdaemon.returntosirandora.world.entities;

import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;

public class Entity {
    protected Rectangle hitbox;

    protected boolean isFlipX;
    protected boolean isFlipY;

    protected float alpha = 1f;

    protected float renderWidth = 128f;
    protected float renderHeight = 128f;

    protected float renderOffsetX;
    protected float renderOffsetY;

    public TextureRegion getRegion(float deltaTime){
        return null;
    }


    public float getAlpha(){
        return alpha;
    }


    public boolean isFlipX(){return isFlipX;}
    public boolean isFlipY(){return isFlipY;}

    public float getRenderWidth(){
        return renderWidth;
    }

    public float getRenderHeight(){
        return renderHeight;
    }

    public Rectangle getHitbox(){return hitbox;}

    public void setPosition(float x, float y){
        hitbox.x = x;
        hitbox.y = y;
    }

    public void setPosition(Vector2 position){
        hitbox.x = position.x;
        hitbox.y = position.y;
    }

    public Vector2 getPosition(){
        return new Vector2(hitbox.x, hitbox.y);
    }

    public float getOffsetX(){
        return renderOffsetX;
    }

    public float getOffsetY(){
        return renderOffsetY;
    }

    public float getX(){
        return hitbox.x;
    }

    public float getY(){
        return hitbox.y;
    }
}
