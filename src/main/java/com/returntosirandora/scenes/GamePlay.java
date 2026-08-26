package com.returntosirandora.scenes;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import com.returntosirandora.GameCamera;
import com.returntosirandora.characters.content.Characters;
import com.returntosirandora.characters.logic.Character;
import com.returntosirandora.ui.RTSLabel;
import com.returntosirandora.utils.UPath;
import com.returntosirandora.world.World;

/*

Scene data

chr - your character



*/

public class GamePlay extends BaseScene {
    GameCamera camera;
    SpriteBatch batch;

    World world;
    Character player;

    // UI
    RTSLabel label;

    @Override
    public void create(String sceneName) {

        // Batch camera
        camera = new GameCamera();
        batch = new SpriteBatch();

        String chrId = router.getSceneData().getOrDefault("chrId", "fred");

        player = new Character();
        player.initChr(Characters.get(chrId), 0f, 0f);
        player.create();

        world = new World(UPath.maps("test.tmx"));

        label = new RTSLabel();
        mainStage.addActor(label);

    }

    @Override
    public void update(float deltaTime) {
        super.update(deltaTime);
        player.update(deltaTime);
        camera.update(deltaTime, player.getX(), player.getY());

        label.setText((int) player.getStamina());
        label.setColor(player.getStamina() < 15 ? Color.RED : Color.WHITE);

    }

    @Override
    public void resize(int width, int height) {
        super.resize(width, height);
        camera.resize(width, height);

    }

    @Override
    public void render() {
        world.setView(camera.getCamera());
        batch.setProjectionMatrix(camera.getCombined());

        world.render("background");

        batch.begin();

        player.render(batch);

        batch.end();

        world.render("foreground");

        super.render();
    }

    @Override
    public void end() {
        super.end();
        batch.dispose();
        player.end();

        world.dispose();
    }
}
