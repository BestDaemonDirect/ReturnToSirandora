package com.bestdaemon.returntosirandora.ui;

import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.ui.Cell;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.badlogic.gdx.scenes.scene2d.Group;

import com.bestdaemon.returntosirandora.GameAssets;
import com.bestdaemon.returntosirandora.character.Character;
import com.bestdaemon.returntosirandora.game.gamemode.GameMode;
import com.bestdaemon.returntosirandora.game.match.Match;
import com.bestdaemon.returntosirandora.game.match.MatchPlayers;
import com.bestdaemon.returntosirandora.ui.styles.StyleButtons;
import com.bestdaemon.returntosirandora.ui.styles.StyleSizes;
import com.bestdaemon.returntosirandora.ui.utils.Joystick;
import com.bestdaemon.returntosirandora.ui.utils.SlidePanel;

public class Hud {

    private Match match;
    private MatchPlayers.MatchPlayer matchPlayer;

    private final TextButton exitButton;
    private final TimerPanel timer;
    private final PlayerBarsPanel bars;
    private final Abilities abilities;
    private final Joystick joystick;
    private final EffectsPanel effects;

    private final SlidePanel timerSlide, barsSlide, abilitiesSlide, joystickSlide;
    private final Cell<Group> abilitiesCell, joystickCell;

    private final GameMode.GameModeListener gameModeListener = new GameMode.GameModeListener.Adapter() {
        @Override
        public void onBegin(GameMode gameMode) {
            playIntro();
        }

        @Override
        public void onUpdate(GameMode gameMode, float deltaTime) {
            timer.setTime(gameMode.getFormattedTime());
        }

        @Override
        public void onEnded(GameMode gameMode, GameMode.GameModeWinner winner) {
            exitButton.setVisible(false);

            switch (winner){
                case KILLERS -> timer.setTime("Killers wins");
                case SURVIVORS -> timer.setTime("Survivors wins");
                default -> timer.setTime("No winners");
            }
        }
    };

    public Hud(Stage stage) {
        TextureAtlas atlas = GameAssets.getAtlas("ui");

        timer = new TimerPanel(atlas);
        bars = new PlayerBarsPanel(atlas);
        abilities = new Abilities(atlas);

        exitButton = new TextButton("Exit Match", StyleButtons.bigTextStyle);
        exitButton.addListener(new ClickListener(){
            @Override
            public void clicked(InputEvent event, float x, float y) {
                if (match != null){
                    match.getGameMode().finish(GameMode.GameModeWinner.NO_WINNERS);
                }
            }
        });


        Joystick.JoystickStyle joystickStyle = new Joystick.JoystickStyle();
        joystickStyle.background = new TextureRegionDrawable(atlas.findRegion("JoystickBackground"));
        joystickStyle.backgroundAlpha = 0.75f;
        joystickStyle.knob = new TextureRegionDrawable(atlas.findRegion("Knob2"));

        joystick = new Joystick(joystickStyle);
        effects = new EffectsPanel(atlas);

        timerSlide = new SlidePanel(timer, StyleSizes.TIMER_W, StyleSizes.TIMER_H, 150);
        barsSlide = new SlidePanel(bars, bars.getWidth(), bars.getHeight(), -250);
        abilitiesSlide = new SlidePanel(abilities, 0, 0, -250);
        joystickSlide = new SlidePanel(joystick, StyleSizes.JOYSTICK_SIZE, StyleSizes.JOYSTICK_SIZE, -350);

        Table root = new Table();
        root.setFillParent(true);
        root.add(timerSlide.wrapper()).size(StyleSizes.TIMER_W, StyleSizes.TIMER_H)
                .colspan(5).top().center().padTop(10).row();

        root.add().colspan(5).expand().row();
        root.add(barsSlide.wrapper()).size(bars.getWidth(), bars.getHeight()).left().bottom().padLeft(60).padBottom(70);
        root.add().expandX();

        abilitiesCell = root.add(abilitiesSlide.wrapper()).bottom().padBottom(30);
        root.add().expandX();
        joystickCell = root.add(joystickSlide.wrapper()).size(StyleSizes.JOYSTICK_SIZE).bottom();

        Table exitTable = new Table();
        exitTable.setFillParent(true);
        exitTable.top().right();

        exitTable.add(exitButton)
                .size(StyleSizes.BUTTON_W, StyleSizes.BUTTON_H)
                .padTop(15)
                .padRight(15);

        stage.addActor(exitTable);
        stage.addActor(root);
        stage.addActor(effects);
    }


    public void reload(Match match) {
        detach();

        this.match = match;
        this.match.getGameMode().addListener(gameModeListener);

        timer.setTime(match.getGameMode().getFormattedTime());

        effects.clearEffects();
        resetIntro();

        setPlayer(match.getPlayers().getMatchMainPlayer());

    }

    public void setPlayer(MatchPlayers.MatchPlayer matchPlayer){
        this.matchPlayer = matchPlayer;

        Character player = matchPlayer.character;

        if (matchPlayer.isGhost()){
            barsSlide.wrapper().setVisible(false);
            abilitiesSlide.wrapper().setVisible(false);
            joystickSlide.wrapper().setVisible(false);
            return;
        }

        bars.setPlayer(player);

        abilities.setPlayer(player);
        abilities.pack();
        abilitiesSlide.resize(abilities.getWidth(), abilities.getHeight());
        abilitiesCell.size(abilities.getWidth(), abilities.getHeight());

        boolean needJoystick = player.description().isProtector() || player.description().isKiller();
        joystickSlide.wrapper().setVisible(needJoystick);
        joystick.setTouchable(needJoystick ? Touchable.enabled : Touchable.disabled);
        joystickCell.size(needJoystick ? StyleSizes.JOYSTICK_SIZE : 0);
        joystickCell.getTable().invalidate();

        joystick.setListener(new Joystick.JoystickListener.Adapter(){
            @Override
            public void onRelease(Vector2 direction) {
                player.getCombatSystem().attack(direction);
            }
        });

        player.addListener(effects);
    }

    public void detach() {
        if (match != null) match.getGameMode().removeListener(gameModeListener);
        if (matchPlayer != null) matchPlayer.character.removeListener(effects);

        abilities.setPlayer(null);
        bars.setPlayer(null);

        match = null;
        matchPlayer = null;

        exitButton.setVisible(true);
        barsSlide.wrapper().setVisible(true);
        abilitiesSlide.wrapper().setVisible(true);
        joystickSlide.wrapper().setVisible(true);
    }

    private void resetIntro() {
        timerSlide.reset();
        barsSlide.reset();
        abilitiesSlide.reset();
        joystickSlide.reset();
    }

    private void playIntro() {
        timerSlide.play();
        barsSlide.play();
        abilitiesSlide.play();
        if (joystickSlide.wrapper().isVisible()) joystickSlide.play();
    }
}