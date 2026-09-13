package com.bestdaemon.returntosirandora.ui.menu;

import com.badlogic.gdx.graphics.Color;
import com.bestdaemon.returntosirandora.characters.enums.CharacterRarity;

public class ColorUtils {
    public static Color getRarityColor(CharacterRarity rarity){
        return switch (rarity) {
            case COMMON ->
                Color.LIGHT_GRAY;
            case RARE ->
                Color.GREEN;
            case EPIC ->
                Color.PURPLE;
            case LEGENDARY ->
                Color.GOLD;
        };
    }
}
