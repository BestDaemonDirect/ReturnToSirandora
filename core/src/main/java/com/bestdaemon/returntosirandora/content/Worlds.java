package com.bestdaemon.returntosirandora.content;

import java.util.HashMap;

import com.bestdaemon.returntosirandora.descriptions.WorldDescription;
import com.bestdaemon.utils.ULogs;
import com.bestdaemon.utils.UPath;

public class Worlds {
    public static WorldDescription FALLEN_GARDEN;
    public static WorldDescription CASTLE;

    // Main
    private static final HashMap<String, WorldDescription> WORLDS = new HashMap<>();
    private static final WorldDescription NULL_WORLD = new WorldDescription();

    public static void init() {
        FALLEN_GARDEN = register(new WorldDescription(UPath.meta("maps/fallen-garden.json")));
        CASTLE = register(new WorldDescription(UPath.meta("maps/castle.json")));
    }

    private static WorldDescription register(WorldDescription world) {
        if (world.isNull()){
            ULogs.warning(world + " is null! Check meta.");
            return world;
        }

        if (WORLDS.containsKey(world.getId())){
            ULogs.warning(world + " already exists.");
            return world;
        }


        WORLDS.put(world.getId(), world);

        return world;
    }

    public static WorldDescription get(String mapId) {
        return WORLDS.getOrDefault(mapId, NULL_WORLD);
    }
}
