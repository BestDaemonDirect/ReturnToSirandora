package com.bestdaemon.returntosirandora.ui;

import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Interpolation;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.ui.*;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.badlogic.gdx.utils.Align;
import com.badlogic.gdx.utils.ObjectMap;
import com.badlogic.gdx.utils.Scaling;

import com.bestdaemon.returntosirandora.character.Character;
import com.bestdaemon.returntosirandora.character.CharacterContract;
import com.bestdaemon.returntosirandora.character.effects.Effect;
import com.bestdaemon.returntosirandora.ui.styles.StyleLabels;

public class EffectsPanel extends Table implements Character.CharacterListener {

    private static final float TEXT_WIDTH = 256;

    private static class Row {
        final Group wrapper;
        final Table table;
        final Label timer;

        Row(Group wrapper, Table table, Label timer) {
            this.wrapper = wrapper;
            this.table = table;
            this.timer = timer;
        }
    }

    private final TextureAtlas atlas;
    private final ObjectMap<Effect, Row> rows = new ObjectMap<>();
    private final VerticalGroup group = new VerticalGroup();

    public EffectsPanel(TextureAtlas atlas) {
        this.atlas = atlas;

        group.left();
        group.columnLeft();
        group.space(4);

        setFillParent(true);
        setTouchable(Touchable.disabled);
        top().left().padTop(84).padLeft(10);
        add(group).top().left();
    }

    public void clearEffects() {
        rows.clear();
        group.clearChildren();
    }

    public void onEffectAdded(CharacterContract character, Effect effect) {
        TextureRegion region = atlas.findRegion(effect.iconKey());
        if (region == null) region = atlas.findRegion("EffectUnnamed");

        Image iconBorder = new Image(atlas.findRegion("EffectBorder"));
        Image icon = new Image(new TextureRegionDrawable(region));
        iconBorder.setColor(1, 1, 1, 0.7f);
        icon.setColor(1, 1, 1, 0.7f);

        Label name = new Label(effect.fullName(), StyleLabels.font16);
        name.setAlignment(Align.left);
        name.setEllipsis(true);

        Label timer = new Label(buildTime(effect), StyleLabels.font16);
        timer.setAlignment(Align.left);

        Image textBackground = new Image(atlas.findRegion("EffectTable"));
        textBackground.setScaling(Scaling.stretch);
        textBackground.setColor(1, 1, 1, 0.7f);

        Table labelTable = new Table();
        labelTable.pad(0, 16, 0, 16);

        labelTable.left();
        labelTable.add(name).expandX().fillX().minWidth(0).prefWidth(0);
        labelTable.row();
        labelTable.add(timer).left().padTop(2);

        Stack iconStack = new Stack();
        iconStack.add(icon);
        iconStack.add(iconBorder);

        Stack textStack = new Stack();
        textStack.add(textBackground);
        textStack.add(labelTable);

        Table row = new Table();
        row.left();
        row.add(iconStack).size(64).padRight(6);
        row.add(textStack).size(TEXT_WIDTH, 64);
        row.pack();

        Group wrapper = new Group();
        wrapper.setSize(row.getWidth(), row.getHeight());
        wrapper.addActor(row);

        row.setPosition(-row.getWidth(), 0);
        wrapper.getColor().a = 0f;
        row.addAction(Actions.moveTo(0, 0, 0.3f, Interpolation.pow2Out));
        wrapper.addAction(Actions.fadeIn(0.3f));

        rows.put(effect, new Row(wrapper, row, timer));
        group.addActor(wrapper);
        group.invalidateHierarchy();
    }

    public void onEffectRemoved(CharacterContract character, Effect effect) {
        Row row = rows.remove(effect);
        if (row == null) return;

        row.table.clearActions();
        row.wrapper.clearActions();
        row.table.addAction(Actions.moveTo(-row.table.getWidth(), 0, 0.25f, Interpolation.pow2In));
        row.wrapper.addAction(Actions.sequence(Actions.fadeOut(0.25f), Actions.removeActor()));
    }

    public void onEffectUpdate(CharacterContract character, Effect effect, float deltaTime) {
        Row row = rows.get(effect);
        if (row != null) row.timer.setText(buildTime(effect));
    }

    private String buildTime(Effect effect) {
        return String.format("%.1f", Math.max(0, effect.timer()));
    }
}