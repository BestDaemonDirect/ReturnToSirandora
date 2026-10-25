package com.bestdaemon.returntosirandora.descriptions.characters;


import com.bestdaemon.returntosirandora.descriptions.Description;

public class CharacterSkinDescription extends Description {
    public enum SkinRarity {
        NONE,
        COMMON,
        RARE,
        EPIC;
    }
    

    private String skinName;
    private String skinAtlasPath;
    private int skinCost;


    private SkinRarity skinRarity;


    public CharacterSkinDescription(String name, String atlasPath, int cost, SkinRarity rarity){
        super(false);

        this.skinRarity = rarity;

        this.skinName = name;
        this.skinAtlasPath = atlasPath;
        this.skinCost = cost;
    }


    public String getName() {
        return skinName;
    }

    public int getCost() {
        return skinCost;
    }

    public SkinRarity getRarity() {
        return skinRarity;
    }

    public String getAtlasPath() {
        return skinAtlasPath;
    }

    @Override
    public String toString() {
        return "<" + skinName + " " + skinCost + ">";
    }

}
