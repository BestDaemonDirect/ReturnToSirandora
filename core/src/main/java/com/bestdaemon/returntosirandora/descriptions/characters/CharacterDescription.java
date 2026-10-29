package com.bestdaemon.returntosirandora.descriptions.characters;


import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.JsonValue;
import com.badlogic.gdx.utils.ObjectMap;

import com.bestdaemon.returntosirandora.descriptions.Description;
import com.bestdaemon.returntosirandora.content.ContentPaths;
import com.bestdaemon.utils.JsonUtils;
import com.bestdaemon.utils.Logs;
import com.bestdaemon.utils.Utils;


public class CharacterDescription extends Description {

    public static final CharacterAbilityDescription NULL_ABILITY = new CharacterAbilityDescription(
      "Null", "...", ContentPaths.STRING_DEFAULT_ABILITY_ICON_ID, 999, true
    );


    // TitleDescription
    private String chrTitle;

    // Soundtracks
    private String chrSaveThemeId = ContentPaths.NOT_BETTER_ID;
    private String chrChaseThemeId = ContentPaths.NOT_BETTER_ID;
    private String chrAbility1ThemeId = ContentPaths.NOT_BETTER_ID;
    private String chrAbility2ThemeId = ContentPaths.NOT_BETTER_ID;

    private String chrLmsThemeId = ContentPaths.NOT_BETTER_ID;
    private final ObjectMap<String, String> chrLmsThemes = new ObjectMap<>();

    // icon, sprites
    private String chrPortraitId = ContentPaths.STRING_DEFAULT_PORTRAIT_ID;
    private String chrSpritesId = ContentPaths.NOT_BETTER_ID;

    // Skins
    private final Array<CharacterSkinDescription> chrSkins = new Array<>();

    // Custom animation
    private final Array<CharacterAnimationDescription> chrAnimations = new Array<>();

    // Ability
    private CharacterAbilityDescription chrAbility1 = NULL_ABILITY;
    private CharacterAbilityDescription chrAbility2 = NULL_ABILITY;

    // Info
    private String chrId;
    private String chrName;
    private String chrDesc;


    // Render
    private int chrOffsetX;
    private int chrOffsetY;

    private int chrRenderWidth;
    private int chrRenderHeight;

    private boolean chrFlipX;
    private boolean chrFlipY;

    // Attribute
    private float chrHealth;
    private float chrSpeed;
    private float chrStamina;
    private float chrStaminaDrain;
    private float chrStaminaRegen;
    private float chrChaseDistance;

    // Types
    private CharacterClass chrClass = CharacterClass.NONE;
    private CharacterRole chrRole = CharacterRole.NONE;
    private CharacterRarity chrRarity = CharacterRarity.COMMON;

    public CharacterDescription() {
        super(true);

        chrName = "Null Character";
        chrDesc = "...";

        chrRenderHeight = 64;
        chrRenderWidth = 64;

        chrHealth = 100;
        chrSpeed = 100;
        chrStamina = 100;
        chrStaminaDrain = 25;
        chrStaminaRegen = 15;

    }

    public CharacterDescription(String stubId) {
        super(false);

        chrId = stubId;
        chrName = chrDesc = stubId.toUpperCase();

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

        // TitleDescription
        chrTitle = jsonMeta.getStr("title");

        // Names
        chrName = jsonMeta.getStr("name", "Base Character");
        chrDesc = jsonMeta.getStr("desc", "...");

        // Role - Class - Rarity
        chrRole = Utils.getEnum(jsonMeta.getStr("type"), CharacterRole.class, CharacterRole.NONE);
        chrClass = Utils.getEnum(jsonMeta.getStr("class"), CharacterClass.class, CharacterClass.NONE);
        chrRarity = Utils.getEnum(jsonMeta.getStr("rarity"), CharacterRarity.class, CharacterRarity.COMMON);

        // Assets
        chrSpritesId = jsonMeta.getStr("spriteSheet", ContentPaths.NOT_BETTER_ID);
        chrPortraitId = jsonMeta.getStr("iconUI", ContentPaths.STRING_DEFAULT_PORTRAIT_ID);


        readSoundtracks(jsonMeta.getValue("soundtracks"));

        readAnimationListDict(jsonMeta.getValue("animations"));
        readSkinsListDict(jsonMeta.getValue("skins"));

        readAbilities(jsonMeta.getValue("abilities"));

  
        // Render
        JsonValue renderValue = jsonMeta.getValue("render");
        if (renderValue == null) {
            Logs.warning("render is empty: " + chrId);
            renderValue = new JsonValue(JsonValue.ValueType.object);
        }

        chrRenderWidth = renderValue.getInt("width", 128);
        chrRenderHeight = renderValue.getInt("height", 128);

        chrOffsetX = renderValue.getInt("offsetX", 0);
        chrOffsetY = renderValue.getInt("offsetY", 0);

        chrFlipX = renderValue.getBoolean("flipX", false);
        chrFlipY = renderValue.getBoolean("flipY", false);

        // Attribute
        JsonValue attrValue = jsonMeta.getValue("attribute");
        if (attrValue == null) {
            Logs.warning("attribute is empty: " + chrId);
            attrValue = new JsonValue(JsonValue.ValueType.object);
        }

        chrChaseDistance = attrValue.getInt("chaseDistance", 1500);
        chrHealth = attrValue.getInt("health", chrRole == CharacterRole.KILLER ? 9999 : 1000);

        chrSpeed = attrValue.getFloat("speed", 100);
        chrStamina = attrValue.getInt("stamina", 100);
        chrStaminaDrain = attrValue.getInt("staminaDrain", 25);
        chrStaminaRegen = attrValue.getInt("staminaRegen", 15);

    }



