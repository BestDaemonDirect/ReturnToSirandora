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
import com.bestdaemon.returntosirandora.game.interfaces.Description;
import com.bestdaemon.utils.JsonUtils;

public class CharacterDescription extends Description{

    // Title
    private Title chrTitle;

    // Skins
    private final Array<CharacterSkinDescription> chrSkins = new Array<>();

    // Ability
    private CharacterAbilityDescription ability1;
    private CharacterAbilityDescription ability2;

    // Info
    private String chrId;
    private final String chrName;
    private final String chrDescription;

    // Content
    private String chrChaseThemePath = ContentPaths.STRING_NULL_MUSIC;
    private String chrPortraitPath = ContentPaths.STRING_DEFAULT_PORTRAIT_ID;
    private String chrAtlasPath = ContentPaths.STRING_DEFAULT_ATLAS;

    private Array<ObjectMap<String, Object>> chrAnimations;

    // Render
    private int chrRenderWidth;
    private int chrRenderHeight;
    private boolean chrInversedFlipX;

    // Attribute
    private int chrHealth;
    private int chrSpeed;
    private int chrStamina;
    private int chrStaminaDrain;
    private int chrStaminaRegen;

    // Types
    private CharacterClass chrClass = CharacterClass.UNDEFINED;
    private CharacterType chrType = CharacterType.NOT_ANYBODY;
    private CharacterRarity chrRarity = CharacterRarity.COMMON;

    public CharacterDescription() {
        super(true);

        this.chrName = "NULL CHARACTER";
        this.chrDescription = "Null";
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
        this.chrId = jsonMeta.getStr("chrId");

        if (this.chrId == null){
            this.isNull = true;
        }

        this.chrName = jsonMeta.getStr("name", "Base Character");
        this.chrDescription = jsonMeta.getStr("desc", "Description");

        // Types
        this.chrType = jsonMeta.getEnum("type", CharacterType.class, CharacterType.NOT_ANYBODY);
        this.chrClass = jsonMeta.getEnum("class", CharacterClass.class, CharacterClass.UNDEFINED);
        this.chrRarity = jsonMeta.getEnum("rarity", CharacterRarity.class, CharacterRarity.COMMON);

        // Assets
        this.chrAtlasPath = jsonMeta.getStr("path.atlas", ContentPaths.STRING_DEFAULT_ATLAS);
        this.chrPortraitPath = jsonMeta.getStr("path.portrait", ContentPaths.STRING_DEFAULT_PORTRAIT_ID);
        this.chrChaseThemePath = jsonMeta.getStr("path.chaseTheme", ContentPaths.STRING_NULL_MUSIC);

        this.chrAnimations = readAnimationListDict(jsonMeta.getValue("path.anim"));
  
        // Render
        this.chrRenderWidth = jsonMeta.getInt("render.width", 128);
        this.chrRenderHeight = jsonMeta.getInt("render.height", 128);
        this.chrInversedFlipX = jsonMeta.getBool("render.flipX", false);

        // Attribute
        if (this.chrType == CharacterType.KILLER){
            this.chrHealth = 9999;
        } else {
            this.chrHealth = jsonMeta.getInt("attribute.health", 1000);
        }
        
        this.chrSpeed = jsonMeta.getInt("attribute.speed", 100);
        this.chrStamina = jsonMeta.getInt("attribute.stamina", 100);
        this.chrStaminaDrain = jsonMeta.getInt("attribute.staminaDrain", 25);
        this.chrStaminaRegen = jsonMeta.getInt("attribute.staminaRegen", 15);

    }


    private Array<ObjectMap<String, Object>> readAnimationListDict(JsonValue value){
        Array<ObjectMap<String, Object>> animations = new Array<>();

        if (value == null || !value.isArray()) {
            return animations;
        }

        for (JsonValue animation : value) {
            ObjectMap<String, Object> map = new ObjectMap<>();

            map.put("name", animation.getString("name", "null"));
            map.put("atlasName", animation.getString("atlasName", "null"));
            map.put("dur", animation.getFloat("dur", 0.1f));
            map.put("loop", animation.getBoolean("loop", true));

            animations.add(map);
        }

        return animations;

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
    public Title getTitle() {return chrTitle;}

    public void setTitle(Title title) {chrTitle = title;}


    // Ability
    public CharacterAbilityDescription getAbility1() {return ability1;}
    public CharacterAbilityDescription getAbility2() {return ability2;}

    public void setAbility1(CharacterAbilityDescription ability1) {this.ability1 = ability1;}
    public void setAbility2(CharacterAbilityDescription ability2) {this.ability2 = ability2;}


    

    @Override
    public String toString() {
        return "<" + chrName + " - " + chrId + ">";
    }

}
