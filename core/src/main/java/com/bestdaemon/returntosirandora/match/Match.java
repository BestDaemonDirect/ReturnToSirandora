package com.bestdaemon.returntosirandora.match;

import com.bestdaemon.returntosirandora.camera.GameCamera;
import com.bestdaemon.returntosirandora.content.maps.MapDescription;
import com.bestdaemon.returntosirandora.content.maps.Maps;
import com.bestdaemon.returntosirandora.graphics.renderers.MatchRenderer;
import com.bestdaemon.returntosirandora.world.World;
import com.bestdaemon.utils.UPath;

public class Match {


    public final World world;
    public final MatchPlayers players;
    public final GameCamera gameCamera;

    // Only this is private
    private final MatchAudio audio;
    private final MatchRenderer renderer;
   

    public Match(String chrId, String mapId) {
        MapDescription worldDesc = Maps.get(mapId);

        // World
        this.world = new World(UPath.maps(worldDesc.getTmxPath()));

        // Players
        this.players = new MatchPlayers(chrId, worldDesc);
        this.players.setWorldBlocks(this.world.getTiles());


        // Audio
        this.audio = new MatchAudio(worldDesc, players.getPlayer(), players.getKiller());


        // Camera
        this.gameCamera = new GameCamera();

        // Renderer
        this.renderer = new MatchRenderer(world, players, gameCamera);

    }


    public void update(float deltaTime) {
        players.getPlayer().update(deltaTime);

        gameCamera.update(deltaTime, players.getPlayer().getPosition());
        
        audio.update(deltaTime);


    }

    public void resize(int width, int height) {
        gameCamera.resize(width, height);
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