    // Soundtracks
    private void readSoundtracks(JsonValue value){
        if (value == null || !value.isObject()) return;

        chrAbility1ThemeId = value.getString("ability1Theme", ContentPaths.NOT_BETTER_ID);
        chrAbility2ThemeId = value.getString("ability2Theme", ContentPaths.NOT_BETTER_ID);
        chrChaseThemeId = value.getString("chaseTheme", ContentPaths.NOT_BETTER_ID);
        chrSaveThemeId = value.getString("saveTheme", ContentPaths.NOT_BETTER_ID);
        chrLmsThemeId = value.getString("lastTheme", ContentPaths.NOT_BETTER_ID);

        JsonValue lmsThemes = value.get("lmsThemes");

        if (lmsThemes == null || !lmsThemes.isObject()) return;

        for (JsonValue lmsTheme : lmsThemes){
            String lmsKey = lmsTheme.name;
            String lmsPath = lmsTheme.asString();

            chrLmsThemes.put(lmsKey, lmsPath);
        }

    }



    // Skins
    private void readSkinsListDict(JsonValue value){
        if (value == null || !value.isArray()) return;


        for (JsonValue skins : value){
            if (!skins.isObject())
                continue;

            String name = skins.getString("name", "Unnamed");
            String atlasPath = skins.getString("atlasPath", ContentPaths.STRING_DEFAULT_ATLAS);
            int cost = skins.getInt("cost", 0);

            chrSkins.add(new CharacterSkinDescription(name, atlasPath, cost));
        }
    }

    // Abilities
    private void readAbilities(JsonValue value) {
        if (value == null || !value.isObject()) return;


        chrAbility1 = readAbility(value.get("ability1"));
        chrAbility2 = readAbility(value.get("ability2"));
    }

    private CharacterAbilityDescription readAbility(JsonValue ability) {
        if (ability == null || !ability.isObject()) {
            return NULL_ABILITY;
        }

        String name = ability.getString("name", "Unnamed");
        String desc = ability.getString("desc", "...");
        String iconKey = ability.getString("icon", ContentPaths.STRING_DEFAULT_ABILITY_ICON_ID);
        int coolDown = ability.getInt("coolDown", 999);

        return new CharacterAbilityDescription(name, desc, iconKey, coolDown);
    }

    // Animation
    private void readAnimationListDict(JsonValue value){
        if (value == null || !value.isArray()) return;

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

    public boolean getInversedFlipX(){return chrFlipX;}
    public boolean getInversedFlipY(){return chrFlipY;}



    // Attribute
    public float getChaseDistance(){ return chrChaseDistance;}
    public float getHealth() {return chrHealth;}
    public float getSpeed() {return chrSpeed;}
    public float getStamina() {return chrStamina;}
    public float getStaminaDrain(){return chrStaminaDrain;}
    public float getStaminaRegen(){return chrStaminaRegen;}

    // Properties
    public CharacterClass getCharacterClass() {return chrClass;}
    public CharacterRole getRole() {return chrRole;}
    public CharacterRarity getRarity() {return chrRarity;}

    // Assets
    public String getPortraitId() {return chrPortraitId;}
    public String getSpritesId() {return chrSpritesId;}


    // Soundtracks
    public String getAbility1ThemeId(){return chrAbility1ThemeId;}
    public String getAbility2ThemeId(){return chrAbility2ThemeId;}
    public String getChaseThemeId() {return chrChaseThemeId;}
    public String getSaveThemeId(){return chrSaveThemeId;}
    public String getDefaultThemeId(){ return chrLmsThemeId;}

    public ObjectMap<String, String> getLmsThemes(){ return chrLmsThemes;}

    // Animations
    public Array<CharacterAnimationDescription> getAnimations(){ return chrAnimations;}

    // Skins
    public Array<CharacterSkinDescription> skins() {return chrSkins;}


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
        SAVIOUR,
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
