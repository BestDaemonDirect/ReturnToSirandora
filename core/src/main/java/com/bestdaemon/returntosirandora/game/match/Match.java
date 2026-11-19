package com.bestdaemon.returntosirandora.game.match;

import com.bestdaemon.returntosirandora.character.Character;
import com.bestdaemon.returntosirandora.character.ability.Ability;
import com.bestdaemon.returntosirandora.game.audio.MusicTheme;
import com.bestdaemon.returntosirandora.game.gamemode.GameMode;
import com.bestdaemon.returntosirandora.world.World;


import games.pixscape.runtime.api.PixscapeAPI;


public class Match {
    public interface MatchListener{
        void onFinished();
    }


    private final World world;
    private final MatchPlayers players;

    private final GameMode gameMode;
    private final MusicTheme audio;

    private MatchListener listener;


    private Ability.AbilityListener createMusicListener(String musicId) {
        return new Ability.AbilityListener() {
            @Override
            public void onBegin(Character player) {
                audio.setCustomMusic(musicId);
                if (!audio.isCustomNull()){
                    audio.setTheme(MusicTheme.Themes.CUSTOM);
                }
            }

            @Override
            public void onEnd(Character player) {
                if (players.isLastStanding()) {
                    audio.setTheme(MusicTheme.Themes.LMS);
                } else if (players.isTwoStanding()) {
                    audio.setTheme(MusicTheme.Themes.PSH);
                } else {
                    audio.setTheme(MusicTheme.Themes.NORMAL);
                }
            }
        };
    }

    public Match(PixscapeAPI api, MatchMeta metaData){
        world = new World(metaData.worldDescription, api);

        players = new MatchPlayers(metaData, world);

        // Ability theme
        players.getPlayer().ability1().addListener(createMusicListener(players.getPlayer().description().ability1Theme()));
        players.getPlayer().ability2().addListener(createMusicListener(players.getPlayer().description().ability2Theme()));

        // LMS & Protect Player Theme
        players.addListener(new MatchPlayers.MatchMakingListener(){
            @Override
            public void onLastPlayerStanding(Character lastPlayer, Character killer) {
                audio.setTheme(MusicTheme.Themes.LMS);
                audio.setLmsMusic(lastPlayer.description().getId() + ":" + killer.description().getId());
            }

            @Override
            public void onTwoPlayerStanding(Character survival, Character protector, Character killer) {
                audio.setTheme(MusicTheme.Themes.PSH);
            }
        });


        audio = new MusicTheme(metaData.worldDescription, players.getPlayer(), players.getKiller());

        gameMode = new GameMode(metaData.gameTime);
        gameMode.addListener(new GameMode.GameModeListener(){
            @Override
            public void onEnded(GameMode gameMode) {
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

        audio.update(deltaTime);
        gameMode.update(deltaTime);

    }


    public void dispose() {
    }

}
