package com.bestdaemon.returntosirandora.descriptions.characters;

import com.bestdaemon.returntosirandora.descriptions.Description;

public class AbilityDescription extends Description {

    private String iconKey = "abilityUndefined";


    private final String abilityName;
    private final String abilityDesc;

    private final float coolDown;
    private final float timeOut;

    public static final AbilityDescription NULL_ABILITY = new AbilityDescription();
    public static final String DEFAULT_CLASS = "com.bestdaemon.returntosirandora.character.ability.Ability";

    public AbilityDescription(){
        super(true);

        abilityName = "Null";
        abilityDesc = "...";

        coolDown = 99;
        timeOut = 1;
    }

    public AbilityDescription(String abilityName, String abilityDesc, String iconKey, float coolDown, float timeOut){
        super(false);

        this.abilityName = abilityName;
        this.abilityDesc = abilityDesc;

        this.iconKey = iconKey;
        this.coolDown = coolDown;
        this.timeOut = timeOut;
    }



    public String iconKey() {
        return iconKey;
    }

    public String getName() {
        return abilityName;
    }
    public String getDesc() {
        return abilityDesc;
    }

    public float coolDown() {
        return coolDown;
    }
    public float timeOut(){return timeOut;}

    @Override
    public String toString() {
        return "<" + abilityName + ">";
    }


    public enum AbilityType{
        BUTTON,
        COMBAT
    }

}
