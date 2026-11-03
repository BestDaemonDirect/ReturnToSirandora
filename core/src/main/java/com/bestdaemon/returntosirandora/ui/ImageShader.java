package com.bestdaemon.returntosirandora.ui;

import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.glutils.ShaderProgram;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.utils.Drawable;

public class ImageShader extends Image {
    protected ShaderProgram shader;
    protected ShaderProgram oldShader;

    public ImageShader(Drawable drawable, ShaderProgram shader){
        super(drawable);

        this.shader = shader;
    }

    @Override
    public void draw(Batch batch, float parentAlpha) {
        oldShader = batch.getShader();

        batch.setShader(shader);

        shader.setUniformf("u_sourceColor", 0.0745f,  0.0000f, 0.6078f);
        shader.setUniformf("u_targetColor", 0.3490f, 0.5843f, 0.7176f);

        super.draw(batch, parentAlpha);

        batch.setShader(oldShader);
    }
}
