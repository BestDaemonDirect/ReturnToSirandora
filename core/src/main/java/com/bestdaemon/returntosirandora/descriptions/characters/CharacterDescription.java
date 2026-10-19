package com.bestdaemon.returntosirandora.descriptions.characters;


import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.JsonValue;

import com.bestdaemon.returntosirandora.descriptions.characters.CharacterSkinDescription.SkinRarity;
import com.bestdaemon.returntosirandora.content.ContentPaths;
import com.bestdaemon.returntosirandora.game.RTSDescription;
import com.bestdaemon.utils.JsonUtils;

public class CharacterDescription extends RTSDescription{

    // TitleDescription
    private String chrTitle;

    // Skins
    private final Array<CharacterSkinDescription> chrSkins = new Array<>();

    // Custom animation
    private final Array<CharacterAnimationDescription> chrAnimations = new Array<>();

    // Ability
    private final CharacterAbilityDescription NULL_ABILITY = new CharacterAbilityDescription(
            "Null", "...", ContentPaths.STRING_DEFAULT_ABILITY_ICON_ID,
            999, true);

    private CharacterAbilityDescription chrAbility1;
    private CharacterAbilityDescription chrAbility2;

    // Info
    private String chrId;
    private String chrName = "Bro its Null...";
    private String chrDesc = "...";

    // Content
    private String chrSaveThemePath = ContentPaths.STRING_NULL_MUSIC;
    private String chrLastThemePath = ContentPaths.STRING_NULL_MUSIC;
    private String chrChaseThemePath = ContentPaths.STRING_NULL_MUSIC;
    private String chrPortraitPath = ContentPaths.STRING_DEFAULT_PORTRAIT_ID;
    private String chrAtlasPath = ContentPaths.STRING_DEFAULT_ATLAS;



    // Render
    private int chrOffsetX = 0;
    private int chrOffsetY = 0;
    private int chrRenderWidth = 128;
    private int chrRenderHeight = 128;
    private boolean chrInversedFlipX;

    // Attribute
    private int chrHealth = 100;
    private int chrSpeed = 100;
    private int chrStamina = 100;
    private int chrStaminaDrain = 25;
    private int chrStaminaRegen = 15;

    private int chrChaseDistance = 1500;

    // Types
    private CharacterClass chrClass = CharacterClass.NONE;
    private CharacterRole chrRole = CharacterRole.NONE;
    private CharacterRarity chrRarity = CharacterRarity.COMMON;

    public CharacterDescription() {
        super(true);

        chrAbility1 = NULL_ABILITY;
        chrAbility2 = NULL_ABILITY;

    }

    public CharacterDescription(String stubId) {
        super(false);

        this.chrId = stubId;
        this.chrName = this.chrDesc = stubId.toUpperCase();

    }

    public CharacterDescription(FileHandle jsonMetaPath) {
        super(false);
        
        JsonUtils jsonMeta = new JsonUtils(jsonMetaPath);

        // Basic
        chrId = jsonMeta.getStr("chrId");

        // If null then null!
        if (chrId == null){
            isNull = true;
        }

        // Names
        chrName = jsonMeta.getStr("name", "Base Character");
        chrDesc = jsonMeta.getStr("desc", "...");

        // Role - Class - Rarity
        chrRole = getEnum(jsonMeta.getStr("type"), CharacterRole.class, CharacterRole.NONE);
        chrClass = getEnum(jsonMeta.getStr("class"), CharacterClass.class, CharacterClass.NONE);
        chrRarity = getEnum(jsonMeta.getStr("rarity"), CharacterRarity.class, CharacterRarity.COMMON);

        // Assets
        chrAtlasPath = jsonMeta.getStr("path.atlas", ContentPaths.STRING_DEFAULT_ATLAS);
        chrPortraitPath = jsonMeta.getStr("path.portrait", ContentPaths.STRING_DEFAULT_PORTRAIT_ID);

        chrChaseThemePath = jsonMeta.getStr("path.chaseTheme", ContentPaths.STRING_NULL_MUSIC);
        chrLastThemePath = jsonMeta.getStr("path.lpsTheme", ContentPaths.STRING_NULL_MUSIC);
        chrSaveThemePath = jsonMeta.getStr("path.saveTheme", ContentPaths.STRING_NULL_MUSIC);

        // TitleDescription
        chrTitle = jsonMeta.getStr("title");

        // Animation
        readAnimationListDict(jsonMeta.getValue("path.anim"));

        // Skins
        readSkinsListDict(jsonMeta.getValue("content.skins"));

        // Abilities
        readAbilityOneTwo(jsonMeta.getValue("content.abilities"));
  
        // Render
        chrRenderWidth = jsonMeta.getInt("render.width", 128);
        chrRenderHeight = jsonMeta.getInt("render.height", 128);
        chrOffsetX = jsonMeta.getInt("render.offsetX", 0);
        chrOffsetY = jsonMeta.getInt("render.offsetY", 0);

        chrInversedFlipX = jsonMeta.getBool("render.flipX", false);

        // Attribute
        chrChaseDistance = jsonMeta.getInt("attribute.chaseDistance", 1500);
        chrHealth = jsonMeta.getInt("attribute.health", chrRole == CharacterRole.KILLER ? 9999 : 1000);

        chrSpeed = jsonMeta.getInt("attribute.speed", 100);
        chrStamina = jsonMeta.getInt("attribute.stamina", 100);
        chrStaminaDrain = jsonMeta.getInt("attribute.staminaDrain", 25);
        chrStaminaRegen = jsonMeta.getInt("attribute.staminaRegen", 15);

    }


