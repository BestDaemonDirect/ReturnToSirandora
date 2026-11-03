package com.bestdaemon.returntosirandora.game.ui;

import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.ProgressBar;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;

import com.bestdaemon.returntosirandora.character.Character;

public class StaminaBar extends Group {
    protected static final float ANIMATION_DURATION = 0.01f;
    protected static final float SCALE = 3f;

    protected Character player;

    ProgressBar backgroundBar;
    ProgressBar mainBar;

    Label staminaInfo;

    public StaminaBar(Character player, TextureAtlas uiAtlas){
        this.player = player;

        ProgressBar.ProgressBarStyle barStyle = new ProgressBar.ProgressBarStyle();
        ProgressBar.ProgressBarStyle backgroundBarStyle = new ProgressBar.ProgressBarStyle();

        TextureRegion barRegion = uiAtlas.findRegion("StaminaBar");
        TextureRegionDrawable backDrawable = new TextureRegionDrawable(barRegion);
        TextureRegionDrawable knobDrawable = new TextureRegionDrawable(uiAtlas.findRegion("KnobB"));
        TextureRegionDrawable knobAfterDrawable = new TextureRegionDrawable(uiAtlas.findRegion("KnobC"));
        TextureRegionDrawable knobBeforeDrawable = new TextureRegionDrawable(uiAtlas.findRegion("KnobD"));

        barStyle.background = backDrawable;

        backgroundBarStyle.background = backDrawable;
        backgroundBarStyle.knob = knobDrawable;
        backgroundBarStyle.knobAfter = knobAfterDrawable;
        backgroundBarStyle.knobBefore = knobBeforeDrawable;

        backgroundBar = new ProgressBar(
                0f, player.getStaminaSystem().staminaMax(),
                0.1f, false, backgroundBarStyle);

        backgroundBar.setValue(player.getStaminaSystem().stamina());
        backgroundBar.setAnimateDuration(ANIMATION_DURATION);

        mainBar = new ProgressBar(0f, 0f, 0.1f, false, barStyle);

        addActor(backgroundBar);
        addActor(mainBar);

        setSize(156, 10);
        setScale(SCALE);

    }

    @Override
    public void act(float delta) {
        super.act(delta);

        float stamina = player.getStaminaSystem().stamina();

        backgroundBar.setValue(stamina);
    }
}
