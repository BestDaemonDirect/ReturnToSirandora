package com.returntosirandora.scenes;

import com.returntosirandora.match.Match;

public class GamePlay extends BaseScene {
    Match match;

    @Override
    public void create(String sceneName) {

        String chrId = router.getSceneData().getOrDefault("chrId", "hank");

        match = new Match(chrId, settings.get("music.volume", Float.class));

    }

    @Override
    public void update(float deltaTime) {
        super.update(deltaTime);

        match.update(deltaTime);

    }

    @Override
    public void resize(int width, int height) {
        super.resize(width, height);
        match.resize(width, height);

    }

    @Override
    public void render() {
        match.render();
        super.render();
    }

    @Override
    public void end() {
        super.end();

        match.dispose();

    }
}
