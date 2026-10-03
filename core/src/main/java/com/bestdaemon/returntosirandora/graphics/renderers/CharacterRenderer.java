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

        float width = player.getRenderWidth();
        float height = player.getRenderHeight();

        float x = player.getPosition().x - width / 4;

        sprite.setRegion(frame);

        sprite.setSize(width, height);
        sprite.setPosition(x, player.getPosition().y);

        sprite.setFlip(player.isFlipX(), false);
        sprite.setAlpha(player.getAlpha());

        sprite.draw(batch);
    }
}
