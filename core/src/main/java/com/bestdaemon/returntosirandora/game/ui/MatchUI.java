package com.bestdaemon.returntosirandora.game.ui;

import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.ui.Cell;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.badlogic.gdx.scenes.scene2d.Group;

import com.bestdaemon.returntosirandora.GameAssets;
import com.bestdaemon.returntosirandora.character.Character;
import com.bestdaemon.returntosirandora.game.gamemode.GameMode;
import com.bestdaemon.returntosirandora.game.match.Match;
import com.bestdaemon.returntosirandora.interfaces.MatchReloadable;
import com.bestdaemon.returntosirandora.ui.Joystick;

public class MatchUI implements MatchReloadable {

    private Match match;
    private Character player;
    private boolean introPlayed;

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
            if (player == null) return;
            if (!introPlayed) playIntro();
            timer.setTime(gameMode.getFormattedTime());
            bars.update(player);
        }
    };

    public MatchUI(Stage stage, OrthographicCamera camera) {
        TextureAtlas atlas = GameAssets.instance.getAtlas("ui");

        timer = new TimerPanel(atlas);
        bars = new PlayerBarsPanel(atlas);
        abilities = new Abilities(atlas);
        joystick = createJoystick(atlas);
        effects = new EffectsPanel(atlas);

        timerSlide = new SlidePanel(timer, 192, 64, 150);
        barsSlide = new SlidePanel(bars, bars.getWidth(), bars.getHeight(), -250);
        abilitiesSlide = new SlidePanel(abilities, 0, 0, -250);
        joystickSlide = new SlidePanel(joystick, 256, 256, -350);

        Table root = new Table();
        root.setFillParent(true);
        root.add(timerSlide.wrapper()).size(192, 64).colspan(5).top().center().padTop(10).row();
        root.add().colspan(5).expand().row();
        root.add(barsSlide.wrapper()).size(bars.getWidth(), bars.getHeight())
                .left().bottom().padLeft(60).padBottom(70);
        root.add().expandX();
        abilitiesCell = root.add(abilitiesSlide.wrapper()).bottom().padBottom(30);
        root.add().expandX();
        joystickCell = root.add(joystickSlide.wrapper()).size(256).bottom();

        stage.addActor(root);
        stage.addActor(effects);
    }

    private Joystick createJoystick(TextureAtlas atlas) {
        Joystick.JoystickStyle style = new Joystick.JoystickStyle();
        style.background = new TextureRegionDrawable(atlas.findRegion("JoystickBackground"));
        style.backgroundAlpha = 0.5f;
        style.knob = new TextureRegionDrawable(atlas.findRegion("Knob2"));
        return new Joystick(style);
    }

    @Override
    public void reload(Match match) {
        detach();

        this.match = match;
        this.player = match.getPlayers().getPlayer();

        bars.bind(player);
        timer.setTime(match.getGameMode().getFormattedTime());

        abilities.bind(player);
        abilities.pack();
        abilitiesSlide.resize(abilities.getWidth(), abilities.getHeight());
        abilitiesCell.size(abilities.getWidth(), abilities.getHeight());

        boolean needJoystick = player.isProtector() || player.isKiller();
        joystickSlide.wrapper().setVisible(needJoystick);
        joystick.setTouchable(needJoystick ? Touchable.enabled : Touchable.disabled);
        joystickCell.size(needJoystick ? 256 : 0);

        effects.clearEffects();
        resetIntro();

        match.getGameMode().addListener(gameModeListener);
        player.addListener(effects);
    }

    public void detach() {
        if (match != null) match.getGameMode().removeListener(gameModeListener);
        if (player != null) player.removeListener(effects);
        abilities.unbind();
        match = null;
        player = null;
    }

    private void resetIntro() {
        introPlayed = false;
        timerSlide.reset();
        barsSlide.reset();
        abilitiesSlide.reset();
        joystickSlide.reset();
    }

    private void playIntro() {
        introPlayed = true;
        timerSlide.play();
        barsSlide.play();
        abilitiesSlide.play();
        if (joystickSlide.wrapper().isVisible()) joystickSlide.play();
    }
}