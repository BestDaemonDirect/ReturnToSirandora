package com.bestdaemon.returntosirandora.world;


import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.World;
import com.bestdaemon.returntosirandora.character.CharacterContract;
import com.bestdaemon.returntosirandora.character.combat.CombatAttack;
import com.bestdaemon.returntosirandora.descriptions.WorldDescription;
import games.pixscape.runtime.api.PixscapeAPI;

public interface WorldContract {
    WorldDescription description();

    float ppm();
    PixscapeAPI api();

    World physics();

    void addAttack(CombatAttack p);
    CharacterContract findCharacter(Body body);
}
