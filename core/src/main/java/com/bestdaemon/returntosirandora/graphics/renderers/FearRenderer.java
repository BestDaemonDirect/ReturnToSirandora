package com.bestdaemon.returntosirandora.graphics.renderers;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.FrameBuffer;

public class FearRenderer {
    private final FrameBuffer frameBuffer;

    public FearRenderer(){
        frameBuffer = new FrameBuffer(Pixmap.Format.RGB888, 1280, 720, false);
    }



    public void render(SpriteBatch batch, float deltaTime){
        batch.draw(frameBuffer.getColorBufferTexture(), 0, 0, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
    }



}
