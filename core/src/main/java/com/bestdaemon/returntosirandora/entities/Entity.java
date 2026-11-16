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

    public void setPosition(Vector2 position){}

    public Vector2 getPosition(){
        return new Vector2();
    }


    public float getX(){
        return 0;
    }
    public float getY(){
        return 0;
    }
}
