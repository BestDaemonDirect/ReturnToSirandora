package com.returntosirandora.match;

import com.returntosirandora.World;
import com.returntosirandora.content.maps.WorldDescription;
import com.returntosirandora.content.maps.Worlds;
import com.returntosirandora.utils.UPath;

public class Match {
    public World world;
    public float timer;

    private MatchRenderer renderer;
    private MatchPlayers players;
    private MatchAudio audio;

    public Match(String chrId, float masterVolume) {
        this.timer = 300f;

        this.players = new MatchPlayers(chrId);

        WorldDescription worldDesc = Worlds.get("castle");

        // Audio
        this.audio = new MatchAudio(
                UPath.music(worldDesc.getWorldThemePath()),
                UPath.music("chase/dreadmatrix.wav"),
                masterVolume);

        this.audio.setPlayer(players.getPlayer());
        this.audio.setCharacters(players.getCharacters());

        // World
        this.world = new World(UPath.maps(worldDesc.getTmxPath()));

        // Renderer
        this.renderer = new MatchRenderer(world, players);

    }

    public void update(float deltaTime) {
        timer -= deltaTime;

        players.update(deltaTime);
        audio.update(deltaTime);

    }

    public void resize(int width, int height) {
        renderer.resize(width, height);
    }

    public void render() {
        renderer.render();
    }

    public void dispose() {
        renderer.dispose();

        players.dispose();
        world.dispose();
        audio.dispose();

    }

}
