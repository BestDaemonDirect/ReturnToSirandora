package com.returntosirandora.content.maps;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import com.badlogic.gdx.files.FileHandle;
import com.returntosirandora.json.Johnson;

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

        this.mapId = jsonMeta.get("mapId", String.class, "null");
        this.tmxPath = jsonMeta.get("path.tmx", String.class);
        this.worldThemePath = jsonMeta.get("path.worldTheme", String.class);

        @SuppressWarnings("unchecked")
        Map<String, List<List<Double>>> spawnKey = jsonMeta.get("spawn", Map.class, Map.of());

        this.survivalSpawnPoints.addAll(convertSpawnPoints(spawnKey.getOrDefault("survivals", List.of())));
        this.protectorSpawnPoints.addAll(convertSpawnPoints(spawnKey.getOrDefault("protectors", List.of())));
        this.killerSpawnPoints.addAll(convertSpawnPoints(spawnKey.getOrDefault("killers", List.of())));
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
