package com.bestdaemon.returntosirandora.characters.defenition;

import com.badlogic.gdx.files.FileHandle;
import com.bestdaemon.utils.Johnson;

public class CharacterAbilityDescription {
    
    private boolean isNull = false;

    private String chrId;
    private String abilityId;
    private final int chrWhichAbility;

    private String iconKey = "";
    private final String name;
    private final String description;
    private final int coolDown;

    public CharacterAbilityDescription() {
        this.isNull = true;
        this.chrWhichAbility = -1;

        this.name = "NULL ABILITY";
        this.description = "Null Description";
        this.coolDown = 999;
    }

    public CharacterAbilityDescription(String stubChrId, int whichAbility) {

        this.chrId = stubChrId;
        this.chrWhichAbility = whichAbility;

        this.abilityId = this.chrId + "-" + this.chrWhichAbility;

        this.name = "UNNAMED: " + stubChrId + " = " + whichAbility;
        this.description = "";
        this.coolDown = 999;

    }

    public CharacterAbilityDescription(FileHandle jsonMetaPath) {
        Johnson jsonMeta = new Johnson(jsonMetaPath);

        this.chrId = jsonMeta.getStr("ref.chrId");
        this.chrWhichAbility = jsonMeta.getInt("ref.whichAbility", -1);

        this.abilityId = this.chrId + "-" + this.chrWhichAbility;

        this.iconKey = jsonMeta.getStr("path.icon");
        this.name = jsonMeta.getStr("name", "UNNAMED ABILITY");
        this.description = jsonMeta.getStr("desc", "Description");
        this.coolDown = jsonMeta.getInt("attribute.coolDown", 999);
    }

    public boolean isNull() {
        return isNull;
    }

    public String getChrId() {
        return chrId;
    }

    public int getWhichAbility() {
        return chrWhichAbility;
    }

    public String getId() {
        return abilityId;
    }

    public String getIconKey() {
        return iconKey;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public int getCoolDown() {
        return coolDown;
    }

    @Override
    public String toString() {
        return "<" + name + " - " + abilityId + ">";
    }

}
