package com.bestdaemon.returntosirandora.tiles;

import com.bestdaemon.returntosirandora.charactersLogic.Character;

public class SlowTile extends TileBlock{
    public SlowTile(float x, float y, float w, float h){
        super(x, y, w, h);
        
    }

    @Override
    public void enter(Character player){
        player.plusTileType("slowCount");

        if (player.getByTileType("slowCount") == 1) {
            player.speedPercept.decrease(0.5f);
        }

    }

    @Override
    public void exit(Character player){
        player.minusTileType("slowCount");

        if (player.getByTileType("slowCount") == 0) {
            player.speedPercept.increase(0.5f);
        }
    }


    
}
