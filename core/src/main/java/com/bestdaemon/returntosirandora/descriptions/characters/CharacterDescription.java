package com.bestdaemon.returntosirandora.descriptions.characters;


import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.JsonValue;

import com.bestdaemon.returntosirandora.descriptions.Description;
import com.bestdaemon.utils.JsonUtils;


public class CharacterDescription extends Description {

    // Skins
    private final Array<CharacterSkinDescription> chrSkins = new Array<>();

    // Ability
    private final Array<AbilityDescription> chrAbilities = new Array<>();

    // Combat
    private CombatDescription chrCombat = new CombatDescription();

    // Info
    private String chrId;
    private boolean exists;

    // Attribute
    private final float chrHealth;
    private final float chrSpeed;
    private final float chrStamina;
    private final float chrStaminaDrain;
    private final float chrStaminaRegen;

    // Types
    private CharacterClass chrClass = CharacterClass.NONE;
    private CharacterRole chrRole = CharacterRole.KILLER;
    private CharacterRarity chrRarity = CharacterRarity.DEFAULT;

    public CharacterDescription() {
        super(true);

        chrHealth = 100;
        chrSpeed = 100;
        chrStamina = 100;
        chrStaminaDrain = 25;
        chrStaminaRegen = 15;
    }


    public CharacterDescription(FileHandle jsonMetaPath) {
        super(false);
        
        JsonUtils jsonMeta = new JsonUtils(jsonMetaPath);

        // Basic
        chrId = jsonMeta.getStr("chrId");
        exists = jsonMeta.getBool("exists", false);

        if (chrId == null){
            isNull = true;
        }


        // Role - Class - Rarity
        chrRole = getEnum(jsonMeta.getStr("type"), CharacterRole.class, CharacterRole.KILLER);
        chrClass = getEnum(jsonMeta.getStr("class"), CharacterClass.class, CharacterClass.NONE);
        chrRarity = getEnum(jsonMeta.getStr("rarity"), CharacterRarity.class, CharacterRarity.DEFAULT);

        // Content
        createCombat(jsonMeta.getValue("combat"));
        createAbilities(jsonMeta.getValue("abilities"));


        // Attribute
        chrHealth = jsonMeta.getInt("chr.health", 1000);
        chrSpeed = jsonMeta.getFloat("chr.speed", 100);
        chrStamina = jsonMeta.getInt("chr.stamina", 100);
        chrStaminaDrain = jsonMeta.getInt("chr.staminaDrain", 25);
        chrStaminaRegen = jsonMeta.getInt("chr.staminaRegen", 15);

    }



    // Skins
    /**
    private void readSkinsListDict(JsonValue value){
        if (value == null || !value.isArray() || isNull){
            return;
        }

        for (JsonValue skins : value){
            if (!skins.isObject())
                continue;

            String name = skins.getString("name", "Unnamed");
            int cost = skins.getInt("cost", 0);

            chrSkins.add(new CharacterSkinDescription(name, "none", cost));
        }
    }*/


    // Combat
    private void createCombat(JsonValue combat){
        if (combat == null || !combat.isObject() || isNull){
            return;
        }

        String comId = chrId + ":combat";
        String classPath = combat.getString("class", null);
        float coolDown = combat.getFloat("coolDown", 0.5f);

        chrCombat = new CombatDescription(comId, classPath, coolDown);

    }

    // Abilities
    private void createAbilities(JsonValue abilities){
        if (abilities == null || !abilities.isArray() || isNull){
            return;
        }

        int counter = 0;

        for (JsonValue ability : abilities){
            if (!ability.isObject()) continue;

            counter++;

            String ablId = chrId + ":ability-" + counter;
            String classPath = ability.getString("class", null);

            float timeOut = ability.getFloat("timeOut", 1f);
            float coolDown = ability.getFloat("coolDown", 99f);

            chrAbilities.add(new AbilityDescription(ablId, classPath, coolDown, timeOut));

        }
    }


    // Roles
    public boolean isKiller() {return chrRole == CharacterRole.KILLER;}
    public boolean isSurvival() {return chrRole == CharacterRole.SURVIVAL;}
    public boolean isProtector() {return chrRole == CharacterRole.PROTECTOR;}


    // Id
    public String getId() {
        return chrId;
    }


    // Attribute
    public boolean exists(){
        return exists;
    }

    public float getHealth() {return chrHealth;}
    public float getSpeed() {return chrSpeed;}
    public float getStamina() {return chrStamina;}
    public float getStaminaDrain(){return chrStaminaDrain;}
    public float getStaminaRegen(){return chrStaminaRegen;}

    // Properties
    public CharacterClass getCharacterClass() {return chrClass;}
    public CharacterRole getRole() {return chrRole;}
    public CharacterRarity getRarity() {return chrRarity;}



    // Skins
    public Array<CharacterSkinDescription> skins() {
        return chrSkins;
    }


    // Ability
    public Array<AbilityDescription> abilities(){
        return chrAbilities;
    }

    // Combat
    public CombatDescription combat(){
        return chrCombat;
    }


    @Override
    public String toString() {
        return String.format("<%s:%s>", getClass().getSimpleName(), chrId);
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
        DEFAULT,
        RARE,
        SUPERRARE,
        EPIC,
        LEGENDARY
    }

    public enum CharacterRole{
        SURVIVAL,
        KILLER,
        PROTECTOR
    }

}
