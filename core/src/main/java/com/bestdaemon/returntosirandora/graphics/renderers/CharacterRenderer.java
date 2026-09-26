package com.bestdaemon.returntosirandora.graphics.renderers;

import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.bestdaemon.returntosirandora.charactersLogic.Character;

public class CharacterRenderer {
    private final Sprite sprite;


    public CharacterRenderer(){
        sprite = new Sprite();
        sprite.setSize(64, 96);
    }

    public void render(Character player, SpriteBatch batch, float deltaTime){

        TextureRegion frame = player.getFrame(deltaTime);
        if (frame != null){
            sprite.setRegion(frame);
        }

        sprite.setPosition(player.getPosition().x, player.getPosition().y);
        sprite.setFlip(player.isFlipX(), false);
        sprite.setAlpha(player.getAlpha());

        sprite.draw(batch);
    }
}
