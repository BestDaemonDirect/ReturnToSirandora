package com.bestdaemon.returntosirandora.characters.defenition;

import com.badlogic.gdx.files.FileHandle;
import com.bestdaemon.utils.Johnson;

public class CharacterSkinDescription {
    public enum SkinCategory {
        COMMON("Common"),
        RARE("Rare"),
        EPIC("Epic");

        private String skinName;

        SkinCategory(String skinName) {
            this.skinName = skinName;
        }

        public String getDisplayName() {
            return skinName;
        }
    }
    
    private boolean isNull = false;

    private String chrId;
    private String skinId;

    private String chrSkinName;
    private int chrSkinCost;

    private String chrAtlasPath;
    private SkinCategory chrSkinCategory = SkinCategory.COMMON;

    public CharacterSkinDescription() {
        this.isNull = true;
 
        this.chrSkinName = "NULL SKIN";
    }

    public CharacterSkinDescription(String stubChrId, String skinId) {
        this.chrId = stubChrId;
        this.skinId = skinId;

        this.chrSkinName = "UNNAMED: " + stubChrId;
    }

    public CharacterSkinDescription(FileHandle jsonMetaPath, String skinId) {
        Johnson jsonMeta = new Johnson(jsonMetaPath);

        this.chrId = jsonMeta.getStr("ref.chrId");
        this.skinId = skinId;

        this.chrSkinName = jsonMeta.getStr("name", "NOT NULL SKIN");
        this.chrSkinCost = jsonMeta.getInt("cost", 0);
        this.chrAtlasPath = jsonMeta.getStr("path.atlas");
        this.chrSkinCategory = jsonMeta.get("category", SkinCategory.class, SkinCategory.COMMON);

    }

    public boolean isNull() {
        return isNull;
    }

    public String getChrId() {
        return chrId;
    }

    public String getId() {
        return skinId;
    }

    public String getSkinName() {
        return chrSkinName;
    }

    public int getSkinCost() {
        return chrSkinCost;
    }

    public SkinCategory getCategory() {
        return chrSkinCategory;
    }

    public String getAtlasPath() {
        return chrAtlasPath;
    }

    @Override
    public String toString() {
        return "<" + chrSkinName + " - " + skinId + ">";
    }

}
