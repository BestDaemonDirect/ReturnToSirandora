package com.bestdaemon.returntosirandora.ui;

import com.badlogic.gdx.graphics.g2d.NinePatch;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.scenes.scene2d.utils.Drawable;
import com.badlogic.gdx.scenes.scene2d.utils.NinePatchDrawable;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;

public class UIThemes{
    public Drawable DEFAULT_BUTTON;
    public Drawable DEFAULT_BUTTON_OVER;
    public Drawable DEFAULT_BUTTON_DOWN;

    public Drawable CHECK_ON;
    public Drawable CHECK_OFF;

    public Drawable SLIDER_H;
    public Drawable KNOB;

    public UIThemes(TextureAtlas ui){
        CHECK_ON = drawable(ui.findRegion("uiCheckOn"));
        CHECK_OFF = drawable(ui.findRegion("uiCheckOff"));

        SLIDER_H = drawable(ui.findRegion("uiSliderH"));
        KNOB = drawable(ui.findRegion("uiKnob"));


        DEFAULT_BUTTON = drawable(ui.findRegion("uiButton"));
        DEFAULT_BUTTON_OVER = drawable(ui.findRegion("uiButtonOver"));
        DEFAULT_BUTTON_DOWN = drawable(ui.findRegion("uiButtonDown"));
    }

    private Drawable drawable9p(TextureRegion region, int left, int right, int top, int bottom){
         NinePatch patch = new NinePatch(region, left, right, top, bottom);

        return new NinePatchDrawable(patch);
    }

    private Drawable drawable(TextureRegion region){
        return new TextureRegionDrawable(region);
    }
}