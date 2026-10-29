package com.bestdaemon.returntosirandora.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.InputMultiplexer;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import com.bestdaemon.returntosirandora.game.input.MatchInput;
import com.bestdaemon.returntosirandora.game.match.Match;
import com.bestdaemon.returntosirandora.game.match.MatchGui;

public class GameScreen extends BaseScreen{

    public Match match;
    public MatchGui matchGui;
    public MatchInput matchInput;

    public GameScreen(){
        super();

        stage = new Stage(new ScreenViewport());

        match = new Match();
        matchGui = new MatchGui(match, stage);
        matchInput = new MatchInput(match);

        InputMultiplexer inputMultiplexer = new InputMultiplexer();

        inputMultiplexer.addProcessor(stage);
        inputMultiplexer.addProcessor(matchInput);
        Gdx.input.setInputProcessor(inputMultiplexer);

    }


    @Override
    public void resize(int width, int height) {
        super.resize(width, height);
    }

    @Override
    public void render(float deltaTime) {
        match.update(deltaTime);
        matchGui.update(deltaTime);
        super.render(deltaTime);
    }

    @Override
    public void dispose() {
        match.dispose();
        super.dispose();
    }

}
