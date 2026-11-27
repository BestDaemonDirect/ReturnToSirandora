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


public class World implements WorldContract{

    // Main
    private WorldDescription description;
    private com.badlogic.gdx.physics.box2d.World physic;
    private PixscapeAPI api;


    // Spawn points
    private final Array<Vector2> protectorSpawns = new Array<>();
    private final Array<Vector2> survivalSpawns = new Array<>();
    private final Array<Vector2> killerSpawns = new Array<>();

    // Characters
    private final Array<Character> characters = new Array<>();


    // Size
    private float ppm; // Pixel per Meter
    private float tileSize = 0;




    public World(WorldDescription description, PixscapeAPI api) {
        this.api = api;
        this.ppm = api.physics().pixelsPerMeter();
        this.physic = api.physics().box2dWorld();
        this.description = description;

        // Create TileMap
        tileSize = description.tileSize();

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
                    //staticHash.putEntity(tileBlock);
                    //tileDict.put(tileBlock.getGroup(), tileBlock);
                }

            }
        }
    }


    // Getter
    @Override
    public float ppm(){
        return ppm;
    }

    @Override
    public PixscapeAPI api(){
        return api;
    }

    @Override
    public com.badlogic.gdx.physics.box2d.World worldBox2D(){
        return physic;
    }

    @Override
    public WorldDescription description(){
        return description;
    }

    @Override
    public Array<Character> characters() {
        return new Array<>(characters);
    }



    // Characters
    public void addCharacter(Character character) {
        if (!characters.contains(character, true)) {
            characters.add(character);
        }
    }

    public void removeCharacter(Character character) {
        characters.removeValue(character, true);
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
