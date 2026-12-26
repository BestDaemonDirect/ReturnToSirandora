
package com.bestdaemon.returntosirandora.ui;

import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.ui.*;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.badlogic.gdx.utils.Array;

import com.bestdaemon.returntosirandora.character.Character;
import com.bestdaemon.returntosirandora.character.ability.Ability;
import com.bestdaemon.returntosirandora.character.ability.AbilityManager;
import com.bestdaemon.returntosirandora.ui.styles.StyleLabels;
import com.bestdaemon.returntosirandora.ui.styles.StyleSizes;
import com.bestdaemon.returntosirandora.ui.styles.StyleColors;

public class Abilities extends Table {
    private final TextureAtlas uiAtlas;
    private final TextureRegion ablBorder;
    private final TextureRegion ablBlocked;

    private final Array<Slot> slots = new Array<>();

    private AbilityManager manager;
    private int count;

    private enum SlotState {
        READY,
        ACTIVE,
        COOLDOWN,
        LOCKED
    }

    private class Slot {

        final int index;
        final Label label;
        final Button button;
        final Button.ButtonStyle style = new Button.ButtonStyle();
        final Image blocked;
        final Table root = new Table();

        private SlotState currentState;

        Slot(int index) {
            this.index = index;

            label = new Label("", StyleLabels.font32);
            label.setTouchable(Touchable.disabled);

            Image border = new Image(ablBorder);
            border.setTouchable(Touchable.disabled);

            blocked = new Image(ablBlocked);
            blocked.setTouchable(Touchable.disabled);
            blocked.setVisible(false);


            button = new Button(style);

            button.addListener(new ClickListener() {
                @Override
                public void clicked(InputEvent event, float x, float y) {
                    if (manager == null || index >= count) return;
                    if (button.isDisabled()) return;
                    if (!manager.canApply(index)) return;

                    manager.apply(index);
                }
            });

            Stack iconStack = new Stack();
            iconStack.add(button);
            iconStack.add(border);
            iconStack.add(blocked);

            root.add(iconStack).size(StyleSizes.ICON_SIZE, StyleSizes.ICON_SIZE);
            root.row();
            root.add(label).padTop(5);
            root.setColor(1f, 1f, 1f, 0.75f);
        }

        void setState(SlotState state) {
            if (currentState == state) return;

            currentState = state;

            switch (state) {
                case READY:
                    button.setDisabled(false);
                    button.setColor(StyleColors.WHITE);
                    blocked.setVisible(false);
                    break;

                case ACTIVE:
                    button.setDisabled(true);
                    button.setColor(StyleColors.COLOR_ACTIVE);
                    blocked.setVisible(false);
                    break;

                case COOLDOWN:
                    button.setDisabled(true);
                    button.setColor(StyleColors.COLOR_DISABLED);
                    blocked.setVisible(false);
                    break;

                case LOCKED:
                    button.setDisabled(true);
                    button.setColor(StyleColors.COLOR_DISABLED);
                    blocked.setVisible(true);
                    break;
            }
        }

        void setIcon(TextureRegion icon) {
            TextureRegionDrawable up = new TextureRegionDrawable(icon);

            style.up = up;
            style.over = up.tint(StyleColors.COLOR_OVER);
            style.down = up;
            style.disabled = up;

            button.setStyle(style);
        }

        void resetState() {
            label.setText("");
            currentState = null;
            button.setColor(StyleColors.WHITE);
            setState(SlotState.READY);
        }
    }

    public Abilities(TextureAtlas uiAtlas) {
        this.uiAtlas = uiAtlas;

        ablBorder = uiAtlas.findRegion("abilityBorder");
        ablBlocked = uiAtlas.findRegion("Locked");
    }

    public void setPlayer(Character player) {
        if (player == null) {
            manager = null;
            count = 0;
            clearChildren();
            return;
        }

        manager = player.abilityManager();
        count = manager.abilities().size;

        while (slots.size < count) {
            slots.add(new Slot(slots.size));
        }

        clearChildren();

        for (int i = 0; i < count; i++) {
            Slot slot = slots.get(i);

            TextureRegion icon = uiAtlas.findRegion(player.description().getId() + "A" + i);

            if (icon == null) {
                icon = uiAtlas.findRegion("abilityUndefined");
            }

            slot.setIcon(icon);
            slot.resetState();

            add(slot.root).padLeft(i > 0 ? 20 : 0);
        }

        invalidateHierarchy();
    }

    @Override
    public void act(float delta) {
        super.act(delta);

        if (manager == null) return;

        for (int i = 0; i < count; i++) {
            Slot slot = slots.get(i);
            Ability ability = manager.abilities().get(i);

            float timer = ability.coolDownTimer();

            if (ability.isWorking()) {
                slot.setState(SlotState.ACTIVE);
            } else if (isOtherWorking(i)) {
                slot.setState(SlotState.LOCKED);
            } else if (timer > 0 && ability.isCoolDown()) {
                slot.setState(SlotState.COOLDOWN);
            } else {
                slot.setState(SlotState.READY);
            }

            if (timer > 0 && ability.isCoolDown()) {
                slot.label.setText(String.format("%.1f", timer));
            } else {
                slot.label.setText("");
            }
        }
    }

    private boolean isOtherWorking(int exceptIndex) {
        for (int i = 0; i < count; i++) {
            if (i == exceptIndex) continue;

            if (manager.abilities().get(i).isWorking()) {
                return true;
            }
        }

        return false;
    }
}
