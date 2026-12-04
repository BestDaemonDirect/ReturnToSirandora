package com.bestdaemon.returntosirandora.character;

import com.bestdaemon.returntosirandora.character.effects.Effect;
import com.bestdaemon.returntosirandora.character.systems.HealthSystem;
import com.bestdaemon.returntosirandora.character.systems.PercentSystem;
import com.bestdaemon.returntosirandora.character.systems.StaminaSystem;
import com.bestdaemon.returntosirandora.descriptions.characters.CharacterDescription;
import com.bestdaemon.returntosirandora.entities.EntityContract;
import com.bestdaemon.returntosirandora.graphics.CharacterView;
import com.bestdaemon.returntosirandora.world.WorldContract;

public interface CharacterContract extends EntityContract {
    CharacterDescription description();
    WorldContract world();
    CharacterView view();

    boolean isKiller();
    boolean isSurvival();
    boolean isProtector();

    boolean isMain();
    boolean isGhost();
    boolean isStunned();
    boolean isSprint();
    boolean isMoving();
    boolean canMoving();

    float speed();
    float currentSpeed();
    PercentSystem speedMod();

    void stop();
    void move(float x, float y);
    void sprint(boolean isShift);

    void setStun(boolean isStunned);
    void setGhost(boolean isGhost);

    void addEffect(Effect effect);

    HealthSystem getHealthSystem();
    StaminaSystem getStaminaSystem();
}
