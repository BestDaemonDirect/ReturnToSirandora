package com.bestdaemon.returntosirandora.interfaces;

import com.bestdaemon.returntosirandora.game.match.Match;

public interface MatchReloadable {
    void reload(Match match);
    default void detach(){}
}
