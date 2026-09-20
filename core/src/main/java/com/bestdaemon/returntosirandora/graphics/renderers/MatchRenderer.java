package com.bestdaemon.returntosirandora.graphics.renderers;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.maps.tiled.renderers.OrthogonalTiledMapRenderer;
import com.badlogic.gdx.utils.Array;

import com.bestdaemon.returntosirandora.charactersLogic.Character;
import com.bestdaemon.returntosirandora.camera.GameCamera;
import com.bestdaemon.returntosirandora.match.MatchPlayers;
import com.bestdaemon.returntosirandora.world.World;


public class MatchRenderer {
    public GameCamera camera;

    private final SpriteBatch batch;
    private final OrthogonalTiledMapRenderer worldRenderer;

    private final Character player;
    private final Array<Character> characters;



    public MatchRenderer(World world, MatchPlayers players, GameCamera camera) {
        this.camera = camera;

        this.batch = new SpriteBatch();
        this.worldRenderer = new OrthogonalTiledMapRenderer(world.getMap());
        
        this.player = players.getPlayer();
        this.characters = players.getCharacters();

     

    }


    public void resize(int width, int height) {
        camera.resize(width, height);
    }

    public void update(float deltaTime){
        camera.update(deltaTime, player.getPosition());
    }

    public void render(float deltaTime) {
        batch.setProjectionMatrix(camera.getCombined());
        worldRenderer.setView(camera.getCamera());

        worldRenderer.render();

        batch.begin();

        for (Character character : characters){
            character.render(batch, deltaTime);
        }

        player.render(batch, deltaTime);

        batch.end();

        

    }

    public void dispose() {
        worldRenderer.dispose();
        batch.dispose();
    }
}
