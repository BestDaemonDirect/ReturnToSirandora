package com.bestdaemon.returntosirandora.ui;

import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.utils.Drawable;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.badlogic.gdx.utils.Scaling;

import com.bestdaemon.returntosirandora.character.Character;
import com.bestdaemon.returntosirandora.ui.styles.StyleColors;
import com.bestdaemon.returntosirandora.ui.utils.IndicatorBar;

public class PlayerBarsPanel extends Table {
    private static final float LOW_THRESHOLD = 0.35f;
    private static final float UI_SCALE = 1.2f;

    private Character player;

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
        staminaStyle.colorBefore = StyleColors.BLUE;
        staminaStyle.progressBar = new TextureRegionDrawable(atlas.findRegion("StaminaBar"));
        staminaStyle.padding = 4f * UI_SCALE;
        staminaStyle.knobWidth = 5f * UI_SCALE;


        IndicatorBar.IndicatorBarStyle healthStyle = new IndicatorBar.IndicatorBarStyle();
        healthStyle.colorBefore = StyleColors.GREEN;
        healthStyle.progressBar = new TextureRegionDrawable(atlas.findRegion("HealthBar"));
        healthStyle.padding = 4f * UI_SCALE;
        healthStyle.knobWidth = 5f * UI_SCALE;

        healthBar = new IndicatorBar(healthStyle);
        staminaBar = new IndicatorBar(staminaStyle);

        healthRow = new BarRow(healthBar, atlas.findRegion("ModHp"),
                atlas.findRegion("ModHpLow"), 420 * UI_SCALE, 32 * UI_SCALE);

        staminaRow = new BarRow(staminaBar, atlas.findRegion("ModStamina"),
                atlas.findRegion("ModStaminaLow"), 420 * UI_SCALE, 32 * UI_SCALE);

        Table column = new Table();
        column.add(healthRow).size(healthRow.getWidth(), healthRow.getHeight())
                .left().padBottom(16 * UI_SCALE).row();
        column.add(staminaRow).size(staminaRow.getWidth(), staminaRow.getHeight()).left();

        add(playerIcon).size(96 * UI_SCALE).padRight(16 * UI_SCALE).center();
        add(column);
        pack();
    }

    public void setPlayer(Character player){
        this.player = player;

        if (player == null){
            playerIcon.setDrawable(null);
            return;
        }

        TextureRegion region = atlas.findRegion(player.description().getId() + "UI");
        if (region == null) region = atlas.findRegion("UnnamedUI");
        playerIcon.setDrawable(new TextureRegionDrawable(region));

        healthBar.setRange(0, player.getHealthSystem().healthMax());
        staminaBar.setRange(0, player.getStaminaSystem().staminaMax());

        healthRow.setLow(false);
        staminaRow.setLow(false);

    }

    @Override
    public void act(float delta) {
        super.act(delta);

        if (player == null) return;

        float hp = player.getHealthSystem().health();
        float hpMax = player.getHealthSystem().healthMax();
        float st = player.getStaminaSystem().stamina();
        float stMax = player.getStaminaSystem().staminaMax();

        healthBar.setValue(hp);
        staminaBar.setValue(st);
        healthRow.setLow(hpMax > 0 && hp / hpMax <= LOW_THRESHOLD);
        staminaRow.setLow(stMax > 0 && st / stMax <= LOW_THRESHOLD);
    }


    private static class BarRow extends Group {
        private static final float ICON = 32f * UI_SCALE;
        private static final float GAP = 10f * UI_SCALE;
        private static final float SHAKE_POWER = 3f * UI_SCALE;

        final IndicatorBar bar;
        private final Image icon;
        private final Drawable normalDrawable;
        private final Drawable lowDrawable;
        private final float iconY;
        private boolean low;

        BarRow(IndicatorBar bar, TextureRegion normalRegion, TextureRegion lowRegion, float barW, float barH) {
            this.bar = bar;

            normalDrawable = new TextureRegionDrawable(normalRegion);
            lowDrawable = lowRegion != null ? new TextureRegionDrawable(lowRegion) : normalDrawable;
            icon = new Image(normalDrawable);

            float h = Math.max(barH, ICON);
            setSize(ICON + GAP + barW, h);

            iconY = (h - ICON) / 2f;
            icon.setSize(ICON, ICON);
            icon.setPosition(0, iconY);

            bar.setSize(barW, barH);
            bar.setPosition(ICON + GAP, (h - barH) / 2f);

            addActor(icon);
            addActor(bar);
        }

        void setLow(boolean low) {
            if (this.low == low) return;
            this.low = low;
            icon.setDrawable(low ? lowDrawable : normalDrawable);
            if (!low) icon.setPosition(0, iconY);
        }

        @Override
        public void act(float delta) {
            super.act(delta);
            if (low) {
                icon.setPosition(MathUtils.random(-SHAKE_POWER, SHAKE_POWER),
                        iconY + MathUtils.random(-SHAKE_POWER, SHAKE_POWER));
            }
        }
    }

}