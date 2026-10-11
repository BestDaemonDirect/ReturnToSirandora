package com.bestdaemon.returntosirandora.world.entities.tiles;

import com.bestdaemon.returntosirandora.charactersLogic.Character;

public class FastTile extends TileBlock{
    public FastTile(float x, float y, float w, float h){
        super(x, y, w, h);
    }


    @Override 
    public void enter(Character player){
        if (player.plusTileType("fastCount") == 1){
            player.speedPercept.increase(0.5f);
        }
    }

    @Override
    public void exit(Character player){
        if (player.minusTileType("fastCount") == 0){
            player.speedPercept.decrease(0.5f);
        }
    }
   
}
