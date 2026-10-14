package com.bestdaemon.returntosirandora.game.match;

import com.bestdaemon.returntosirandora.charactersLogic.Character;
import com.bestdaemon.returntosirandora.game.GameCamera;
import com.bestdaemon.returntosirandora.graphics.renderers.WorldRenderer;

import com.bestdaemon.returntosirandora.content.Characters;
import com.bestdaemon.returntosirandora.descriptions.characters.CharacterDescription;

import com.bestdaemon.returntosirandora.descriptions.WorldDescription;
import com.bestdaemon.returntosirandora.content.Worlds;

import com.bestdaemon.returntosirandora.game.gamemode.GameMode;
import com.bestdaemon.returntosirandora.game.gamemode.GameModeTimeDealer;
import com.bestdaemon.returntosirandora.world.World;

public class Match {


    public final World world;
    public final MatchPlayers players;
    public final GameCamera gameCamera;

    // Only this is private
    private final GameMode gameMode;
    private final MatchAudio audio;
    private final WorldRenderer renderer;

    // Redirect
    private boolean goToMenu;
   

    public Match(String chrId, String mapId) {
        WorldDescription worldDescription = Worlds.get(mapId != null ? mapId : "castle");
        CharacterDescription characterDescription = Characters.get(chrId != null ? chrId : "lou");

        // World
        world = new World(worldDescription);


        // Players
        players = new MatchPlayers(characterDescription, world);

        // Audio
        audio = new MatchAudio(worldDescription, players.getPlayer(), players.getKiller());

        // Camera
        gameCamera = new GameCamera();

        // Renderer
        renderer = new WorldRenderer(world, players, gameCamera);

        // GameMode
        gameMode = new GameModeTimeDealer();

    }

    public boolean isGoToMenu(){return goToMenu;}


    public void update(float deltaTime) {
        for (Character character : players.getAll()){
            character.update(deltaTime);
        }

        gameCamera.update(deltaTime, players.getPlayer().getPosition());
        
        audio.update(deltaTime);

        gameMode.update(deltaTime);

        if (gameMode.getState() == GameMode.GameModeState.END){
            goToMenu = true;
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
