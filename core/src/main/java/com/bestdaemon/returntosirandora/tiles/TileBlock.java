package com.bestdaemon.returntosirandora.tiles;

import com.bestdaemon.returntosirandora.charactersLogic.Character;

public interface TileBlock {
    public void collisionWithX(Character player);
    public void collisionWithY(Character player);
}
