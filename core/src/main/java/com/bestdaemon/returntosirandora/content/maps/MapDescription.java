package com.bestdaemon.returntosirandora.content.maps;

import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.JsonValue;
import com.bestdaemon.returntosirandora.game.interfaces.Description;
import com.bestdaemon.utils.JsonUtils;

public class MapDescription extends Description{
    public static final String NULL_TMX = "null.tmx";
    public static final String NOT_EVEN_EXISTS = "null.ogg";

    private String mapId;

    private String tmxPath = NULL_TMX;
    private String worldThemePath = NOT_EVEN_EXISTS;

    private final Array<Vector2> protectorSpawnPoints = new Array<>();
    private final Array<Vector2> survivalSpawnPoints = new Array<>();
    private final Array<Vector2> killerSpawnPoints = new Array<>();

    public MapDescription() {
        super(true);
    }

    public MapDescription(FileHandle jsonMetaPath) {
        super(false);
        
        JsonUtils jsonMeta = new JsonUtils(jsonMetaPath);

        this.mapId = jsonMeta.getStr("mapId");
        this.tmxPath = jsonMeta.getStr("path.tmx", NULL_TMX);
        this.worldThemePath = jsonMeta.getStr("path.worldTheme", NOT_EVEN_EXISTS);


        JsonValue spawn = jsonMeta.getValue("spawn");

        if (spawn == null){
            return;
        }

        readSpawnPoints(spawn.get("survivals"), survivalSpawnPoints);

        readSpawnPoints(spawn.get("protectors"), protectorSpawnPoints);

        readSpawnPoints(spawn.get("killers"), killerSpawnPoints);

        

    }

    private void readSpawnPoints(JsonValue points, Array<Vector2> result){
        if (points == null || !points.isArray()) {
            return;
        }

        for (JsonValue point : points) {
            if (!point.isArray() || point.size < 2) {
                continue;
            }

            float x = point.get(0).asFloat();
            float y = point.get(1).asFloat();

            result.add(new Vector2(x, y));
        }

    }


    public String getId() {
        return mapId;
    }

    public String getTmxPath() {
        return tmxPath;
    }

    public String getWorldThemePath() {
        return worldThemePath;
    }

    public Array<Vector2> getSurvivalSP() {
        return survivalSpawnPoints;
    }

    public Array<Vector2> getProtectorSP() {
        return protectorSpawnPoints;
    }

    public Array<Vector2> getKillerSP() {
        return killerSpawnPoints;
    }
}
