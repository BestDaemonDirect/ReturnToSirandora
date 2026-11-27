package com.bestdaemon.returntosirandora.character;

import com.bestdaemon.returntosirandora.character.ability.Ability;
import com.bestdaemon.returntosirandora.character.effects.Effect;
import com.bestdaemon.returntosirandora.character.systems.HealthSystem;
import com.bestdaemon.returntosirandora.character.systems.SpeedSystem;
import com.bestdaemon.returntosirandora.character.systems.StaminaSystem;
import com.bestdaemon.returntosirandora.descriptions.characters.CharacterDescription;
import com.bestdaemon.returntosirandora.entities.EntityContract;

public interface CharacterContract extends EntityContract {
    void setAnim(String animName);
    void setAnim(String animName, boolean ignoreAnim);

    CharacterDescription description();

    boolean isKiller();
    boolean isSurvival();
    boolean isProtector();

    boolean isMain();
    boolean isGhost();
    boolean isStunned();
    boolean isSprint();
    boolean isMoving();
    boolean canMoving();

    void setStun(boolean isStunned);
    void setGhost(boolean isGhost);

    void addEffect(Effect effect);

    HealthSystem getHealthSystem();
    SpeedSystem getSpeedSystem();
    StaminaSystem getStaminaSystem();

    Ability ability1();
    Ability ability2();
}
