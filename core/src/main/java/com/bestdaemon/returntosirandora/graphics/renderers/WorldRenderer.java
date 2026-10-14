package com.bestdaemon.returntosirandora.graphics.renderers;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.maps.tiled.renderers.OrthogonalTiledMapRenderer;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.utils.Array;

import com.bestdaemon.returntosirandora.game.GameCamera;
import com.bestdaemon.returntosirandora.game.match.MatchPlayers;
import com.bestdaemon.returntosirandora.world.World;
import com.bestdaemon.returntosirandora.world.entities.Entity;

import java.util.Comparator;


public class WorldRenderer {
    private final GameCamera camera;
    private final MatchPlayers players;


    private final SpriteBatch batch;
    private final ShapeRenderer shapeRenderer;

    // Render Objects
    private final Array<Entity> renderObjects = new Array<>();

    // Object renderer
    private final ObjectRenderer objectRenderer;


    // Fear renderer
    private final FearRenderer fearRenderer;

    // It can be Null or not
    private OrthogonalTiledMapRenderer worldRenderer;

    // Sort
    private final Comparator<Entity> RENDER_SORT = new Comparator<>() {
        @Override
        public int compare(Entity a, Entity b) {
            int zCompare = Integer.compare(a.zIndex, b.zIndex);

            if (zCompare != 0) {
                return zCompare;
            }

            return Float.compare(b.getY(), a.getY());
        }
    };


    public WorldRenderer(World world, MatchPlayers players, GameCamera camera) {
        this.camera = camera;
        this.players = players;

        batch = new SpriteBatch();
        shapeRenderer = new ShapeRenderer();

        if (world.getMap() != null){
            worldRenderer = new OrthogonalTiledMapRenderer(world.getMap());
        }

        // Renderer
        objectRenderer = new ObjectRenderer();

        // Post filter
        fearRenderer = new FearRenderer(players.getPlayer(), players.getKiller());

    }


    public void resize(int width, int height){
        fearRenderer.resize(width, height);
    }


    public void render(float deltaTime) {
        // Update entities
        renderObjects.clear();
        renderObjects.addAll(players.getAll());
        renderObjects.addAll(players.getPlayer().getNearbyStatics());


        // Begin
        //fearRenderer.begin();


        // Rendering
        batch.setProjectionMatrix(camera.getCombined());
        batch.begin();

        // Y-sort
        renderObjects.sort(RENDER_SORT);

        for (Entity object : renderObjects) {
            objectRenderer.render(object, batch, deltaTime);
        }

        batch.end();

        //fearRenderer.end();

        // Render frame
        //fearRenderer.render(deltaTime);


    }

    public void renderDebug(float deltaTime){
        shapeRenderer.setProjectionMatrix(camera.getCombined());

        shapeRenderer.begin(ShapeRenderer.ShapeType.Line);

        for (Entity object : renderObjects) {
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
