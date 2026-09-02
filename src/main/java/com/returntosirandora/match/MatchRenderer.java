package com.returntosirandora.match;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import com.returntosirandora.GameCamera;
import com.returntosirandora.World;

public class MatchRenderer {

    private SpriteBatch batch;

    private GameCamera camera;

    private World world;
    private MatchPlayers players;

    public MatchRenderer(World world, MatchPlayers players) {

        this.batch = new SpriteBatch();
        this.camera = new GameCamera();

        this.world = world;
        this.players = players;
    }

    public void resize(int width, int height) {
        camera.resize(width, height);
    }

    public void render() {

        camera.update(players.getPlayer().getPosition());

        world.setView(camera.getCamera());
        world.render(0);

        batch.setProjectionMatrix(camera.getCombined());
        batch.begin();

        players.render(batch);

        batch.end();

        world.render(1);
    }

    public void dispose() {
        batch.dispose();
    }
}
