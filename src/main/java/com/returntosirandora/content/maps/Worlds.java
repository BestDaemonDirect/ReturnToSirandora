package com.returntosirandora.content.maps;

import java.util.HashMap;

import com.returntosirandora.utils.ULogs;
import com.returntosirandora.utils.UPath;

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
        if (!world.isNull() || world.getId().equals("null")) {
            WORLDS.put(world.getId(), world);
        } else {
            ULogs.warning("World is null");
        }

        return world;
    }

    public static WorldDescription get(String mapId) {
        return WORLDS.getOrDefault(mapId, NULL_WORLD);
    }
}
