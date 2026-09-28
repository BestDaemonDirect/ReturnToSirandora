package com.bestdaemon.returntosirandora.graphics.renderers;

import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.bestdaemon.returntosirandora.charactersLogic.Character;

public class CharacterRenderer {
    private final Sprite sprite;


    public CharacterRenderer(){
        sprite = new Sprite();

    }

    public void render(Character player, SpriteBatch batch, float deltaTime){

        TextureRegion frame = player.getFrame(deltaTime);
        if (frame == null) return;

        sprite.setRegion(frame);
        sprite.setSize(player.getRenderWidth(), player.getRenderHeight());
        sprite.setPosition(player.getPosition().x, player.getPosition().y);
        sprite.setFlip(player.isFlipX(), false);
        sprite.setAlpha(player.getAlpha());

        sprite.draw(batch);
    }
}
