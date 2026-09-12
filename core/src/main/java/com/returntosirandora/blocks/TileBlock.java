package com.returntosirandora.blocks;

import com.returntosirandora.charactersLogic.Character;

public interface TileBlock {
    public void collisionWithX(Character player);
    public void collisionWithY(Character player);
}
