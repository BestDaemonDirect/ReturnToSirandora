package com.bestdaemon.returntosirandora.entities;

import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;

public class Entity {
    protected Rectangle hitbox;

    protected boolean isFlipX;
    protected boolean isFlipY;


    public Rectangle getHitbox(){
        return hitbox;
    }

    public void setPosition(Vector2 position){
        hitbox.x = position.x;
        hitbox.y = position.y;
    }

    public Vector2 getPosition(){
        return hitbox.getPosition(new Vector2());
    }


    public float getX(){
        return hitbox.x;
    }

    public float getY(){
        return hitbox.y;
    }
}
