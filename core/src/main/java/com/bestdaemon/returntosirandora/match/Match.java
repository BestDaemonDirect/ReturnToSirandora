package com.bestdaemon.returntosirandora.match;

import com.bestdaemon.returntosirandora.world.World;
import com.bestdaemon.utils.UPath;
import com.bestdaemon.returntosirandora.camera.GameCamera;
import com.bestdaemon.returntosirandora.content.maps.MapDescription;
import com.bestdaemon.returntosirandora.content.maps.Maps;

import com.bestdaemon.returntosirandora.graphics.renderers.MatchRenderer;

public class Match {


    public final World world;

    public final MatchRenderer renderer;
    public final MatchPlayers players;
    public final MatchAudio audio;
    public final GameCamera gameCamera;
   

    public Match(String chrId, String mapId) {
        MapDescription worldDesc = Maps.get(mapId);

        // World
        this.world = new World(UPath.maps(worldDesc.getTmxPath()));

        // Players
        this.players = new MatchPlayers(chrId, worldDesc);
        this.players.setWorldBlocks(this.world.getTiles());


        // Audio
        this.audio = new MatchAudio(UPath.music(worldDesc.getWorldThemePath()), UPath.music(players.getKiller().getDescription().getChaseThemePath()));

        this.audio.setPlayer(players.getPlayer());
        this.audio.setCharacters(players.getCharacters());

        // Camera
        this.gameCamera = new GameCamera();

        // Renderer
        this.renderer = new MatchRenderer(world, players, gameCamera);

    }


    public void update(float deltaTime) {

        players.getPlayer().update(deltaTime);
        
        audio.update(deltaTime);

        renderer.update(deltaTime);

    }

    public void resize(int width, int height) {
        renderer.resize(width, height);
    }

    public void render(float deltaTime) {
        renderer.render(deltaTime);
    }

    public void dispose() {
        renderer.dispose();

        world.dispose();
        audio.dispose();

    }

}
