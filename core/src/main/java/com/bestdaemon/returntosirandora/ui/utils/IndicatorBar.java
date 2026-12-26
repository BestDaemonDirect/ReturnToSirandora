package com.bestdaemon.returntosirandora.ui.utils;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.scenes.scene2d.ui.Styleable;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.utils.Drawable;
import com.bestdaemon.returntosirandora.GameAssets;

public class IndicatorBar extends Table implements Styleable<IndicatorBar.IndicatorBarStyle> {

    private IndicatorBarStyle style;

    private final Sprite spriteBefore;
    private final Sprite spriteKnob;
    private final Sprite spriteAfter;

    private final Color tmpColor = new Color();

    private float min;
    private float max;
    private float value;

    public IndicatorBar(IndicatorBarStyle style){
        this(0, 100, 75, style);
    }

    public IndicatorBar(float min, float max, float value, IndicatorBarStyle style){
        this.style = style;

        this.min = min;
        this.max = max;
        this.value = value;

        spriteBefore = new Sprite(GameAssets.DEFAULT);
        spriteKnob   = new Sprite(GameAssets.DEFAULT);
        spriteAfter  = new Sprite(GameAssets.DEFAULT);

        applyColors();
    }

    private void applyColors() {
        spriteBefore.setColor(style.colorBefore);
        spriteKnob.setColor(style.colorKnob);
        spriteAfter.setColor(style.colorAfter);
    }

    @Override
    public void act(float delta) {
        super.act(delta);
    }


    @Override
    public void draw(Batch batch, float parentAlpha) {
        float pad = style.padding;
        float x = getX() + pad;
        float y = getY() + pad;
        float w = getWidth() - pad * 2f;
        float h = getHeight() - pad * 2f;

        float percent = (max > min) ? (value - min) / (max - min) : 0f;
        percent = MathUtils.clamp(percent, 0f, 1f);

        float knobW = style.knobWidth;
        float free = Math.max(0f, w - knobW);
        float beforeW = free * percent;
        float afterW = free - beforeW;

        if (style.colorBeforeLow != null) {
            tmpColor.set(style.colorBeforeLow).lerp(style.colorBefore, percent);
        } else {
            tmpColor.set(style.colorBefore);
        }

        spriteBefore.setColor(tmpColor);
        spriteKnob.setColor(style.colorKnob);
        spriteAfter.setColor(style.colorAfter);

        spriteBefore.setBounds(x, y, beforeW, h);
        spriteBefore.draw(batch, parentAlpha);

        spriteKnob.setBounds(x + beforeW, y, knobW, h);
        spriteKnob.draw(batch, parentAlpha);

        spriteAfter.setBounds(x + beforeW + knobW, y, afterW, h);
        spriteAfter.draw(batch, parentAlpha);


        if (style.progressBar != null) {
            style.progressBar.draw(batch, getX(), getY(), getWidth(), getHeight());
        }
    }


    public void setValue(float value) { this.value = MathUtils.clamp(value, min, max); }
    public float getValue() { return value; }

    public void setRange(float min, float max) {
        this.min = min;
        this.max = max;
        this.value = MathUtils.clamp(value, min, max);
    }


    @Override
    public IndicatorBarStyle getStyle() {
        return style;
    }

    @Override
    public void setStyle(IndicatorBarStyle style) {
        this.style = style;
        applyColors();
    }

    public static class IndicatorBarStyle{
        public Drawable progressBar;

        public Color colorBefore = new Color(1f, 1f, 1f, 1f);
        public Color colorBeforeLow = new Color(1f, 0, 0, 1f);

        public Color colorKnob = new Color(1, 1, 1, 1);
        public Color colorAfter = new Color(0.25f, 0.25f, 0.25f, 0.8f);

        public float knobWidth = 3f;
        public float padding = 2;

        public IndicatorBarStyle(){}


    }


}
