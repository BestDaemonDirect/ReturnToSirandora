package com.bestdaemon.returntosirandora.world;

import com.badlogic.gdx.maps.MapProperties;
import com.badlogic.gdx.maps.tiled.TiledMapTile;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.ObjectMap;


import com.bestdaemon.returntosirandora.descriptions.WorldDescription;
import com.bestdaemon.returntosirandora.entities.tiles.FastTile;
import com.bestdaemon.returntosirandora.entities.tiles.SlowTile;
import com.bestdaemon.returntosirandora.entities.tiles.TileBlock;
import com.bestdaemon.returntosirandora.character.Character;
import com.bestdaemon.utils.Logs;

import games.pixscape.runtime.api.EntityRef;
import games.pixscape.runtime.api.PixscapeAPI;


public class World {

    // Main
    private com.badlogic.gdx.physics.box2d.World physic;
    private PixscapeAPI api;


    // Spawn points
    private final Array<Vector2> protectorSpawns = new Array<>();
    private final Array<Vector2> survivalSpawns = new Array<>();
    private final Array<Vector2> killerSpawns = new Array<>();

    // Characters
    private final Array<Character> characters = new Array<>();

    // Objects
    private final ObjectMap<String, TileBlock> tileDict = new ObjectMap<>();

    private final SpatialHash<TileBlock> staticHash = new SpatialHash<>();

    // Size
    private float ppm; // Pixel per Meter

    private float minX = 0;
    private float maxX = 1000;

    private float minY = 0;
    private float maxY = 1000;

    private float cameraZoom = 0.3f;
    private float tileSize = 0;

    // Getter
    public float minX(){return minX;}
    public float maxX(){return maxX;}

    public float minY(){return minY;}
    public float maxY(){return maxY;}

    public float cameraZoom(){return cameraZoom;}

    public float ppm(){return ppm;}

    public PixscapeAPI api(){return api;}

    public com.badlogic.gdx.physics.box2d.World physic(){return physic;}


    public World(WorldDescription description, PixscapeAPI api) {
        this.api = api;
        this.ppm = api.physics().pixelsPerMeter();
        this.physic = api.physics().box2dWorld();

        // Create TileMap
        tileSize = description.tileSize();
        cameraZoom = description.cameraZoom();

        minX = description.minX();
        maxX = description.maxX();

        minY = description.minY();
        maxY = description.maxY();


        createSpawnpoints();

    }

    private void createSpawnpoints(){
        for (EntityRef point : api.entities().findAllByLayerName("spawns")){
            int role = point.properties().getInt("role", -1);

            switch (role){
                case 0 -> survivalSpawns.add(point.transform().xy());
                case 1 -> killerSpawns.add(point.transform().xy());
                case 2 -> protectorSpawns.add(point.transform().xy());
                default -> Logs.warning("role is not defined: " + point.stableId());
            }
        }
    }



    /// Get Tiles
    private void createTiles() {

        TiledMapTileLayer layer = null;

        if (layer == null) return;

        for (int x = 0; x < layer.getWidth(); x++) {
            for (int y = 0; y < layer.getHeight(); y++) {
                TiledMapTileLayer.Cell cell = layer.getCell(x, y);

                if (cell == null)
                    continue;

                TiledMapTile tile = cell.getTile();

                if (tile == null)
                    continue;

                // Make Tile
                MapProperties properties = tile.getProperties();

                String blockType = properties.get("blockType", "null", String.class);

                TileBlock tileBlock = switch (blockType) {
                    case "fast" -> new FastTile(x * tileSize, y * tileSize, tileSize, tileSize);
                    case "slow" -> new SlowTile(x * tileSize, y * tileSize, tileSize, tileSize);
                    default -> null;
                };

                if (tileBlock != null) {
                    staticHash.putEntity(tileBlock);
                    tileDict.put(tileBlock.getGroup(), tileBlock);
                }

            }
        }
    }


    // Characters
    public void setCharacters(Array<Character> characters){
        this.characters.clear();
        this.characters.addAll(characters);
    }

    public Array<Character> characters(){
        return characters;
    }


    // Spawn points
    public Array<Vector2> survivalSpawns(){
        return survivalSpawns;
    }
    public Array<Vector2> protectorSpawns(){
        return protectorSpawns;
    }
    public Array<Vector2> killerSpawns(){
        return killerSpawns;
    }
}
