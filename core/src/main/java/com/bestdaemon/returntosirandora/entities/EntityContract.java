package com.bestdaemon.returntosirandora.entities;

import com.badlogic.gdx.math.Vector2;

public interface EntityContract {
    float getX();
    float getY();

    Vector2 getVelocity();
    Vector2 getPosition();
    void setPosition(Vector2 position);
}
