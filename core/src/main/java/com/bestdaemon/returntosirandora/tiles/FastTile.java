package com.bestdaemon.returntosirandora.tiles;

import com.bestdaemon.returntosirandora.charactersLogic.Character;

public class FastTile extends TileBlock{
    public FastTile(float x, float y, float w, float h){
        super(x, y, w, h);
    }


    @Override 
    public void enter(Character player){
        player.plusTileType("fastCount");

        if (player.getByTileType("fastCount") == 1){
            player.speedPercept.increase(0.5f);
        }
    }

    @Override
    public void exit(Character player){
        player.minusTileType("fastCount");

        if (player.getByTileType("fastCount") == 0){
            player.speedPercept.decrease(0.5f);
        }
    }
   
}
