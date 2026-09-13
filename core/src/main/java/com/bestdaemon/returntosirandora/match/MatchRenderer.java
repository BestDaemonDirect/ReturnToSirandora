package com.bestdaemon.returntosirandora.match;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.maps.tiled.renderers.OrthogonalTiledMapRenderer;
import com.bestdaemon.returntosirandora.camera.GameCamera;
import com.bestdaemon.returntosirandora.world.World;

public class MatchRenderer {

    private SpriteBatch batch;

    private GameCamera camera;

    private OrthogonalTiledMapRenderer worldRenderer;
    private MatchPlayers players;

    public MatchRenderer(World world, MatchPlayers players) {

        this.batch = new SpriteBatch();
        this.camera = new GameCamera();

        this.worldRenderer = new OrthogonalTiledMapRenderer(world.getMap());
        this.players = players;
    }

    public void resize(int width, int height) {
        camera.resize(width, height);
    }

    public void render(float deltaTime) {

        camera.update(deltaTime, players.getPlayer().getPosition());

        batch.setProjectionMatrix(camera.getCombined());
        worldRenderer.setView(camera.getCamera());

        worldRenderer.render();

        batch.begin();

        players.render(batch);

        batch.end();

    }

    public void dispose() {
        worldRenderer.dispose();
        batch.dispose();
    }
}