    // Enum util
    private <T extends Enum<T>> T getEnum(String name, Class<T> enumClass, T defaultValue){
        if (name == null){
            return defaultValue;
        }

        try {
            return Enum.valueOf(enumClass, name);
        } catch (IllegalArgumentException exc){
            return defaultValue;
        }
    }


    // Skins
    private void readSkinsListDict(JsonValue value){
        if (value == null || !value.isArray()){
            return;
        }

        for (JsonValue skins : value){
            if (!skins.isObject())
                continue;

            String name = skins.getString("name", "Unnamed");
            String atlasPath = skins.getString("atlasPath", ContentPaths.STRING_DEFAULT_ATLAS);
            int cost = skins.getInt("cost", 0);

            SkinRarity rarity = getEnum(skins.getString("rarity", "NONE"), SkinRarity.class, SkinRarity.NONE);

            chrSkins.add(new CharacterSkinDescription(name, atlasPath, cost, rarity));
        }
    }

    // Abilities
    private void readAbilityOneTwo(JsonValue value) {
        if (value == null || !value.isObject()) {
            return;
        }

        chrAbility1 = readAbility(value.get("ability1"));
        chrAbility2 = readAbility(value.get("ability2"));
    }

    private CharacterAbilityDescription readAbility(JsonValue ability) {
        if (ability == null || !ability.isObject()) {
            return NULL_ABILITY;
        }

        String name = ability.getString("name", "Unnamed");
        String desc = ability.getString("desc", "...");
        String iconKey = ability.getString("path.icon", ContentPaths.STRING_DEFAULT_ABILITY_ICON_ID);
        int coolDown = ability.getInt("attribute.coolDown", 999);

        return new CharacterAbilityDescription(name, desc, iconKey, coolDown);
    }

    // Animation
    private void readAnimationListDict(JsonValue value){
        if (value == null || !value.isArray()) {
            return;
        }

        for (JsonValue animation : value) {
            if (!animation.isObject())
                continue;

            chrAnimations.add(new CharacterAnimationDescription(animation));
        }

    }




    // Roles
    public boolean isKiller() {return chrRole == CharacterRole.KILLER;}
    public boolean isSurvival() {return chrRole == CharacterRole.SURVIVAL;}
    public boolean isProtector() {return chrRole == CharacterRole.PROTECTOR;}


    // Meta
    public String getId() {return chrId;}

    public String getName() {return chrName;}

    public String getDesc() {return chrDesc;}


    // Render
    public int getOffsetX(){return chrOffsetX;}
    public int getOffsetY(){return chrOffsetY;}

    public int getRenderWidth(){return chrRenderWidth;}
    public int getRenderHeight(){return chrRenderHeight;}
    public boolean isInversedFlipX(){return chrInversedFlipX;}



    // Attribute
    public int getChaseDistance(){ return chrChaseDistance;}

    public int getHealth() {return chrHealth;}

    public int getSpeed() {return chrSpeed;}

    public int getStamina() {return chrStamina;}

    public int getStaminaDrain(){return chrStaminaDrain;}

    public int getStaminaRegen(){return chrStaminaRegen;}

    // Properties
    public CharacterClass getCharacterClass() {return chrClass;}

    public CharacterRole getRole() {return chrRole;}

    public CharacterRarity getRarity() {return chrRarity;}

    // Assets
    public String getPortraitId() {return chrPortraitPath;}

    public String getAtlasPath() {return chrAtlasPath;}

    public String getChaseThemePath() {return chrChaseThemePath;}
    public String getSaveThemePath(){return chrSaveThemePath;}
    public String getLastThemePath(){return chrLastThemePath;}

    public Array<CharacterAnimationDescription> getAnimations(){ return chrAnimations;}

    // Skins
    public Array<CharacterSkinDescription> getSkins() {return chrSkins;}


    // TitleDescription
    public String getTitle() {return chrTitle;}



    // Ability
    public CharacterAbilityDescription getAbility1() {return chrAbility1;}
    public CharacterAbilityDescription getAbility2() {return chrAbility2;}



    @Override
    public String toString() {
        return "<" + chrName + " - " + chrId + ">";
    }

    public enum CharacterClass {
        NONE,
        AMBUSHER,
        ASSASSIN,

        MARKSMAN,
        CONTROLLER,
        TRICKSTER,
        SUPPORT,
        TANK

    }

    public enum CharacterRarity{
        COMMON,
        RARE,
        EPIC,
        LEGENDARY
    }

    public enum CharacterRole{
        NONE,
        SURVIVAL,
        KILLER,
        PROTECTOR
    }

}
