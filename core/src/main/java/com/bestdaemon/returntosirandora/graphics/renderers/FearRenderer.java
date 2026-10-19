package com.bestdaemon.returntosirandora.graphics.renderers;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.graphics.glutils.FrameBuffer;
import com.badlogic.gdx.graphics.glutils.ShaderProgram;
import com.badlogic.gdx.utils.Disposable;
import com.bestdaemon.returntosirandora.character.Character;
import com.bestdaemon.returntosirandora.content.ContentPaths;
import com.bestdaemon.utils.DistanceUtils;

public class FearRenderer implements Disposable {

    private FrameBuffer frameBuffer;
    private TextureRegion fboRegion;

    private final ShaderProgram shaderProgram;
    private final SpriteBatch batch;

    private int width;
    private int height;

    private final Character player;
    private final Character killer;

    private float time;
    private float proximity = 0;

    public FearRenderer(Character player, Character killer){
        // Condition for shader
        this.player = player;
        this.killer = killer;

        // Resolution
        width = Gdx.graphics.getWidth();
        height = Gdx.graphics.getHeight();


        // Shader
        shaderProgram = new ShaderProgram(ContentPaths.BASIC_FEAR_VERT, ContentPaths.BASIC_FEAR_FRAG);

        batch = new SpriteBatch();
        batch.setShader(shaderProgram);

        frameBuffer = new FrameBuffer(Pixmap.Format.RGB888, width, height, false);

        fboRegion = new TextureRegion(frameBuffer.getColorBufferTexture());
        fboRegion.flip(false, true);

    }

    public void resize(int width, int height) {
        this.width = width;
        this.height = height;

        frameBuffer.dispose();

        frameBuffer = new FrameBuffer(Pixmap.Format.RGBA8888, width, height, false);

        fboRegion = new TextureRegion(frameBuffer.getColorBufferTexture());
        fboRegion.flip(false, true);

    }

    public void begin(){
        frameBuffer.begin();

        Gdx.gl20.glClearColor(0.7f, 0.7f, 0.7f, 1.0f);
        Gdx.gl20.glClear(GL20.GL_COLOR_BUFFER_BIT);
    }

    public void end(){
        frameBuffer.end();


    }



    public void render(float deltaTime){


        if (!player.isKiller()) {
            time += deltaTime;
            float distance = DistanceUtils.between(player.getPosition(), killer.getPosition());
            proximity = DistanceUtils.proximity(distance, killer.description.getChaseDistance());
        }

        batch.begin();

        shaderProgram.setUniformf("u_time", time);
        shaderProgram.setUniformf("u_proximity", proximity);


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
