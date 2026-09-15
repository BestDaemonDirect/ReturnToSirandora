package com.bestdaemon.returntosirandora.scenes;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.InputMultiplexer;
import com.bestdaemon.returntosirandora.input.MatchInput;
import com.bestdaemon.returntosirandora.match.Match;
import com.bestdaemon.returntosirandora.match.MatchGui;

public class GamePlay extends BaseScene {
    Match match;
    MatchGui matchGui;
  

    @Override
    public void create(String sceneName) {

        String chrId = router.getSceneData().getOrDefault("chrId", "lou");
        String mapId = router.getSceneData().getOrDefault("mapId", "castle");

        match = new Match(chrId, mapId);
        matchGui = new MatchGui(match, mainStage);
        
        
    }

    @Override 
    protected void setInput(){
        InputMultiplexer inputMultiplexer = new InputMultiplexer();
        inputMultiplexer.addProcessor(new MatchInput());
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
    public void dispose() {
        super.dispose();

        match.dispose();

    }
}
