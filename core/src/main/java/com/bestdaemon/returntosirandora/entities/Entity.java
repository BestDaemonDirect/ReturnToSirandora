package com.bestdaemon.returntosirandora.entities;

import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;

public class Entity implements EntityContract{
    protected Rectangle hitbox;

    protected boolean isFlipX;
    protected boolean isFlipY;


    public Rectangle getHitbox(){
        return hitbox;
    }

    @Override
    public void setPosition(Vector2 position){}

    @Override
    public Vector2 getPosition(){
        return new Vector2();
    }


    @Override
    public float getX(){
        return 0;
    }

    @Override
    public float getY(){
        return 0;
    }
}
