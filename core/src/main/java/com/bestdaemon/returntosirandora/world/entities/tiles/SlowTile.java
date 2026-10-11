package com.bestdaemon.returntosirandora.world.entities.tiles;

import com.bestdaemon.returntosirandora.charactersLogic.Character;

public class SlowTile extends TileBlock{
    public SlowTile(float x, float y, float w, float h){
        super(x, y, w, h);
        
    }

    @Override
    public void enter(Character player){
        if (player.plusTileType("slowCount") == 1) {
            player.speedPercept.decrease(0.5f);
        }

    }

    @Override
    public void exit(Character player){
        if (player.minusTileType("slowCount") == 0) {
            player.speedPercept.increase(0.5f);
        }
    }


    
}
