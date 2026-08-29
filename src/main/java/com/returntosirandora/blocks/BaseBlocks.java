package com.returntosirandora.blocks;

import com.badlogic.gdx.math.Rectangle;
import com.returntosirandora.characters.logic.Character;

public class BaseBlocks {
    protected Rectangle hitbox;

    public BaseBlocks(float x, float y) {
        hitbox = new Rectangle(x, y, 64, 64);
    }

    public void collisionWithX(Character player) {

    }

    public void collisionWithY(Character player) {

    }
}
