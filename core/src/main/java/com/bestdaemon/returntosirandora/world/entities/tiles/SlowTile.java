package com.bestdaemon.returntosirandora.world.entities.tiles;

import com.bestdaemon.returntosirandora.character.Character;

public class SlowTile extends TileBlock{
    public SlowTile(float x, float y, float w, float h){
        super(x, y, w, h, "slow");
        
    }

    @Override
    public void enter(Character player){
        player.getSpeedSystem().getSpeedMod().decrease(0.5f);
        player.zIndex = 1;


    }

    @Override
    public void exit(Character player){
        player.getSpeedSystem().getSpeedMod().increase(0.5f);
        player.zIndex = 0;

    }


    
}
