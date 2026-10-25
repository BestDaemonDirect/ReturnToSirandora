package com.bestdaemon.returntosirandora.descriptions.characters;

import com.bestdaemon.returntosirandora.descriptions.Description;

public class CharacterAbilityDescription extends Description {

    private final String iconKey;

    private final String abilityName;

    private final String abilityDesc;

    private final int coolDown;

    public CharacterAbilityDescription(String abilityName, String abilityDesc, String iconKey, int coolDown){
        this(abilityName, abilityDesc, iconKey, coolDown, false);
    }


    public CharacterAbilityDescription(String abilityName, String abilityDesc, String iconKey, int coolDown, boolean isNull){
        super(isNull);

        this.abilityName = abilityName;
        this.abilityDesc = abilityDesc;

        this.iconKey = iconKey;
        this.coolDown = coolDown;
    }



    public String getIconKey() {
        return iconKey;
    }

    public String getName() {
        return abilityName;
    }

    public String getDesc() {
        return abilityDesc;
    }

    public int getCoolDown() {
        return coolDown;
    }

    @Override
    public String toString() {
        return "<" + abilityName + ">";
    }

}
