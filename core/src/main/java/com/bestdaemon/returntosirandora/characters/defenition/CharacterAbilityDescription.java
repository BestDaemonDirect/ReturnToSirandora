package com.bestdaemon.returntosirandora.characters.defenition;

import com.badlogic.gdx.files.FileHandle;
import com.bestdaemon.returntosirandora.content.ContentPaths;
import com.bestdaemon.returntosirandora.game.interfaces.Description;
import com.bestdaemon.utils.JsonUtils;

public class CharacterAbilityDescription extends Description{
    private String chrId;
    private String abilityId;
    private int chrWhichAbility;

    private String iconKey = ContentPaths.STRING_DEFAULT_ABILITY_ICON_ID;

    private final String name;

    private String description = "";
    private int coolDown = 999;

    public CharacterAbilityDescription() {
        super(true);
        this.chrWhichAbility = -1;

        this.name = "NULL ABILITY";
        
    }

    public CharacterAbilityDescription(String stubChrId, int whichAbility) {
        super(false);

        this.chrId = stubChrId;
        this.chrWhichAbility = whichAbility;

        this.abilityId = this.chrId + "-" + this.chrWhichAbility;

        this.name = "UNNAMED: " + stubChrId + " = " + whichAbility;
    

    }

    public CharacterAbilityDescription(FileHandle jsonMetaPath) {
        super(false);
        
        JsonUtils jsonMeta = new JsonUtils(jsonMetaPath);

        this.chrId = jsonMeta.getStr("ref.chrId");
        this.chrWhichAbility = jsonMeta.getInt("ref.whichAbility", -1);

        this.abilityId = this.chrId + "-" + this.chrWhichAbility;

        this.iconKey = jsonMeta.getStr("path.icon", ContentPaths.STRING_DEFAULT_ABILITY_ICON_ID);
        this.name = jsonMeta.getStr("name", "UNNAMED ABILITY");
        this.description = jsonMeta.getStr("desc", "Description");
        this.coolDown = jsonMeta.getInt("attribute.coolDown", 999);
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
