package com.bestdaemon.returntosirandora.game.match;

import com.bestdaemon.returntosirandora.game.gamemode.GameMode;
import com.bestdaemon.returntosirandora.world.World;


import games.pixscape.runtime.api.PixscapeAPI;


public class Match {
    public static class MatchListener{
        void onFinished(){}
    }


    private final World world;
    private final MatchPlayers players;

    private final GameMode gameMode;
    private MatchListener listener;


    public Match(PixscapeAPI api, MatchMeta metaData){
        world = new World(metaData.worldDescription, api);

        players = new MatchPlayers(metaData, world);


        gameMode = new GameMode(metaData.gameTime);
        gameMode.addListener(new GameMode.GameModeListener(){
            @Override
            public void onEnded(GameMode gameMode) {
                // Better call after 5 second
                if (listener != null){
                    listener.onFinished();
                }
            }
        });

    }


    public void setListener(MatchListener listener){
        this.listener = listener;
    }


    public World getWorld(){
        return world;
    }

    public MatchPlayers getPlayers(){
        return players;
    }

    public GameMode getGameMode(){
        return gameMode;
    }



    public void update(float deltaTime) {
        // Update
        players.update(deltaTime);

        gameMode.update(deltaTime);

    }


    public void dispose() {
    }

}
