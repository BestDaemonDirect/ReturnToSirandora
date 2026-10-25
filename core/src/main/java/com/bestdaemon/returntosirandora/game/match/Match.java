package com.bestdaemon.returntosirandora.game.match;



import com.badlogic.gdx.utils.Array;
import com.bestdaemon.returntosirandora.character.Character;
import com.bestdaemon.returntosirandora.game.match.listeners.MatchMakingListener;
import com.bestdaemon.returntosirandora.graphics.renderers.WorldRenderer;

import com.bestdaemon.returntosirandora.content.Characters;
import com.bestdaemon.returntosirandora.descriptions.characters.CharacterDescription;

import com.bestdaemon.returntosirandora.descriptions.WorldDescription;
import com.bestdaemon.returntosirandora.content.Worlds;

import com.bestdaemon.returntosirandora.game.GameCamera;
import com.bestdaemon.returntosirandora.game.match.audio.MusicTheme;
import com.bestdaemon.returntosirandora.game.match.gamemode.GameMode;

import com.bestdaemon.returntosirandora.world.World;


public class Match {


    private final World world;
    private final MatchPlayers players;
    private final GameCamera gameCamera;


    private final GameMode gameMode;
    private final MusicTheme audio;
    private final WorldRenderer renderer;



    public Match() {
        WorldDescription worldDescription = Worlds.CASTLE;
        CharacterDescription characterDescription = Characters.HANK;

        world = new World(worldDescription);

        players = new MatchPlayers(characterDescription, world);
        players.addListener(new MatchMakingListener(){

            @Override
            public void onLastPlayerStanding(Character lastPlayer, Character killer) {
                audio.setTheme(MusicTheme.MusicThemes.LMS);
                audio.setLmsMusic(lastPlayer.description.getId() + ":" + killer.description.getId());
            }

            @Override
            public void onTwoPlayerStanding(Character survival, Character protector, Character killer) {
                audio.setTheme(MusicTheme.MusicThemes.PSH);
            }
        });




        audio = new MusicTheme(worldDescription, players.getPlayer(), players.getKiller());

        gameCamera = new GameCamera();
        gameCamera.setTarget(players.getPlayer());

        renderer = new WorldRenderer(world, players, gameCamera);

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

    public WorldRenderer getRenderer(){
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
        audio.dispose();
    }

}
