package com.bestdaemon.returntosirandora.characters.defenition;


import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.JsonValue;
import com.badlogic.gdx.utils.ObjectMap;

import com.bestdaemon.returntosirandora.characters.enums.CharacterClass;
import com.bestdaemon.returntosirandora.characters.enums.CharacterRarity;
import com.bestdaemon.returntosirandora.characters.enums.CharacterType;
import com.bestdaemon.returntosirandora.content.ContentPaths;
import com.bestdaemon.returntosirandora.content.titles.Title;
import com.bestdaemon.returntosirandora.game.RTSDescription;
import com.bestdaemon.utils.JsonUtils;

public class CharacterDescription extends RTSDescription{

    // Title
    private String chrTitle;

    // Skins
    private final Array<CharacterSkinDescription> chrSkins = new Array<>();

    // Custom animation
    private final Array<ObjectMap<String, Object>> chrAnimations = new Array<>();

    // Ability
    private final CharacterAbilityDescription NULL_ABILITY = new CharacterAbilityDescription(
            "Null",
            "...",
            ContentPaths.STRING_DEFAULT_ABILITY_ICON_ID,
            999);

    private CharacterAbilityDescription chrAbility1;
    private CharacterAbilityDescription chrAbility2;

    // Info
    private String chrId;
    private String chrName = "Bro its Null...";
    private String chrDescription = "...";

    // Content
    private String chrChaseThemePath = ContentPaths.STRING_NULL_MUSIC;
    private String chrPortraitPath = ContentPaths.STRING_DEFAULT_PORTRAIT_ID;
    private String chrAtlasPath = ContentPaths.STRING_DEFAULT_ATLAS;



    // Render
    private int chrRenderWidth = 128;
    private int chrRenderHeight = 128;
    private boolean chrInversedFlipX;

    // Attribute
    private int chrHealth = 100;
    private int chrSpeed = 100;
    private int chrStamina = 100;
    private int chrStaminaDrain = 25;
    private int chrStaminaRegen = 15;

    // Types
    private CharacterClass chrClass = CharacterClass.UNDEFINED;
    private CharacterType chrType = CharacterType.NOT_ANYBODY;
    private CharacterRarity chrRarity = CharacterRarity.COMMON;

    public CharacterDescription() {
        super(true);

    }

    public CharacterDescription(String stubId) {
        super(false);

        this.chrId = stubId;
        this.chrName = this.chrDescription = stubId.toUpperCase();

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
        chrDescription = jsonMeta.getStr("desc", "...");

        // Types
        chrType = jsonMeta.getEnum("type", CharacterType.class, CharacterType.NOT_ANYBODY);
        chrClass = jsonMeta.getEnum("class", CharacterClass.class, CharacterClass.UNDEFINED);
        chrRarity = jsonMeta.getEnum("rarity", CharacterRarity.class, CharacterRarity.COMMON);

        // Assets
        chrAtlasPath = jsonMeta.getStr("path.atlas", ContentPaths.STRING_DEFAULT_ATLAS);
        chrPortraitPath = jsonMeta.getStr("path.portrait", ContentPaths.STRING_DEFAULT_PORTRAIT_ID);
        chrChaseThemePath = jsonMeta.getStr("path.chaseTheme", ContentPaths.STRING_NULL_MUSIC);

        // Title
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
        chrInversedFlipX = jsonMeta.getBool("render.flipX", false);

        // Attribute
        chrHealth = jsonMeta.getInt("attribute.health", chrType == CharacterType.KILLER ? 9999 : 1000);

        chrSpeed = jsonMeta.getInt("attribute.speed", 100);
        chrStamina = jsonMeta.getInt("attribute.stamina", 100);
        chrStaminaDrain = jsonMeta.getInt("attribute.staminaDrain", 25);
        chrStaminaRegen = jsonMeta.getInt("attribute.staminaRegen", 15);

    }


    // Skins
    private void readSkinsListDict(JsonValue value){
        if (value == null || !value.isArray()){
            return;
        }

        for (JsonValue skins : value){
            String name = skins.getString("name", "Unnamed #0");
            String atlasPath = skins.getString("atlasPath", ContentPaths.STRING_DEFAULT_ATLAS);
            int cost = skins.getInt("cost", 0);

            chrSkins.add(new CharacterSkinDescription(name, atlasPath, cost));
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
            ObjectMap<String, Object> map = new ObjectMap<>();

            map.put("name", animation.getString("name", "null"));
            map.put("atlasName", animation.getString("atlasName", "null"));
            map.put("dur", animation.getFloat("dur", 0.1f));
            map.put("loop", animation.getBoolean("loop", true));

            chrAnimations.add(map);
        }

    }




    // Roles
    public boolean isKiller() {return chrType == CharacterType.KILLER;}
    public boolean isSurvival() {return chrType == CharacterType.SURVIVAL;}
    public boolean isProtector() {return chrType == CharacterType.PROTECTOR;}


    // Meta
    public String getId() {return chrId;}

    public String getName() {return chrName;}

    public String getDescription() {return chrDescription;}


    // Render
    public int getRenderWidth(){return chrRenderWidth;}
    public int getRenderHeight(){return chrRenderHeight;}
    public boolean isInversedFlipX(){return chrInversedFlipX;}



    // Attribute
    public int getHealth() {return chrHealth;}

    public int getSpeed() {return chrSpeed;}

    public int getStamina() {return chrStamina;}

    public int getStaminaDrain(){return chrStaminaDrain;}

    public int getStaminaRegen(){return chrStaminaRegen;}

    // Properties
    public CharacterClass getClassCharacter() {return chrClass;}

    public CharacterType getTypeCharacter() {return chrType;}

    public CharacterRarity getRarity() {return chrRarity;}

    // Assets
    public String getPortraitId() {return chrPortraitPath;}

    public String getAtlasPath() {return chrAtlasPath;}

    public String getChaseThemePath() {return chrChaseThemePath;}

    public Array<ObjectMap<String, Object>> getAnimations(){ return chrAnimations;}

    // Skins
    public Array<CharacterSkinDescription> getSkins() {return chrSkins;}


    // Title
    public String getTitle() {return chrTitle;}



    // Ability
    public CharacterAbilityDescription getAbility1() {return chrAbility1;}
    public CharacterAbilityDescription getAbility2() {return chrAbility2;}



    @Override
    public String toString() {
        return "<" + chrName + " - " + chrId + ">";
    }

}
