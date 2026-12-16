package com.bestdaemon.returntosirandora.game.ui;

import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.utils.Drawable;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.bestdaemon.returntosirandora.ui.IndicatorBar;

class BarRow extends Group {
    private static final float ICON = 32f;
    private static final float GAP = 10f;
    private static final float SHAKE_POWER = 3f;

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