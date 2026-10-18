package com.bestdaemon.returntosirandora.world;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.IntMap;
import com.bestdaemon.returntosirandora.world.entities.Entity;

public class SpatialHash<T extends Entity> {

    public static final int DEFAULT_SIZE = 640;

    private final int cellSize;

    private final IntMap<Array<T>> hashGrid = new IntMap<>();

    private final Array<T> tempList = new Array<>();


    public SpatialHash(){
        this(DEFAULT_SIZE);
    }

    public SpatialHash(int cellSize){
        this.cellSize = cellSize;
    }

    public int getId(float x, float y){
        int cellX = MathUtils.floor(x / cellSize);
        int cellY = MathUtils.floor(y / cellSize);

        return 31 * cellX + cellY;
    }


    public void putEntity(T object){
        int gridId = getId(object.getX(), object.getY());

        Array<T> oList = hashGrid.get(gridId); // Get List

        // Create new one if not exists
        if (oList == null){
            oList = new Array<>();

            oList.add(object);

            hashGrid.put(gridId, oList);

        } else {
            // We have oList
            if (!oList.contains(object, true)){
                oList.add(object);
            }
        }
    }


    public Array<T> getEntities(float x, float y, int radius){
        tempList.clear();


        int cellX = MathUtils.floor(x / cellSize);
        int cellY = MathUtils.floor(y / cellSize);

        for (int dx = -radius; dx <= radius; dx++) {
            for (int dy = -radius; dy <= radius; dy++) {
                int gridId = 31 * (cellX + dx) + (cellY + dy);

                Array<T> oList = hashGrid.get(gridId);

                if (oList != null) {
                    for (T object : oList) {
                        if (!tempList.contains(object, true)) {
                            tempList.add(object);
                        }
                    }
                }
            }
        }


        return tempList;
    }


}
