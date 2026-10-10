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
import com.bestdaemon.returntosirandora.world.objects.BaseObject;
import com.bestdaemon.returntosirandora.world.tiles.TileBlock;

import java.util.Comparator;


public class MatchRenderer {
    private final GameCamera camera;

    private final SpriteBatch batch;
    private final ShapeRenderer shapeRenderer;

    // Render Objects
    private final Array<BaseObject> renderObjects = new Array<>();

    // Character and WorldObject renderer
    private final CharacterRenderer characterRenderer;
    private final SpriteObjectRenderer worldObjectRenderer;

    // Fear renderer
    private final FearRenderer fearRenderer;

    // It can be Null or not
    private OrthogonalTiledMapRenderer worldRenderer;

    // Y-sort
    private final Comparator<BaseObject> Y_SORT = new Comparator<>() {
        @Override
        public int compare(BaseObject baseObject1, BaseObject baseObject2) {
            return Float.compare(baseObject2.getY(), baseObject1.getY());
        }
    };


    public MatchRenderer(World world, MatchPlayers players, GameCamera camera) {
        this.camera = camera;

        batch = new SpriteBatch();
        shapeRenderer = new ShapeRenderer();

        if (world.getMap() != null){
            worldRenderer = new OrthogonalTiledMapRenderer(world.getMap());
        }

        // Renderer
        characterRenderer = new CharacterRenderer();
        worldObjectRenderer = new SpriteObjectRenderer();

        // Post filter
        fearRenderer = new FearRenderer(players.getPlayer(), players.getKiller());

        renderObjects.addAll(players.getAll());
        renderObjects.addAll(world.getTiles());


    }


    public void render(float deltaTime) {
        fearRenderer.begin();

        if (worldRenderer != null){
            worldRenderer.setView(camera.getOrtho());
            worldRenderer.render();
        }


        batch.setProjectionMatrix(camera.getCombined());
        batch.begin();

        // Y-sort
        renderObjects.sort(Y_SORT);

        for (BaseObject object : renderObjects) {
            if (object instanceof Character character) {
                characterRenderer.render(character, batch, deltaTime);
            } else if (object instanceof TileBlock tileObject) {
                worldObjectRenderer.render(tileObject, batch);
            }
        }

        batch.end();

        fearRenderer.end();

        // Render frame
        fearRenderer.render(deltaTime);


    }

    public void renderDebug(float deltaTime){
        shapeRenderer.setProjectionMatrix(camera.getCombined());

        shapeRenderer.begin(ShapeRenderer.ShapeType.Line);

        for (BaseObject object : renderObjects) {
            Rectangle hitbox = object.getHitbox();

            shapeRenderer.rect(hitbox.x, hitbox.y, hitbox.width, hitbox.height);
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
