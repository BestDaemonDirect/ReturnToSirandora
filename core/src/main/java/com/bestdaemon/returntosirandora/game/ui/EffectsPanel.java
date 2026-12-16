package com.bestdaemon.returntosirandora.game.ui;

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
import com.bestdaemon.returntosirandora.ui.utils.FontManager;

public class EffectsPanel extends Table implements Character.CharacterListener {

    private static class Row {
        final Group wrapper;
        final Table table;
        final Label label;

        Row(Group wrapper, Table table, Label label) {
            this.wrapper = wrapper;
            this.table = table;
            this.label = label;
        }
    }

    private final TextureAtlas atlas;
    private final Label.LabelStyle labelStyle;
    private final ObjectMap<Effect, Row> rows = new ObjectMap<>();
    private final VerticalGroup group = new VerticalGroup();

    public EffectsPanel(TextureAtlas atlas) {
        this.atlas = atlas;

        labelStyle = new Label.LabelStyle();
        labelStyle.font = FontManager.instance.getFont(12);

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

        Label label = new Label(buildText(effect), labelStyle);
        label.setAlignment(Align.left);
        label.setEllipsis(true);

        Image textBackground = new Image(atlas.findRegion("EffectTable"));
        textBackground.setScaling(Scaling.stretch);
        textBackground.setColor(1, 1, 1, 0.7f);

        Table labelTable = new Table();
        labelTable.add(label).width(256 - 24).padLeft(16).left();

        Stack iconStack = new Stack();
        iconStack.add(icon);
        iconStack.add(iconBorder);

        Stack textStack = new Stack();
        textStack.add(textBackground);
        textStack.add(labelTable);

        Table row = new Table();
        row.left();
        row.add(iconStack).size(64).padRight(6);
        row.add(textStack).size(256, 64);
        row.pack();

        Group wrapper = new Group();
        wrapper.setSize(row.getWidth(), row.getHeight());
        wrapper.addActor(row);

        row.setPosition(-row.getWidth(), 0);
        wrapper.getColor().a = 0f;
        row.addAction(Actions.moveTo(0, 0, 0.3f, Interpolation.pow2Out));
        wrapper.addAction(Actions.fadeIn(0.3f));

        rows.put(effect, new Row(wrapper, row, label));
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
        if (row != null) row.label.setText(buildText(effect));
    }

    private String buildText(Effect effect) {
        return String.format("%s: %.1f", effect.fullName(), effect.timer());
    }
}