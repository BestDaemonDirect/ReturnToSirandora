package com.bestdaemon.returntosirandora.game.match;


import com.bestdaemon.returntosirandora.character.Character;
import com.bestdaemon.returntosirandora.character.listeners.AbilityListener;
import com.bestdaemon.returntosirandora.content.Worlds;
import com.bestdaemon.returntosirandora.content.Characters;
import com.bestdaemon.returntosirandora.descriptions.characters.CharacterDescription;
import com.bestdaemon.returntosirandora.descriptions.WorldDescription;
import com.bestdaemon.returntosirandora.game.audio.MusicTheme;
import com.bestdaemon.returntosirandora.game.gamemode.GameMode;
import com.bestdaemon.returntosirandora.game.listeners.MatchMakingListener;
import com.bestdaemon.returntosirandora.systems.CameraFollowSystem;
import com.bestdaemon.returntosirandora.world.World;
import games.pixscape.runtime.api.PixscapeAPI;


public class Match {


    private final World world;
    private final MatchPlayers players;

    private final GameMode gameMode;
    private final MusicTheme audio;


    private AbilityListener createMusicListener(String musicId) {
        return new AbilityListener() {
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

    public Match(PixscapeAPI api, CameraFollowSystem camera) {
        WorldDescription worldDescription = Worlds.CASTLE;
        CharacterDescription characterDescription = Characters.LOU;

        world = new World(worldDescription, api);

        players = new MatchPlayers(characterDescription, world);

        camera.setBorders(world.minX(), world.maxX(), world.minY(), world.maxY());
        camera.setZoom(worldDescription.cameraZoom());
        camera.setTarget(players.getPlayer());

        players.getPlayer().ability1().addListener(createMusicListener(players.getPlayer().description().ability1Theme()));
        players.getPlayer().ability2().addListener(createMusicListener(players.getPlayer().description().ability2Theme()));


        players.addListener(new MatchMakingListener(){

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




        audio = new MusicTheme(worldDescription, players.getPlayer(), players.getKiller());


        gameMode = new GameMode(300);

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
