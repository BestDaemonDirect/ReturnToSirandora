package com.bestdaemon.returntosirandora.content.world;

import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.JsonValue;
import com.bestdaemon.returntosirandora.content.ContentPaths;
import com.bestdaemon.returntosirandora.game.RTSDescription;
import com.bestdaemon.utils.JsonUtils;

public class WorldDescription extends RTSDescription{
    private String mapId;

    private String tmxPath = ContentPaths.STRING_NULL_TMX;
    private String worldThemePath = ContentPaths.STRING_NULL_MUSIC;

    private final Array<Vector2> protectorSpawnPoints = new Array<>();
    private final Array<Vector2> survivalSpawnPoints = new Array<>();
    private final Array<Vector2> killerSpawnPoints = new Array<>();

    public WorldDescription() {
        super(true);
    }

    public WorldDescription(FileHandle jsonMetaPath) {
        super(false);
        
        JsonUtils jsonMeta = new JsonUtils(jsonMetaPath);

        this.mapId = jsonMeta.getStr("mapId");
        if (this.mapId == null){
            isNull = true;
        }

        this.tmxPath = jsonMeta.getStr("path.tmx", ContentPaths.STRING_NULL_TMX);
        this.worldThemePath = jsonMeta.getStr("path.worldTheme", ContentPaths.STRING_NULL_MUSIC);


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
