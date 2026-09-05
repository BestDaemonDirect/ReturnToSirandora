package com.returntosirandora.match;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.maps.tiled.renderers.OrthogonalTiledMapRenderer;
import com.returntosirandora.camera.GameCamera;
import com.returntosirandora.world.World;

public class MatchRenderer {
    private static final float UNIT_SCALE = 8f;

    private SpriteBatch batch;

    private GameCamera camera;

    private OrthogonalTiledMapRenderer worldRenderer;
    private MatchPlayers players;

    public MatchRenderer(World world, MatchPlayers players) {

        this.batch = new SpriteBatch();
        this.camera = new GameCamera();

        this.worldRenderer = new OrthogonalTiledMapRenderer(world.getMap(), UNIT_SCALE, batch);
        this.players = players;
    }

    public void resize(int width, int height) {
        camera.resize(width, height);
    }

    public void render() {

        camera.update(players.getPlayer().getPosition());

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
