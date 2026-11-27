package com.bestdaemon.returntosirandora.world;


import com.badlogic.gdx.physics.box2d.World;
import com.badlogic.gdx.utils.Array;
import com.bestdaemon.returntosirandora.character.Character;
import com.bestdaemon.returntosirandora.descriptions.WorldDescription;
import games.pixscape.runtime.api.PixscapeAPI;

public interface WorldContract {
    WorldDescription description();
    Array<Character> characters();

    float ppm();
    PixscapeAPI api();
    World worldBox2D();
}
