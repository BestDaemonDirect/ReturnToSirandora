package com.bestdaemon.returntosirandora.game.match;


import com.bestdaemon.returntosirandora.character.Character;

import com.bestdaemon.returntosirandora.graphics.renderers.WorldRenderer;

import com.bestdaemon.returntosirandora.content.Characters;
import com.bestdaemon.returntosirandora.descriptions.characters.CharacterDescription;

import com.bestdaemon.returntosirandora.descriptions.WorldDescription;
import com.bestdaemon.returntosirandora.content.Worlds;

import com.bestdaemon.returntosirandora.game.GameCamera;
import com.bestdaemon.returntosirandora.game.match.audio.Audio;
import com.bestdaemon.returntosirandora.game.match.gamemode.GameMode;

import com.bestdaemon.returntosirandora.world.World;

public class Match {


    private final World world;
    private final MatchPlayers players;
    private final GameCamera gameCamera;


    private final GameMode gameMode;
    private final Audio audio;
    private final WorldRenderer renderer;



    public Match() {
        WorldDescription worldDescription = Worlds.CASTLE;
        CharacterDescription characterDescription = Characters.DREADMATRIX;

        world = new World(worldDescription);

        players = new MatchPlayers(characterDescription, world);

        audio = new Audio(worldDescription, players.getPlayer(), players.getKillers().first());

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


        // Match works
        int survivalCount = 0;
        int protectorCount = 0;

        for (Character player : players.getAll()){
            if (player.isSurvival() && !player.getHealthSystem().isLost()){
                survivalCount++;
            } else if (player.isProtector() && !player.getHealthSystem().isLost()){
                protectorCount++;
            }
        }

        int alive = survivalCount + protectorCount;

        if (survivalCount == 1 && protectorCount == 1){
            audio.getSaveThemEffect().setTurn(true);
        }
         else if (alive == 1){
            audio.getLastEffect().setTurn(true);
        }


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
