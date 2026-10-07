package com.bestdaemon.returntosirandora.graphics.renderers;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.graphics.glutils.FrameBuffer;
import com.badlogic.gdx.graphics.glutils.GLFrameBuffer.FrameBufferBuilder;
import com.badlogic.gdx.graphics.glutils.ShaderProgram;
import com.badlogic.gdx.utils.Disposable;
import com.bestdaemon.returntosirandora.charactersLogic.Character;
import com.bestdaemon.returntosirandora.content.ContentPaths;
import com.bestdaemon.utils.DistanceUtils;

public class FearRenderer implements Disposable {
    private FrameBuffer frameBuffer;
    private ShaderProgram shaderProgram;

    private SpriteBatch batch;


    private final int width;
    private final int height;

    private Character player;
    private Character killer;

    private float time;
    private float proximity = 0;

    public FearRenderer(Character player, Character killer){

        // Resolution
        width = Gdx.graphics.getWidth();
        height = Gdx.graphics.getHeight();


        this.player = player;
        this.killer = killer;


        // Shader
        shaderProgram = new ShaderProgram(ContentPaths.BASIC_FEAR_VERT, ContentPaths.BASIC_FEAR_FRAG);

        batch = new SpriteBatch();
        batch.setShader(shaderProgram);

        FrameBufferBuilder fboBuilder = new FrameBufferBuilder((int)(width * 1.8), (int)(height * 1.8));
        fboBuilder.addBasicColorTextureAttachment(Pixmap.Format.RGBA8888);

        frameBuffer = fboBuilder.build();


    }

    public void begin(){
        frameBuffer.begin();
    }

    public void end(){
        frameBuffer.end();
    }


    public void render(float deltaTime){


        if (!player.isKiller()) {
            time += deltaTime;
            float distance = DistanceUtils.between(player.getPosition(), killer.getPosition());
            proximity = DistanceUtils.proximity(distance, Character.CHASE_DISTANCE);
        }

        batch.begin();

        shaderProgram.setUniformf("u_time", time);
        shaderProgram.setUniformf("u_proximity", proximity);

        TextureRegion fboRegion = new TextureRegion(frameBuffer.getColorBufferTexture());
        fboRegion.flip(false, true);

        batch.draw(fboRegion, 0, 0, width, height);

        batch.end();
    }

    @Override
    public void dispose() {
        batch.dispose();
        frameBuffer.dispose();
        shaderProgram.dispose();
    }
}
