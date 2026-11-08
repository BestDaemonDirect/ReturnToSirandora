package com.bestdaemon.returntosirandora.world;

import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.maps.MapLayer;
import com.badlogic.gdx.maps.MapObject;
import com.badlogic.gdx.maps.MapProperties;
import com.badlogic.gdx.maps.objects.RectangleMapObject;
import com.badlogic.gdx.maps.tiled.TmxMapLoader;
import com.badlogic.gdx.maps.tiled.TiledMapTile;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.ObjectMap;


import com.bestdaemon.returntosirandora.descriptions.WorldDescription;

import com.bestdaemon.returntosirandora.entities.tiles.FastTile;
import com.bestdaemon.returntosirandora.entities.tiles.SlowTile;
import com.bestdaemon.returntosirandora.entities.tiles.TileBlock;

import com.bestdaemon.returntosirandora.character.Character;

import com.bestdaemon.utils.Logs;
import com.bestdaemon.utils.Path;
import games.pixscape.runtime.api.EntityRef;
import games.pixscape.runtime.api.PixscapeAPI;


public class World {
    // Map
    private TiledMap map;
    public PixscapeAPI api;


    // Spawn points
    private final Array<Vector2> protectorSpawns = new Array<>();
    private final Array<Vector2> survivalSpawns = new Array<>();
    private final Array<Vector2> killerSpawns = new Array<>();

    // Characters
    private final Array<Character> characters = new Array<>();

    // Objects
    private final Array<Rectangle> rects = new Array<>();

    private final ObjectMap<String, TileBlock> tileDict = new ObjectMap<>();

    private final SpatialHash<TileBlock> staticHash = new SpatialHash<>();

    // Size
    private float minX = 0;
    private float maxX = 1000;

    private float minY = 0;
    private float maxY = 1000;

    private float tileSize = 0;

    // Getter
    public float minX(){return minX;}
    public float maxX(){return maxX;}

    public float minY(){return minY;}
    public float maxY(){return maxY;}


    public World(WorldDescription description, PixscapeAPI api) {
        this.api = api;

        // Create TileMap
        TmxMapLoader.Parameters params = new TmxMapLoader.Parameters();

        params.textureMinFilter = Texture.TextureFilter.Nearest;
        params.textureMagFilter = Texture.TextureFilter.Nearest;

        FileHandle mapPath = Path.maps(description.tmxPath());

        tileSize = description.tileSize();

        minX = description.minX();
        maxX = description.maxX();

        minY = description.minY();
        maxY = description.maxY();

        if (mapPath.exists()){
            map = new TmxMapLoader().load(mapPath.path(), params);
            MapProperties mapProper = map.getProperties();

            createTiles();
            createSpawnpoints();
            creatCollisions();
        } else {
            Logs.error("World", mapPath + " does not exists");
        }

    }

    /// New spawn points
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



    /// Get collisions
    private void creatCollisions(){
        MapLayer layer = map.getLayers().get("collisions");
        if (layer == null) return;

        for (MapObject object : layer.getObjects()){
            if (object instanceof RectangleMapObject rectangleObject){

                rects.add(rectangleObject.getRectangle());
            }
        }
    }

    /// Get Tiles
    private void createTiles() {

        TiledMapTileLayer layer = (TiledMapTileLayer) map.getLayers().get("tiles");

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


    // World objects
    public ObjectMap<String, TileBlock> getTileDict(){
        return tileDict;
    }
    public Array<Rectangle> getRects(){
        return rects;
    }

    // Spatial
    public int getStaticHashId(float x, float y){
        return staticHash.getId(x, y);
    }


    public Array<TileBlock> getNearbyStatic(float x, float y, int radius) {
        return staticHash.getEntities(x, y, radius);
    }
}
