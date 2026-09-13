package com.bestdaemon.returntosirandora.characters.content;

import java.util.HashMap;

import com.bestdaemon.returntosirandora.characters.defenition.CharacterDescription;
import com.bestdaemon.returntosirandora.characters.defenition.CharacterSkinDescription;
import com.bestdaemon.returntosirandora.utils.ULogs;
import com.bestdaemon.returntosirandora.utils.UPath;

public class CharacterSkins {
        public static CharacterSkinDescription FRED_SKIN_0;

        public static CharacterSkinDescription DREADMATRIX_SKIN_0;
        public static CharacterSkinDescription DREADMATRIX_SKIN_1;

        // Main
        private static final CharacterSkinDescription NULL_SKIN = new CharacterSkinDescription();
        private static final HashMap<Integer, CharacterSkinDescription> SKINS = new HashMap<>();

        public static void init() {
                FRED_SKIN_0 = register(new CharacterSkinDescription(UPath.meta("skins/fred/0.json")));

                DREADMATRIX_SKIN_0 = register(new CharacterSkinDescription(UPath.meta("skins/dreadmatrix/0.json")));
                DREADMATRIX_SKIN_1 = register(new CharacterSkinDescription(UPath.meta("skins/dreadmatrix/1.json")));

        }

        private static CharacterSkinDescription register(CharacterSkinDescription skin) {
                CharacterDescription character = Characters.get(skin.getChrId());
                if (!character.isNull()) {
                        character.getSkins().add(skin);
                } else {
                        ULogs.warning(skin + " character is null! check meta.");
                }

                SKINS.put(skin.getId(), skin);

                return skin;
        }

        public static CharacterSkinDescription get(int id) {
                return SKINS.getOrDefault(id, NULL_SKIN);
        }

}
