package com.bestdaemon.returntosirandora.graphics.renderers;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.maps.tiled.renderers.OrthogonalTiledMapRenderer;
import com.badlogic.gdx.utils.Array;
import com.bestdaemon.returntosirandora.camera.GameCamera;
import com.bestdaemon.returntosirandora.charactersLogic.Character;
import com.bestdaemon.returntosirandora.game.match.MatchPlayers;
import com.bestdaemon.returntosirandora.world.World;


public class MatchRenderer {
    public GameCamera camera;

    private final SpriteBatch batch;
    
    private final Array<Character> characters;

    // Character renderer
    private final CharacterRenderer characterRenderer;
    private final GeometryRenderer geometryRenderer;

    // It can be Null or not
    private OrthogonalTiledMapRenderer worldRenderer;


    public MatchRenderer(World world, MatchPlayers players, GameCamera camera) {
        this.camera = camera;

        this.batch = new SpriteBatch();

        if (world.getMap() != null){
            this.worldRenderer = new OrthogonalTiledMapRenderer(world.getMap());
        }

        this.characterRenderer = new CharacterRenderer();
        this.geometryRenderer = new GeometryRenderer();
        
    
        this.characters = players.getAll();


    }


    public void render(float deltaTime) {
        

        if (worldRenderer != null){
            worldRenderer.setView(camera.getOrtho());
            worldRenderer.render();
        }

        
        batch.setProjectionMatrix(camera.getCombined());
        batch.begin();

        for (Character character : characters){
            characterRenderer.render(character, batch, deltaTime);
        }


        batch.end();
    }

    public void renderDebug(float deltaTime){
        geometryRenderer.getShapeRenderer().setProjectionMatrix(camera.getCombined());

        for (Character character : characters){
            geometryRenderer.renderRect(character.getHitbox());
        }
    }

    public void dispose() {
        batch.dispose();
        geometryRenderer.dispose();
        if (worldRenderer != null) worldRenderer.dispose();
        
    }
}
