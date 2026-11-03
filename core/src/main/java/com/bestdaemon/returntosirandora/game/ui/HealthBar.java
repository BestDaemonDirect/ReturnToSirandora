package com.bestdaemon.returntosirandora.game.ui;

import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.ProgressBar;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;

import com.bestdaemon.returntosirandora.character.Character;
import com.bestdaemon.returntosirandora.ui.ActActor;
import com.bestdaemon.returntosirandora.ui.utils.ActListener;
import com.bestdaemon.returntosirandora.ui.utils.FontManager;

public class HealthBar extends Group {
    protected static final float ANIMATION_DURATION = 0.5f;
    protected static final float SCALE = 3f;
    protected static final float HEIGHT = 45f;

    protected Character player;

    ProgressBar backgroundBar;
    ProgressBar mainBar;

    Label healthLabel;

    public HealthBar(Character player, TextureAtlas uiAtlas, ActActor actActor) {
        this.player = player;

        actActor.addActListener(new ActListener(){
            @Override
            public void onAct(float delta) {
                float health = player.getHealthSystem().health();
                float healthMax = player.getHealthSystem().healthMax();

                healthLabel.setText(health + "/" + healthMax);
            }
        });

        ProgressBar.ProgressBarStyle barStyle = new ProgressBar.ProgressBarStyle();
        ProgressBar.ProgressBarStyle backgroundBarStyle = new ProgressBar.ProgressBarStyle();

        Label.LabelStyle labelStyle = new Label.LabelStyle();
        labelStyle.font = FontManager.instance.getFont(FontManager.SIZE16);

        TextureRegion barRegion = uiAtlas.findRegion("HealthBar");
        TextureRegionDrawable backDrawable = new TextureRegionDrawable(barRegion);
        TextureRegionDrawable knobDrawable = new TextureRegionDrawable(uiAtlas.findRegion("KnobB"));
        TextureRegionDrawable knobAfterDrawable = new TextureRegionDrawable(uiAtlas.findRegion("KnobC"));
        TextureRegionDrawable knobBeforeDrawable = new TextureRegionDrawable(uiAtlas.findRegion("KnobA"));

        knobDrawable.setMinHeight(HEIGHT);
        knobAfterDrawable.setMinHeight(HEIGHT);
        knobBeforeDrawable.setMinHeight(HEIGHT);

        barStyle.background = backDrawable;

        backgroundBarStyle.background = backDrawable;
        backgroundBarStyle.knob = knobDrawable;
        backgroundBarStyle.knobAfter = knobAfterDrawable;
        backgroundBarStyle.knobBefore = knobBeforeDrawable;

        backgroundBar = new ProgressBar(
                0f, player.getHealthSystem().healthMax(),
                0.1f, false, backgroundBarStyle);

        backgroundBar.setValue(player.getHealthSystem().health());
        backgroundBar.setAnimateDuration(ANIMATION_DURATION);

        mainBar = new ProgressBar(0f, 0f, 0.1f, false, barStyle);

        healthLabel = new Label("", labelStyle);


        addActor(backgroundBar);
        addActor(mainBar);
        //addActor(healthLabel);

        setSize(176, 47);
        setScale(SCALE);

    }

    @Override
    public void act(float delta) {
        super.act(delta);

        float health = player.getHealthSystem().health();

        backgroundBar.setValue(health);
    }
}
