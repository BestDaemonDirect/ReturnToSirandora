package com.returntosirandora.characters.defenition;

import java.util.List;

import com.badlogic.gdx.files.FileHandle;
import com.returntosirandora.characters.enums.CharacterRarity;
import com.returntosirandora.characters.enums.CharacterClass;
import com.returntosirandora.characters.enums.CharacterType;
import com.returntosirandora.content.titles.Title;
import com.returntosirandora.json.Johnson;

import java.util.ArrayList;

public class CharacterDescription {
    private boolean isNull = false;

    private String chrId;

    private Title chrTitle;
    private List<CharacterSkinDescription> chrSkins = new ArrayList<>();
    private CharacterAbilityDescription ability1;
    private CharacterAbilityDescription ability2;

    private String chrName;
    private String chrDescription;

    private String chrChaseThemePath;
    private String chrPortraitPath;
    private String chrAtlasPath;

    private int chrHealth = 0;
    private int chrSpeed = 0;
    private int chrSpeedUp = 0;
    private int chrStamina = 0;

    private CharacterClass chrClass = CharacterClass.UNDEFINED;
    private CharacterType chrType = CharacterType.NOT_ANYBODY;
    private CharacterRarity chrRarity = CharacterRarity.COMMON;

    public CharacterDescription() {
        this.isNull = true;

        this.chrName = "NULL CHARACTER";
        this.chrDescription = "Null";
    }

    public CharacterDescription(String stubId) {
        this.chrId = stubId;
        this.chrName = this.chrDescription = stubId.toUpperCase();

    }

    public CharacterDescription(FileHandle jsonMetaPath) {
        Johnson jsonMeta = new Johnson(jsonMetaPath);

        // Basic
        this.chrId = jsonMeta.get("chrId", String.class);
        this.chrName = jsonMeta.get("name", String.class, "NOT NULL CHARACTER");
        this.chrDescription = jsonMeta.get("desc", String.class, "Undefined");

        this.chrType = jsonMeta.get("type", CharacterType.class, CharacterType.NOT_ANYBODY);
        this.chrClass = jsonMeta.get("class", CharacterClass.class, CharacterClass.UNDEFINED);
        this.chrRarity = jsonMeta.get("rarity", CharacterRarity.class, CharacterRarity.COMMON);

        // Assets
        this.chrAtlasPath = jsonMeta.get("path.atlas", String.class);
        this.chrPortraitPath = jsonMeta.get("path.portrait", String.class);
        this.chrChaseThemePath = jsonMeta.get("path.chaseTheme", String.class);

        // Attribute
        this.chrHealth = jsonMeta.get("attribute.health", Integer.class, 0);
        this.chrSpeed = jsonMeta.get("attribute.speed", Integer.class, 0);
        this.chrSpeedUp = jsonMeta.get("attribute.speedUp", Integer.class, 0);
        this.chrStamina = jsonMeta.get("attribute.stamina", Integer.class, 0);

    }

    // Getters and setters
    public boolean isKiller() {
        return chrType == CharacterType.KILLER;
    }

    public boolean isSurvival() {
        return chrType == CharacterType.SURVIVAL;
    }

    public boolean isProtector() {
        return chrType == CharacterType.PROTECTOR;
    }

    public boolean isNull() {
        return isNull;
    }

    public String getId() {
        return chrId;
    }

    public String getName() {
        return chrName;
    }

    public String getDescription() {
        return chrDescription;
    }

    public int getHealth() {
        return chrHealth;
    }

    public int getSpeed() {
        return chrSpeed;
    }

    public int getSpeedUp() {
        return chrSpeedUp;
    }

    public int getStamina() {
        return chrStamina;
    }

    public CharacterClass getClassCharacter() {
        return chrClass;
    }

    public CharacterType getTypeCharacter() {
        return chrType;
    }

    public CharacterRarity getRarity() {
        return chrRarity;
    }

    public String getPortraitPath() {
        return chrPortraitPath;
    }

    public String getAtlasPath() {
        return chrAtlasPath;
    }

    public String getChaseThemePath() {
        return chrChaseThemePath;
    }

    public List<CharacterSkinDescription> getSkins() {
        return chrSkins;
    }

    public Title getTitle() {
        return chrTitle;
    }

    public void setTitle(Title title) {
        this.chrTitle = title;
    }

    public CharacterAbilityDescription getAbility1() {
        return ability1;
    }

    public CharacterAbilityDescription getAbility2() {
        return ability2;
    }

    public void setAbility1(CharacterAbilityDescription ability1) {
        this.ability1 = ability1;
    }

    public void setAbility2(CharacterAbilityDescription ability2) {
        this.ability2 = ability2;
    }

    public String toString() {
        return "<" + chrName + " - " + chrId + ">";
    }

}
