package com.bestdaemon.returntosirandora.descriptions.characters;

import com.badlogic.gdx.utils.JsonValue;

public class CharacterAnimationDescription {
    public String name;
    public String atlasName;
    public float duration;
    public boolean loop;

    public CharacterAnimationDescription(JsonValue json) {
        name = json.getString("name", "null");
        atlasName = json.getString("atlasName", "null");
        duration = json.getFloat("dur", 0.1f);
        loop = json.getBoolean("loop", true);
    }
}
