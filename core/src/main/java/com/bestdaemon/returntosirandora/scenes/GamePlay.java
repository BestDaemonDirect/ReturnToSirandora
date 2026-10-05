package com.bestdaemon.returntosirandora.scenes;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.InputMultiplexer;
import com.bestdaemon.returntosirandora.game.match.input.MatchInput;
import com.bestdaemon.returntosirandora.game.match.Match;
import com.bestdaemon.returntosirandora.game.match.MatchGui;

public class GamePlay extends BaseScene {
    Match match;
    MatchGui matchGui;
    MatchInput matchInput;

    @Override
    public void create(String sceneName) {

        match = new Match(router.getSceneData().get("chrId"), router.getSceneData().get("mapId"));
        matchGui = new MatchGui(match, mainStage);
        matchInput = new MatchInput(match);
        
        setInput();
    }

    @Override 
    protected void setInput(){
        InputMultiplexer inputMultiplexer = new InputMultiplexer();
        inputMultiplexer.addProcessor(matchInput);
        inputMultiplexer.addProcessor(mainStage);
        Gdx.input.setInputProcessor(inputMultiplexer);
    }

    @Override
    public void update(float deltaTime) {
        super.update(deltaTime);

        match.update(deltaTime);  
        matchGui.update(deltaTime);



    }

    @Override
    public void resize(int width, int height) {
        super.resize(width, height);
        match.resize(width, height);

    }

    @Override
    public void render(float deltaTime) {
        match.render(deltaTime);
        super.render(deltaTime);
    }

    @Override
    protected void renderDebug(float deltaTime){
        match.renderDebug(deltaTime);
    }

    @Override
    public void dispose() {
        super.dispose();

        match.dispose();

    }
}
