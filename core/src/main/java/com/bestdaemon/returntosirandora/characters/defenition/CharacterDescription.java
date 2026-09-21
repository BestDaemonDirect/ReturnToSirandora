package com.bestdaemon.returntosirandora.characters.defenition;


import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.ObjectMap;
import com.bestdaemon.returntosirandora.characters.enums.CharacterClass;
import com.bestdaemon.returntosirandora.characters.enums.CharacterRarity;
import com.bestdaemon.returntosirandora.characters.enums.CharacterType;
import com.bestdaemon.returntosirandora.content.titles.Title;
import com.bestdaemon.returntosirandora.game.interfaces.Description;
import com.bestdaemon.utils.JsonUtils;

public class CharacterDescription extends Description{
    public static final String DEFAULT_ATLAS_PATH = "atlas/characters/test/test.atlas";
    public static final String DEFAULT_PORTRAIT_ID = "chrUndefined";
    public static final String NOT_EVEN_EXISTS_PATH = "null.ogg";

    private Title chrTitle;
    private Array<CharacterSkinDescription> chrSkins = new Array<>();
    private CharacterAbilityDescription ability1;
    private CharacterAbilityDescription ability2;

    private String chrId;
    private String chrName;
    private String chrDescription;

    private String chrChaseThemePath = NOT_EVEN_EXISTS_PATH;
    private String chrPortraitPath = DEFAULT_PORTRAIT_ID;
    private String chrAtlasPath = DEFAULT_ATLAS_PATH;

    private Array<ObjectMap<String, Object>> chrAnims = new Array<>();

    private int chrHealth;
    private int chrSpeed;
    private int chrStamina;
    private int chrStaminaDrain;
    private int chrStaminaRegen;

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

        this.chrType = jsonMeta.getEnum("type", CharacterType.class, CharacterType.NOT_ANYBODY);
        this.chrClass = jsonMeta.getEnum("class", CharacterClass.class, CharacterClass.UNDEFINED);
        this.chrRarity = jsonMeta.getEnum("rarity", CharacterRarity.class, CharacterRarity.COMMON);

        // Assets
        this.chrAtlasPath = jsonMeta.getStr("path.atlas", DEFAULT_ATLAS_PATH);
        this.chrPortraitPath = jsonMeta.getStr("path.portrait", DEFAULT_PORTRAIT_ID);
        this.chrChaseThemePath = jsonMeta.getStr("path.chaseTheme", NOT_EVEN_EXISTS_PATH);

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

    // Roles
    public boolean isKiller() {return chrType == CharacterType.KILLER;}
    public boolean isSurvival() {return chrType == CharacterType.SURVIVAL;}
    public boolean isProtector() {return chrType == CharacterType.PROTECTOR;}


    // Meta
    public String getId() {return chrId;}

    public String getName() {return chrName;}

    public String getDescription() {return chrDescription;}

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

    public Array<ObjectMap<String, Object>> getAnimations(){ return chrAnims;}

    // Unique
    public Array<CharacterSkinDescription> getSkins() {return chrSkins;}

    public Title getTitle() {return chrTitle;}

    public void setTitle(Title title) {chrTitle = title;}

    public CharacterAbilityDescription getAbility1() {return ability1;}
    public CharacterAbilityDescription getAbility2() {return ability2;}

    public void setAbility1(CharacterAbilityDescription ability1) {this.ability1 = ability1;}
    public void setAbility2(CharacterAbilityDescription ability2) {this.ability2 = ability2;}


    

    @Override
    public String toString() {
        return "<" + chrName + " - " + chrId + ">";
    }

}
