package com.bestdaemon.returntosirandora.game.input;

import com.badlogic.gdx.InputAdapter;
import com.bestdaemon.returntosirandora.character.Character;
import com.bestdaemon.returntosirandora.game.config.Options;
import com.bestdaemon.returntosirandora.game.match.Match;
import com.bestdaemon.returntosirandora.interfaces.MatchReloadable;

public class MatchInput extends InputAdapter implements MatchReloadable {
    private Match match;
    private Character player;


    @Override
    public void reload(Match match){
        this.match = match;
        this.player = match.getPlayers().getPlayer();
    }

    @Override
    public boolean keyDown(int keycode) {
        if (player == null){
            return false;
        }

        if (keycode == Options.instance.key_ability_1 && player.abilityManager().canApply(0)){
            player.abilityManager().apply(0);
            return true;
        }

        else if (keycode == Options.instance.key_ability_2 && player.abilityManager().canApply(1)){
            player.abilityManager().apply(1);
            return true;
        }

        else if (keycode == Options.instance.key_ability_3 && player.abilityManager().canApply(2)){
            player.abilityManager().apply(2);
            return true;
        }

        else if (keycode == Options.instance.key_ability_4 && player.abilityManager().canApply(3)){
            player.abilityManager().apply(3);
            return true;
        }

        return false;
    }

}
