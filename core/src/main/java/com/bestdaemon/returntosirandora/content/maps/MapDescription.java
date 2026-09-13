package com.bestdaemon.returntosirandora.content.maps;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import com.badlogic.gdx.files.FileHandle;
import com.bestdaemon.returntosirandora.utils.Johnson;

public class MapDescription {
    private boolean isNull = false;
    private String mapId;

    private String tmxPath;
    private String worldThemePath;

    private List<List<Float>> protectorSpawnPoints = new ArrayList<>();
    private List<List<Float>> survivalSpawnPoints = new ArrayList<>();
    private List<List<Float>> killerSpawnPoints = new ArrayList<>();

    public MapDescription() {
        this.isNull = true;
    }

    public MapDescription(FileHandle jsonMetaPath) {
        Johnson jsonMeta = new Johnson(jsonMetaPath);

        this.mapId = jsonMeta.getStr("mapId");
        this.tmxPath = jsonMeta.getStr("path.tmx");
        this.worldThemePath = jsonMeta.getStr("path.worldTheme");


        @SuppressWarnings("unchecked")
        HashMap<String, List<List<Double>>> spawnKey = jsonMeta.get("spawn", HashMap.class);

        if (spawnKey == null){
            return;
        }

        if (spawnKey.containsKey("survivals")) {
            this.survivalSpawnPoints.addAll(convertSpawnPoints(spawnKey.get("survivals")));
        }

        if (spawnKey.containsKey("protectors")) {
            this.protectorSpawnPoints.addAll(convertSpawnPoints(spawnKey.get("protectors")));
        }

        if (spawnKey.containsKey("killers")) {
            this.killerSpawnPoints.addAll(convertSpawnPoints(spawnKey.get("killers")));
        }

        

    }

    private List<List<Float>> convertSpawnPoints(List<List<Double>> points) {
        List<List<Float>> result = new ArrayList<>();

        for (List<Double> point : points) {
            result.add(List.of(
                    point.get(0).floatValue(),
                    point.get(1).floatValue()));
        }

        return result;
    }

    public boolean isNull() {
        return isNull;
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

    public List<List<Float>> getSurvivalSP() {
        return survivalSpawnPoints;
    }

    public List<List<Float>> getProtectorSP() {
        return protectorSpawnPoints;
    }

    public List<List<Float>> getKillerSP() {
        return killerSpawnPoints;
    }
}
