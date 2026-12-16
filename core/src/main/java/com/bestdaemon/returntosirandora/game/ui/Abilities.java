package com.bestdaemon.returntosirandora.game.ui;

import com.badlogic.gdx.graphics.Color;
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
import com.bestdaemon.returntosirandora.ui.utils.FontManager;


public class Abilities extends Table {

    protected static final Color colorOver = new Color(0.8f, 0.8f, 0.8f, 1f);
    protected static final Color colorDisabled = new Color(0.4f, 0.4f, 0.4f, 1f);

    private static final float ICON_SIZE = 128f;

    private final TextureAtlas uiAtlas;
    private final Label.LabelStyle labelStyle;
    private final TextureRegion ablBorder;
    private final TextureRegion ablBlocked;

    private final Array<Slot> slots = new Array<>();

    private Character player;
    private AbilityManager manager;
    private int count;

    /** Один слот способности. Создаётся один раз и переиспользуется. */
    private class Slot {
        final int index;
        final Label label;
        final Button button;
        final Button.ButtonStyle style = new Button.ButtonStyle();
        final Image blocked;
        final Table root = new Table();

        Slot(int index) {
            this.index = index;

            label = new Label("", labelStyle);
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
                    if (manager != null && index < count
                            && !button.isDisabled() && manager.canApply(index)) {
                        manager.apply(index);
                    }
                }
            });

            Stack iconStack = new Stack();
            iconStack.add(button);
            iconStack.add(border);
            iconStack.add(blocked);

            root.add(iconStack).size(ICON_SIZE, ICON_SIZE);
            root.row();
            root.add(label).padTop(5);
        }

        void setIcon(TextureRegion icon) {
            TextureRegionDrawable up = new TextureRegionDrawable(icon);
            style.up = up;
            style.over = up.tint(colorOver);
            style.down = up;
            style.disabled = up.tint(colorDisabled);
            button.setStyle(style);
        }

        void resetState() {
            label.setText("");
            button.setDisabled(false);
            blocked.setVisible(false);
        }
    }

    public Abilities(TextureAtlas uiAtlas) {
        this.uiAtlas = uiAtlas;

        labelStyle = new Label.LabelStyle();
        labelStyle.font = FontManager.instance.getFont(FontManager.SIZE32);

        ablBorder = uiAtlas.findRegion("abilityBorder");
        ablBlocked = uiAtlas.findRegion("Blocked");
    }

    /** Подставить данные нового игрока, не пересоздавая слоты. */
    public void bind(Character player) {
        this.player = player;
        this.manager = player.abilityManager();
        this.count = manager.abilities().size;

        while (slots.size < count) {
            slots.add(new Slot(slots.size));
        }

        clearChildren(); // слоты не уничтожаются, просто снимаются с таблицы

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

    public void unbind() {
        player = null;
        manager = null;
        count = 0;
    }

    @Override
    public void act(float delta) {
        super.act(delta);
        if (manager == null) return;

        for (int i = 0; i < count; i++) {
            Slot slot = slots.get(i);
            Ability ability = manager.abilities().get(i);

            float timer = ability.coolDownTimer();
            if (timer > 0 && ability.isCoolDown()) {
                slot.label.setText(String.format("%.1f", timer));
            } else {
                slot.label.setText("");
            }

            boolean disabled = !ability.isWorking()
                    && (timer > 0 || isOtherWorking(i));

            slot.button.setDisabled(disabled);
            slot.blocked.setVisible(disabled);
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