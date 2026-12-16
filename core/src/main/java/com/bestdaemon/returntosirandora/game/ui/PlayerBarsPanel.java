package com.bestdaemon.returntosirandora.game.ui;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.badlogic.gdx.utils.Scaling;

import com.bestdaemon.returntosirandora.character.Character;
import com.bestdaemon.returntosirandora.ui.IndicatorBar;

public class PlayerBarsPanel extends Table {
    private static final float LOW_THRESHOLD = 0.35f;

    private final TextureAtlas atlas;
    private final Image playerIcon = new Image();
    private final IndicatorBar healthBar;
    private final IndicatorBar staminaBar;
    private final BarRow healthRow;
    private final BarRow staminaRow;

    public PlayerBarsPanel(TextureAtlas atlas) {
        this.atlas = atlas;
        playerIcon.setScaling(Scaling.fit);

        IndicatorBar.IndicatorBarStyle staminaStyle = new IndicatorBar.IndicatorBarStyle();
        staminaStyle.progressBar = new TextureRegionDrawable(atlas.findRegion("StaminaBar"));
        staminaStyle.padding = 4f;
        staminaStyle.knobWidth = 5f;

        IndicatorBar.IndicatorBarStyle healthStyle = new IndicatorBar.IndicatorBarStyle();
        healthStyle.colorBefore = Color.GREEN;
        healthStyle.progressBar = new TextureRegionDrawable(atlas.findRegion("HealthBar"));
        healthStyle.padding = 4f;
        healthStyle.knobWidth = 5f;

        healthBar = new IndicatorBar(healthStyle);
        staminaBar = new IndicatorBar(staminaStyle);

        healthRow = new BarRow(healthBar, atlas.findRegion("ModHp"), atlas.findRegion("ModHpLow"), 420, 32);
        staminaRow = new BarRow(staminaBar, atlas.findRegion("ModStamina"), atlas.findRegion("ModStaminaLow"), 420, 32);

        Table column = new Table();
        column.add(healthRow).size(healthRow.getWidth(), healthRow.getHeight()).left().padBottom(16).row();
        column.add(staminaRow).size(staminaRow.getWidth(), staminaRow.getHeight()).left();

        add(playerIcon).size(96, 96).padRight(16).center();
        add(column);
        pack();
    }

    public void bind(Character player) {
        TextureRegion region = atlas.findRegion(player.description().getId() + "UI");
        if (region == null) region = atlas.findRegion("UnnamedUI");
        playerIcon.setDrawable(new TextureRegionDrawable(region));

        healthBar.setRange(0, player.getHealthSystem().healthMax());
        staminaBar.setRange(0, player.getStaminaSystem().staminaMax());
        update(player);
        healthRow.setLow(false);
        staminaRow.setLow(false);
    }

    public void update(Character player) {
        float hp = player.getHealthSystem().health();
        float hpMax = player.getHealthSystem().healthMax();
        float st = player.getStaminaSystem().stamina();
        float stMax = player.getStaminaSystem().staminaMax();

        healthBar.setValue(hp);
        staminaBar.setValue(st);
        healthRow.setLow(hpMax > 0 && hp / hpMax <= LOW_THRESHOLD);
        staminaRow.setLow(stMax > 0 && st / stMax <= LOW_THRESHOLD);
    }
}