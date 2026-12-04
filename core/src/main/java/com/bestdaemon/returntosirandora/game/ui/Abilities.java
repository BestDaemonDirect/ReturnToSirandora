package com.bestdaemon.returntosirandora.game.ui;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.ui.*;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;

import com.bestdaemon.returntosirandora.character.Character;
import com.bestdaemon.returntosirandora.character.ability.Ability;
import com.bestdaemon.returntosirandora.character.ability.AbilityManager;
import com.bestdaemon.returntosirandora.ui.utils.FontManager;


public class Abilities extends Table {

    protected static final Color colorOver = new Color(0.8f, 0.8f, 0.8f, 1f);
    protected static final Color colorDisabled = new Color(0.4f, 0.4f, 0.4f, 1f);

    private static final float ICON_SIZE = 128f;

    protected final Character player;
    protected final AbilityManager manager;

    private final int count;
    private final Label[] labels;
    private final Button[] buttons;
    private final Image[] blocked;


    public Abilities(Character player, TextureAtlas uiAtlas) {
        this.player = player;
        this.manager = player.abilityManager();

        this.count = manager.abilities().size;
        this.labels = new Label[count];
        this.buttons = new Button[count];
        this.blocked = new Image[count];

        Label.LabelStyle labelStyle = new Label.LabelStyle();
        labelStyle.font = FontManager.instance.getFont(FontManager.SIZE32);

        TextureRegion ablBorder = uiAtlas.findRegion("abilityBorder");
        TextureRegion ablBlocked = uiAtlas.findRegion("Blocked");

        for (int i = 0; i < count; i++) {
            final int index = i;

            TextureRegion icon = uiAtlas.findRegion(player.description().getId() + "A" + i);
            if (icon == null) {
                icon = uiAtlas.findRegion("abilityUndefined");
            }

            TextureRegionDrawable up = new TextureRegionDrawable(icon);

            Button.ButtonStyle style = new Button.ButtonStyle();
            style.up = up;
            style.over = up.tint(colorOver);
            style.down = up;
            style.disabled = up.tint(colorDisabled);

            labels[i] = new Label("", labelStyle);
            labels[i].setTouchable(Touchable.disabled);

            Image border = new Image(ablBorder);
            border.setTouchable(Touchable.disabled);

            blocked[i] = new Image(ablBlocked);
            blocked[i].setTouchable(Touchable.disabled);
            blocked[i].setVisible(false);

            buttons[i] = new Button(style);
            buttons[i].addListener(new ClickListener() {
                @Override
                public void clicked(InputEvent event, float x, float y) {
                    if (!buttons[index].isDisabled() && manager.canApply(index)) {
                        manager.apply(index);
                    }
                }
            });

            Stack iconStack = new Stack();
            iconStack.add(buttons[i]);
            iconStack.add(border);
            iconStack.add(blocked[i]);

            Table root = new Table();
            root.add(iconStack).size(ICON_SIZE, ICON_SIZE);
            root.row();
            root.add(labels[i]).padTop(5);

            add(root).padLeft(i > 0 ? 20 : 0);
        }
    }

    @Override
    public void act(float delta) {
        super.act(delta);

        for (int i = 0; i < count; i++) {
            Ability ability = manager.abilities().get(i);

            float timer = ability.coolDownTimer();
            if (timer > 0 && ability.isCoolDown()) {
                labels[i].setText(String.format("%.1f", timer));
            } else {
                labels[i].setText("");
            }

            boolean disabled = !ability.isWorking()
                    && (timer > 0 || isOtherWorking(i));

            buttons[i].setDisabled(disabled);
            blocked[i].setVisible(disabled);
        }
    }

    private boolean isOtherWorking(int exceptIndex) {
        for (int i = 0; i < count; i++) {
            if (i != exceptIndex && manager.abilities().get(i).isWorking()) {
                return true;
            }
        }
        return false;
    }
}