package com.bestdaemon.returntosirandora.character;


import com.bestdaemon.returntosirandora.descriptions.characters.CharacterDescription;
import com.bestdaemon.returntosirandora.world.World;

public class NpsCharacter extends Character{
    public NpsCharacter(CharacterDescription description, World world){
        super(description, world);
    }

    @Override
    protected void controlMovement(float deltaTime) {

    }
}
