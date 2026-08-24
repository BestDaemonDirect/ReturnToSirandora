package com.returntosirandora.characters.defenition;

import com.returntosirandora.characters.enums.SkinCategory;

public class CharacterSkinDescription {
    private static int count = 0;
    private final int chrSkinId;

    private String chrSkinName;
    private int chrSkinCost;

    private String chrAtlasPath;
    private SkinCategory chrSkinCategory;

    public CharacterSkinDescription(Builder builder) {
        this.chrSkinId = count++;

        this.chrSkinName = builder.chrSkinName;
        this.chrSkinCost = builder.chrSkinCost;

        this.chrSkinCategory = builder.chrSkinCategory;
        this.chrAtlasPath = builder.chrAtlasPath;
    }

    public int getId() {
        return chrSkinId;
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

    public String toString() {
        return "<" + chrSkinName + " - " + chrSkinId + ">";
    }

    public static class Builder {
        private String chrSkinName;
        private int chrSkinCost;
        private String chrAtlasPath;

        private SkinCategory chrSkinCategory;

        public Builder name(String chrSkinName) {
            this.chrSkinName = chrSkinName;
            return this;
        }

        public Builder cost(int chrSkinCost) {
            this.chrSkinCost = chrSkinCost;
            return this;
        }

        public Builder assets(String atlasPath) {
            this.chrAtlasPath = atlasPath;
            return this;
        }

        public Builder category(SkinCategory chrSkinCategory) {
            this.chrSkinCategory = chrSkinCategory;
            return this;
        }

        public CharacterSkinDescription build() {
            return new CharacterSkinDescription(this);
        }

    }

}
