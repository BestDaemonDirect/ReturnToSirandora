package com.bestdaemon.returntosirandora.blocks;

import com.bestdaemon.returntosirandora.charactersLogic.Character;

public interface TileBlock {
    public void collisionWithX(Character player);
    public void collisionWithY(Character player);
}
