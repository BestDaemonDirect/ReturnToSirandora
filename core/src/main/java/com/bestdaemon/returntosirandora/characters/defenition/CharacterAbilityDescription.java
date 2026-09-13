package com.bestdaemon.returntosirandora.characters.defenition;

import com.badlogic.gdx.files.FileHandle;
import com.bestdaemon.returntosirandora.utils.Johnson;

public class CharacterAbilityDescription {
    private static int count = 0;
    private final int abilityId;

    private boolean isNull = false;

    private String chrId;
    private final int chrWhichAbility;

    private String iconPath = "";
    private final String name;
    private final String description;
    private final int coolDown;

    public CharacterAbilityDescription() {
        this.abilityId = -1;
        this.isNull = true;
        this.chrWhichAbility = -1;

        this.name = "NULL ABILITY";
        this.description = "Null Description";
        this.coolDown = 999;
    }

    public CharacterAbilityDescription(String stubChrId, int whichAbility) {
        this.abilityId = count++;

        this.chrId = stubChrId;
        this.chrWhichAbility = whichAbility;

        this.name = "UNNAMED: " + stubChrId + " " + whichAbility;
        this.description = "";
        this.coolDown = 999;

    }

    public CharacterAbilityDescription(FileHandle jsonMetaPath) {
        this.abilityId = count++;

        Johnson jsonMeta = new Johnson(jsonMetaPath);

        this.chrId = jsonMeta.getStr("ref.chrId");
        this.chrWhichAbility = jsonMeta.getInt("ref.whichAbility", -1);

        this.iconPath = jsonMeta.getStr("path.icon");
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

    public int getId() {
        return abilityId;
    }

    public String getIconPath() {
        return iconPath;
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
