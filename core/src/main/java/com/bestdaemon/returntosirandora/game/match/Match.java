package com.bestdaemon.returntosirandora.game.match;

import com.badlogic.gdx.utils.Array;
import com.bestdaemon.returntosirandora.content.Usernames;
import com.bestdaemon.returntosirandora.game.gamemode.GameMode;
import com.bestdaemon.returntosirandora.world.World;


import com.bestdaemon.utils.Logs;
import games.pixscape.runtime.api.PixscapeAPI;


public class Match {
    private final World world;
    private final MatchPlayers players;

    private final GameMode gameMode;


    public Match(PixscapeAPI api, MatchMeta metaData){
        world = new World(metaData.worldDescription, api);

        players = new MatchPlayers(metaData, world);
        players.addListener(new MatchPlayers.MatchMakingListener.Adapter() {
            @Override
            public void onCreated(Array<MatchPlayers.MatchPlayer> players) {
                Logs.info("All players created");
            }

            @Override
            public void onSurvivorDead(MatchPlayers.MatchPlayer survivor, MatchPlayers.MatchFlags f) {
                gameMode.setChangeSpeed(7.5f);
                gameMode.addTime(15);
                Logs.info("Survivor has been killed: " + survivor.name());
            }

            @Override
            public void onProtectorDead(MatchPlayers.MatchPlayer protector, MatchPlayers.MatchFlags f) {
                gameMode.setChangeSpeed(15f);
                gameMode.addTime(30f);
                Logs.info("Protector has been killed: " + protector.name());
            }

            @Override
            public void onPlayerDead(MatchPlayers.MatchPlayer player, MatchPlayers.MatchFlags f) {
                if (player.character.description().isKiller()){
                    Logs.info("Killer has been killed: " + player.name());
                }
            }

            @Override
            public void onAllSurvivorsDead(Array<MatchPlayers.MatchPlayer> killers, MatchPlayers.MatchFlags f) {
                gameMode.finish(GameMode.GameModeWinner.KILLERS);
            }

            @Override
            public void onTwoPlayerStanding(MatchPlayers.MatchPlayer survivor, MatchPlayers.MatchPlayer protector,
                                            Array<MatchPlayers.MatchPlayer> killers, MatchPlayers.MatchFlags f) {
                Logs.info("Two players standing");
            }

            @Override
            public void onLastPlayerStanding(MatchPlayers.MatchPlayer lastPlayer,
                                             Array<MatchPlayers.MatchPlayer> killers, MatchPlayers.MatchFlags f) {
                gameMode.setChangeSpeed(49);
                gameMode.setTime(59);
                Logs.info("Be careful " + lastPlayer.name());
            }
        });


        gameMode = new GameMode(metaData.gameTime);
        gameMode.addListener(new GameMode.GameModeListener.Adapter(){
            @Override
            public void onEnded(GameMode gameMode, GameMode.GameModeWinner winner) {
                players.makeAllInvincible();

                if (winner == GameMode.GameModeWinner.KILLERS){
                    Logs.info("Killer wins");
                } else if (winner == GameMode.GameModeWinner.SURVIVORS){
                    Logs.info("Survivors wins");
                } else {
                    Logs.info("No winners in match...");
                }

                Usernames.reset();

            }
        });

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
        world.update(deltaTime);

        gameMode.update(deltaTime);
    }


    public void dispose() {}

}
