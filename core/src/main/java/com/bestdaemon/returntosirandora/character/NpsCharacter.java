package com.bestdaemon.returntosirandora.character;

import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.bestdaemon.returntosirandora.descriptions.characters.CharacterDescription;
import com.bestdaemon.returntosirandora.world.World;

public class NpsCharacter extends Character{
    public NpsCharacter(CharacterDescription description, World world, TextureAtlas spriteSheet){
        super(description, world, spriteSheet);
    }

    @Override
    protected void controlMoving(float deltaTime) {

    }
}
