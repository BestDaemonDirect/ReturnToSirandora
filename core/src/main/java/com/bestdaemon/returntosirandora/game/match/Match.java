package com.bestdaemon.returntosirandora.game.match;

import com.badlogic.gdx.utils.Array;
import com.bestdaemon.returntosirandora.game.gamemode.GameMode;
import com.bestdaemon.returntosirandora.world.World;


import com.bestdaemon.utils.Logs;
import games.pixscape.runtime.api.PixscapeAPI;


public class Match {
    public interface MatchListener{
        void onFinished();

        class Adapter implements MatchListener{
            @Override public void onFinished(){}
        }
    }


    private final World world;
    private final MatchPlayers players;

    private final GameMode gameMode;
    private MatchListener listener;


    public Match(PixscapeAPI api, MatchMeta metaData){
        world = new World(metaData.worldDescription, api);

        players = new MatchPlayers(metaData, world);
        players.addListener(new MatchPlayers.MatchMakingListener.Adapter() {
            @Override
            public void onCreated(Array<MatchPlayers.MatchPlayer> players) {
                Logs.info("All players created");
            }

            @Override
            public void onSurvivorDead(MatchPlayers.MatchPlayer survivor) {
                gameMode.setChangeSpeed(25.5f);
                gameMode.addTime(29);
                Logs.info("Survivor has been killed: " + survivor.name());
            }

            @Override
            public void onProtectorDead(MatchPlayers.MatchPlayer protector) {
                gameMode.setChangeSpeed(45f);
                gameMode.addTime(59);
                Logs.info("Protector has been killed: " + protector.name());
            }

            @Override
            public void onPlayerDead(MatchPlayers.MatchPlayer player) {
                if (player.character.isKiller()){
                    Logs.info("Killer has been killed: " + player.name());
                }
            }

            @Override
            public void onAllSurvivorsDead(Array<MatchPlayers.MatchPlayer> killers) {
                gameMode.finish(GameMode.GameModeWinner.KILLERS);
            }

            @Override
            public void onTwoPlayerStanding(MatchPlayers.MatchPlayer survivor, MatchPlayers.MatchPlayer protector, Array<MatchPlayers.MatchPlayer> killers) {
                Logs.info("Two players standing");
            }

            @Override
            public void onLastPlayerStanding(MatchPlayers.MatchPlayer lastPlayer, Array<MatchPlayers.MatchPlayer> killers) {
                Logs.info("Be careful " + lastPlayer.name());
            }
        });


        gameMode = new GameMode(metaData.gameTime);
        gameMode.addListener(new GameMode.GameModeListener.Adapter(){
            @Override
            public void onEnded(GameMode gameMode, GameMode.GameModeWinner winner) {
                if (winner == GameMode.GameModeWinner.KILLERS){
                    Logs.info("Killer wins");
                } else if (winner == GameMode.GameModeWinner.SURVIVORS){
                    Logs.info("Survivors wins");
                } else {
                    Logs.info("No winners in match...");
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
