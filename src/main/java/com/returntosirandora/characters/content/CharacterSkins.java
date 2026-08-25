package com.returntosirandora.characters.content;

import java.util.HashMap;

import com.badlogic.gdx.Gdx;
import com.returntosirandora.characters.defenition.CharacterDescription;
import com.returntosirandora.characters.defenition.CharacterSkinDescription;

/*
Return to Sirandora character skins

**JSON attributes**

name 
cost

ref.chrId

category
path.atlas


*/
public class CharacterSkins {
        public static CharacterSkinDescription FRED_SKIN_0;

        public static CharacterSkinDescription DREADMATRIX_SKIN_0;
        public static CharacterSkinDescription DREADMATRIX_SKIN_1;

        // Main
        private static final CharacterSkinDescription NULL_SKIN = new CharacterSkinDescription();
        private static final HashMap<Integer, CharacterSkinDescription> SKINS = new HashMap<>();

        public static void init() {
                FRED_SKIN_0 = new CharacterSkinDescription(Gdx.files.internal("assets/meta/skins/fred-skin-0.json"));

                register(FRED_SKIN_0);
        }

        private static CharacterSkinDescription register(CharacterSkinDescription skin) {
                CharacterDescription character = Characters.get(skin.getChrId());
                character.getSkins().add(skin);

                SKINS.put(skin.getId(), skin);

                return skin;
        }

        public static CharacterSkinDescription get(int id) {
                return SKINS.getOrDefault(id, NULL_SKIN);
        }

}
