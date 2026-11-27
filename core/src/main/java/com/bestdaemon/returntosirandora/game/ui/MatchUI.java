package com.bestdaemon.returntosirandora.game.ui;


import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Interpolation;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.ui.*;

import com.badlogic.gdx.scenes.scene2d.utils.Drawable;
import com.badlogic.gdx.scenes.scene2d.utils.Layout;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.badlogic.gdx.utils.Align;
import com.badlogic.gdx.utils.ObjectMap;
import com.badlogic.gdx.utils.Scaling;

import com.bestdaemon.returntosirandora.GameAssets;
import com.bestdaemon.returntosirandora.character.Character;
import com.bestdaemon.returntosirandora.character.CharacterContract;
import com.bestdaemon.returntosirandora.character.effects.Effect;
import com.bestdaemon.returntosirandora.game.gamemode.GameMode;
import com.bestdaemon.returntosirandora.game.match.Match;
import com.bestdaemon.returntosirandora.ui.IndicatorBar;
import com.bestdaemon.returntosirandora.ui.Joystick;
import com.bestdaemon.returntosirandora.ui.utils.FontManager;

public class MatchUI {

    Match match;
    OrthographicCamera camera;

    // Effects
    private final ObjectMap<Effect, EffectRow> effectRows = new ObjectMap<>();
    private final VerticalGroup effectsGroup = new VerticalGroup();

    private static class EffectRow {
        final Group wrapper;
        final Table table;
        final Label label;

        EffectRow(Group wrapper, Table table, Label label) {
            this.wrapper = wrapper;
            this.table = table;
            this.label = label;
        }
    }

    // Bars
    private static final float LOW_THRESHOLD = 0.35f;
    private static final float SHAKE_POWER = 3f;

    private static class BarRow extends Group {
        private static final float ICON = 32f;
        private static final float GAP = 10f;

        final IndicatorBar bar;
        final Image icon;
        private final Drawable normalDrawable;
        private final Drawable lowDrawable;
        private final float iconX, iconY;
        private boolean low;

        BarRow(IndicatorBar bar, TextureRegion normalRegion, TextureRegion lowRegion, float barW, float barH) {
            this.bar = bar;

            normalDrawable = new TextureRegionDrawable(normalRegion);
            lowDrawable = lowRegion != null ? new TextureRegionDrawable(lowRegion) : normalDrawable;

            icon = new Image(normalDrawable);

            float h = Math.max(barH, ICON);
            setSize(ICON + GAP + barW, h);

            iconX = 0;
            iconY = (h - ICON) / 2f;

            icon.setSize(ICON, ICON);
            icon.setPosition(iconX, iconY);

            bar.setSize(barW, barH);
            bar.setPosition(ICON + GAP, (h - barH) / 2f);

            addActor(icon);
            addActor(bar);
        }

        void setLow(boolean low) {
            if (this.low == low) return;
            this.low = low;

            icon.setDrawable(low ? lowDrawable : normalDrawable);

            if (!low) {
                icon.setPosition(iconX, iconY);
            }
        }

        @Override
        public void act(float delta) {
            super.act(delta);
            if (low) {
                icon.setPosition(iconX + MathUtils.random(-SHAKE_POWER, SHAKE_POWER),
                        iconY + MathUtils.random(-SHAKE_POWER, SHAKE_POWER));
            }
        }
    }

    // Intro animation
    private final BarRow healthRow;
    private final BarRow staminaRow;

    private final Actor timerSlide;
    private final Actor barsSlide;
    private final Actor abilitiesSlide;
    private Actor joystickSlide;

    private static final float INTRO_TIME = 0.5f;
    private static final float ACTOR_DELAY = 0.05f;

    private Group slideWrap(Actor actor, float w, float h, float offsetY) {
        actor.setSize(w, h);
        if (actor instanceof Layout) ((Layout) actor).validate();

        Group wrapper = new Group();
        wrapper.setSize(w, h);
        wrapper.addActor(actor);

        actor.setPosition(0, offsetY);
        actor.getColor().a = 0f;
        return wrapper;
    }

    private void playSlideIn(Actor actor) {
        actor.clearActions();
        actor.addAction(Actions.delay(ACTOR_DELAY, Actions.parallel(
                Actions.moveTo(0, 0, INTRO_TIME, Interpolation.pow2Out),
                Actions.fadeIn(INTRO_TIME))));
    }

