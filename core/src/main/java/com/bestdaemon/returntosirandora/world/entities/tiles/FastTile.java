package com.bestdaemon.returntosirandora.world.entities.tiles;

import com.bestdaemon.returntosirandora.character.Character;

public class FastTile extends TileBlock{


    public FastTile(float x, float y, float w, float h){
        super(x, y, w, h, "fast");


    }


    @Override
    public void enter(Character player){
        player.getSpeedPercept().increase(0.5f);
        player.zIndex = 1;

    }

    @Override
    public void exit(Character player){
        player.getSpeedPercept().decrease(0.5f);
        player.zIndex = 0;

    }


}
