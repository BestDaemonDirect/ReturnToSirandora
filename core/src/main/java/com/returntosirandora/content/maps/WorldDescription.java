package com.returntosirandora.content.maps;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import com.badlogic.gdx.files.FileHandle;
import com.returntosirandora.utils.Johnson;

public class WorldDescription {
    private boolean isNull = false;
    private String mapId;

    private String tmxPath;
    private String worldThemePath;

    private List<List<Float>> protectorSpawnPoints = new ArrayList<>();
    private List<List<Float>> survivalSpawnPoints = new ArrayList<>();
    private List<List<Float>> killerSpawnPoints = new ArrayList<>();

    public WorldDescription() {
        this.isNull = true;
    }

    public WorldDescription(FileHandle jsonMetaPath) {
        Johnson jsonMeta = new Johnson(jsonMetaPath);

        this.mapId = jsonMeta.getStr("mapId");
        this.tmxPath = jsonMeta.getStr("path.tmx");
        this.worldThemePath = jsonMeta.getStr("path.worldTheme");

        Map<String, List<List<Double>>> spawnKey = Map.of();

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
