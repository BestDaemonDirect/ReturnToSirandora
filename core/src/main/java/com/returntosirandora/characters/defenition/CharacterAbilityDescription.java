package com.returntosirandora.characters.defenition;

import com.badlogic.gdx.files.FileHandle;
import com.returntosirandora.json.Johnson;

public class CharacterAbilityDescription {
    private static int count = 0;
    private final int abilityId;

    private boolean isNull = false;

    private String chrId;
    private int chrWhichAbility;

    private String iconPath;
    private String name;
    private String description;
    private int coolDown;

    public CharacterAbilityDescription() {
        this.abilityId = -1;
        this.isNull = true;
        this.chrWhichAbility = -1;

        this.name = "NULL ABILITY";
        this.description = "Null Description";
        this.coolDown = 1;
    }

    public CharacterAbilityDescription(String stubChrId, int whichAbility) {
        this.abilityId = count++;

        this.chrId = stubChrId;
        this.chrWhichAbility = whichAbility;

        this.name = "UNNAMED: " + stubChrId + " " + whichAbility;
        this.description = "";
        this.coolDown = 1;

    }

    public CharacterAbilityDescription(FileHandle jsonMetaPath) {
        this.abilityId = count++;

        Johnson jsonMeta = new Johnson(jsonMetaPath);

        this.chrId = jsonMeta.get("ref.chrId", String.class);
        this.chrWhichAbility = jsonMeta.get("ref.whichAbility", Integer.class, -1);

        this.iconPath = jsonMeta.get("path.icon", String.class);
        this.name = jsonMeta.get("name", String.class, "UNNAMED ABILITY");
        this.description = jsonMeta.get("desc", String.class, "Description");
        this.coolDown = jsonMeta.get("attribute.coolDown", Integer.class, 1);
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

    public String toString() {
        return "<" + name + " - " + abilityId + ">";
    }

}
