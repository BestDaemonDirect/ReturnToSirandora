package com.bestdaemon.returntosirandora.graphics.renderers;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.maps.tiled.renderers.OrthogonalTiledMapRenderer;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.utils.Array;

import com.bestdaemon.returntosirandora.game.GameCamera;
import com.bestdaemon.returntosirandora.charactersLogic.Character;
import com.bestdaemon.returntosirandora.game.match.MatchPlayers;
import com.bestdaemon.returntosirandora.world.World;



public class MatchRenderer {
    private final GameCamera camera;

    private final SpriteBatch batch;
    private final ShapeRenderer shapeRenderer;
    
    private final Array<Character> characters;

    // Character renderer
    private final CharacterRenderer characterRenderer;

    // Fear renderer
    private final FearRenderer fearRenderer;

    // It can be Null or not
    private OrthogonalTiledMapRenderer worldRenderer;



    public MatchRenderer(World world, MatchPlayers players, GameCamera camera) {
        this.camera = camera;

        batch = new SpriteBatch();
        shapeRenderer = new ShapeRenderer();

        if (world.getMap() != null){
            worldRenderer = new OrthogonalTiledMapRenderer(world.getMap());
        }

        characterRenderer = new CharacterRenderer();

        fearRenderer = new FearRenderer(players.getPlayer(), players.getKiller());

        characters = players.getAll();


    }


    public void render(float deltaTime) {
        fearRenderer.begin();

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

        fearRenderer.end();

        // Render frame

        fearRenderer.render(deltaTime);


    }

    public void renderDebug(float deltaTime){
        shapeRenderer.setProjectionMatrix(camera.getCombined());

        shapeRenderer.begin(ShapeRenderer.ShapeType.Line);

        for (Character character : characters){
            Rectangle characterRect = character.getHitbox();
            shapeRenderer.rect(characterRect.x, characterRect.y, characterRect.width, characterRect.height);
        }

        shapeRenderer.end();
    }

    public void dispose() {
        batch.dispose();
        shapeRenderer.dispose();
        fearRenderer.dispose();
        if (worldRenderer != null) worldRenderer.dispose();
        
    }
}