    public MatchUI(Match match, Stage stage, OrthographicCamera camera){
        this.match = match;
        this.camera = camera;

        Character player = (Character) match.getPlayers().getPlayer();

        TextureAtlas uiAtlas = GameAssets.instance.getAtlas("ui");

        // Label styles
        Label.LabelStyle labelStyle16 = new Label.LabelStyle();
        labelStyle16.font = FontManager.instance.getFont(12);

        Label.LabelStyle labelStyle32 = new Label.LabelStyle();
        labelStyle32.font = FontManager.instance.getFont(FontManager.SIZE32);


        // Player Hud
        TextureRegion playerIconRegion = uiAtlas.findRegion(player.description().iconId());
        if (playerIconRegion == null){
            playerIconRegion = uiAtlas.findRegion("UnnamedUI");
        }

        Image playerIconImage = new Image(playerIconRegion);

        // Joystick
        Joystick joystick = null;
        if (player.isProtector() || player.isKiller()) {
            Joystick.JoystickStyle joystickStyle = new Joystick.JoystickStyle();
            joystickStyle.background = new TextureRegionDrawable(uiAtlas.findRegion("JoystickBackground"));
            joystickStyle.backgroundAlpha = 0.5f;
            joystickStyle.knob = new TextureRegionDrawable(uiAtlas.findRegion("Knob2"));

            joystick = new Joystick(joystickStyle);
        }

        // Bars
        IndicatorBar.IndicatorBarStyle staminaBarStyle = new IndicatorBar.IndicatorBarStyle();
        staminaBarStyle.progressBar = new TextureRegionDrawable(uiAtlas.findRegion("StaminaBar"));
        staminaBarStyle.padding = 4f;
        staminaBarStyle.knobWidth = 5f;

        IndicatorBar.IndicatorBarStyle healthBarStyle = new IndicatorBar.IndicatorBarStyle();
        healthBarStyle.colorBefore = Color.GREEN;
        healthBarStyle.progressBar = new TextureRegionDrawable(uiAtlas.findRegion("HealthBar"));
        healthBarStyle.padding = 4f;
        healthBarStyle.knobWidth = 5f;

        IndicatorBar staminaBar = new IndicatorBar(staminaBarStyle);
        staminaBar.setRange(0, player.getStaminaSystem().staminaMax());
        staminaBar.setValue(player.getStaminaSystem().stamina());

        IndicatorBar healthBar = new IndicatorBar(healthBarStyle);
        healthBar.setRange(0, player.getHealthSystem().healthMax());
        healthBar.setValue(player.getHealthSystem().health());

        healthRow = new BarRow(healthBar,
                uiAtlas.findRegion("ModHp"), uiAtlas.findRegion("ModHpLow"), 420, 32);

        staminaRow = new BarRow(staminaBar,
                uiAtlas.findRegion("ModStamina"), uiAtlas.findRegion("ModStaminaLow"), 420, 32);

        // Abilities
        Abilities abilities = new Abilities(player, uiAtlas);

        // Timer Hud
        Label timerLabel = new Label("", labelStyle32);



        // GameMode listener
        match.getGameMode().addListener(new GameMode.GameModeListener(){
            @Override
            public void onBegin(GameMode gameMode) {
                if (timerSlide != null)     playSlideIn(timerSlide);
                if (barsSlide != null)      playSlideIn(barsSlide);
                if (abilitiesSlide != null) playSlideIn(abilitiesSlide);
                if (joystickSlide != null)  playSlideIn(joystickSlide);
            }

            @Override
            public void onUpdate(GameMode gameMode, float deltaTime) {
                timerLabel.setText(gameMode.getFormattedTime());

                float hp = player.getHealthSystem().health();
                float hpMax = player.getHealthSystem().healthMax();
                float st = player.getStaminaSystem().stamina();
                float stMax = player.getStaminaSystem().staminaMax();

                healthBar.setValue(hp);
                staminaBar.setValue(st);

                healthRow.setLow(hpMax > 0 && hp / hpMax <= LOW_THRESHOLD);
                staminaRow.setLow(stMax > 0 && st / stMax <= LOW_THRESHOLD);
            }
        });

        // Effects
        effectsGroup.left();
        effectsGroup.columnLeft();
        effectsGroup.space(4);

        player.addListener(new Character.CharacterListener(){
            @Override
            public void onEffectAdded(CharacterContract character, Effect effect) {
                TextureRegion region = uiAtlas.findRegion(effect.iconKey());
                if (region == null){
                    region = uiAtlas.findRegion("EffectUnnamed");
                }

                Image iconBorder = new Image(uiAtlas.findRegion("EffectBorder"));
                Image icon = new Image(new TextureRegionDrawable(region));

                iconBorder.setColor(1, 1, 1, 0.7f);
                icon.setColor(1, 1, 1, 0.7f);

                Label label = new Label(buildEffectText(effect), labelStyle16);
                label.setAlignment(Align.left);
                label.setEllipsis(true);

                Image textBackground = new Image(uiAtlas.findRegion("EffectTable"));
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

                //
                Group wrapper = new Group();
                wrapper.setSize(row.getWidth(), row.getHeight());
                wrapper.addActor(row);

                //
                row.setPosition(-row.getWidth(), 0);
                wrapper.getColor().a = 0f;

                //
                row.addAction(Actions.moveTo(0, 0, 0.3f, Interpolation.pow2Out));
                wrapper.addAction(Actions.fadeIn(0.3f));

                effectRows.put(effect, new EffectRow(wrapper, row, label));
                effectsGroup.addActor(wrapper);
                effectsGroup.invalidateHierarchy();
            }

            @Override
            public void onEffectRemoved(CharacterContract character, Effect effect) {
                EffectRow row = effectRows.remove(effect);
                if (row == null) return;

                row.table.clearActions();
                row.wrapper.clearActions();

                row.table.addAction(Actions.moveTo(-row.table.getWidth(), 0, 0.25f, Interpolation.pow2In));
                row.wrapper.addAction(Actions.sequence(Actions.fadeOut(0.25f), Actions.removeActor()));
            }

            @Override
            public void onEffectUpdate(CharacterContract character, Effect effect, float deltaTime) {
                EffectRow row = effectRows.get(effect);
                if (row != null) {
                    row.label.setText(buildEffectText(effect));
                }
            }
        });




        // Timer
        Container<Table> timerContainer = new Container<>();
        Table timerContent = new Table();
        timerContent.add(timerLabel).top();
        timerContainer.setActor(timerContent);
        timerContainer.setBackground(new TextureRegionDrawable(uiAtlas.findRegion("TimerBackground")));
        timerContainer.fill();

        // Bars
        Table barsColumn = new Table();
        barsColumn.add(healthRow).size(healthRow.getWidth(), healthRow.getHeight()).left().padBottom(16).row();
        barsColumn.add(staminaRow).size(staminaRow.getWidth(), staminaRow.getHeight()).left();

        Table barsRoot = new Table();
        barsRoot.add(playerIconImage).size(96, 96).padRight(16).center();
        barsRoot.add(barsColumn);
        barsRoot.pack();

        // Abilities
        abilities.pack();

        // Обёртки (стартовые позиции за экраном)
        Group timerWrap = slideWrap(timerContainer, 192, 64, 150);
        Group barsWrap = slideWrap(barsRoot, barsRoot.getWidth(), barsRoot.getHeight(), -250);
        Group abilitiesWrap = slideWrap(abilities, abilities.getWidth(), abilities.getHeight(), -250);

        timerSlide = timerContainer;
        barsSlide = barsRoot;
        abilitiesSlide = abilities;

        Group joystickWrap = null;
        if (joystick != null) {
            joystickWrap = slideWrap(joystick, 256, 256, -350);
            joystickSlide = joystick;
        }

        Table root = new Table();
        root.setFillParent(true);

        root.add(timerWrap).size(192, 64).colspan(5).top().center().padTop(10).row();
        root.add().colspan(5).expand().row();

        root.add(barsWrap).size(barsRoot.getWidth(), barsRoot.getHeight()).left().bottom().padLeft(60).padBottom(70);
        root.add().expandX();
        root.add(abilitiesWrap).size(abilities.getWidth(), abilities.getHeight()).bottom().padBottom(30);
        root.add().expandX();

        if (joystickWrap != null) {
            root.add(joystickWrap).size(256).bottom();
        }

        Table effectsLayer = new Table();
        effectsLayer.setFillParent(true);
        effectsLayer.setTouchable(Touchable.disabled);
        effectsLayer.top().left().padTop(84).padLeft(10);
        effectsLayer.add(effectsGroup).top().left();

        stage.addActor(root);
        stage.addActor(effectsLayer);
    }

    private String buildEffectText(Effect effect) {
        return String.format("%s: %.1f", effect.fullName(), effect.timer());
    }



}
