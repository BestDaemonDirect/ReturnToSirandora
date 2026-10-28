package com.bestdaemon.returntosirandora.game.match;



import com.bestdaemon.returntosirandora.character.Character;
import com.bestdaemon.returntosirandora.character.listeners.AbilityListener;

import com.bestdaemon.returntosirandora.game.listeners.MatchMakingListener;
import com.bestdaemon.returntosirandora.graphics.renderers.GlRenderer;

import com.bestdaemon.returntosirandora.content.Characters;
import com.bestdaemon.returntosirandora.descriptions.characters.CharacterDescription;

import com.bestdaemon.returntosirandora.descriptions.WorldDescription;
import com.bestdaemon.returntosirandora.content.Worlds;

import com.bestdaemon.returntosirandora.game.GameCamera;
import com.bestdaemon.returntosirandora.game.audio.MusicTheme;
import com.bestdaemon.returntosirandora.game.gamemode.GameMode;

import com.bestdaemon.returntosirandora.world.World;


public class Match {


    private final World world;
    private final MatchPlayers players;
    private final GameCamera gameCamera;


    private final GameMode gameMode;
    private final MusicTheme audio;
    private final GlRenderer renderer;



    public Match() {
        WorldDescription worldDescription = Worlds.CASTLE;
        CharacterDescription characterDescription = Characters.LOU;

        world = new World(worldDescription);

        players = new MatchPlayers(characterDescription, world);

        players.getPlayer().ability1().addListener(new AbilityListener(){
            @Override
            public void onBegin(Character player) {
                audio.setTheme(MusicTheme.Themes.CUSTOM);
                audio.setCustomMusic("0:lms");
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
        });

        players.getPlayer().ability2().addListener(new AbilityListener(){
            @Override
            public void onBegin(Character player) {
                audio.setTheme(MusicTheme.Themes.CUSTOM);
                audio.setCustomMusic("1:lms");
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
        });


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

        gameCamera = new GameCamera();
        gameCamera.setTarget(players.getPlayer());

        renderer = new GlRenderer(world, players, gameCamera);

        gameMode = new GameMode(300);

    }

    public World getWorld(){
        return world;
    }

    public MatchPlayers getPlayers(){
        return players;
    }

    public GameCamera getCamera(){
        return gameCamera;
    }

    public GameMode getGameMode(){
        return gameMode;
    }

    public GlRenderer getRenderer(){
        return renderer;
    }



    public void update(float deltaTime) {
        // Update
        players.update(deltaTime);
        gameCamera.update(deltaTime);

        audio.update(deltaTime);
        gameMode.update(deltaTime);


    }

    public void resize(int width, int height) {
        gameCamera.resize(width, height);
        renderer.resize(width, height);
    }

    public void render(float deltaTime) {
        renderer.render(deltaTime);
    }

    public void renderDebug(float deltaTime){
        renderer.renderDebug(deltaTime);
    }

    public void dispose() {
        renderer.dispose();

        world.dispose();
    }

}
