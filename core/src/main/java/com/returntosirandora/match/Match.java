package com.returntosirandora.match;

import com.returntosirandora.world.World;
import com.returntosirandora.content.maps.WorldDescription;
import com.returntosirandora.content.maps.Worlds;
import com.returntosirandora.utils.UPath;

public class Match {
    public static enum MatchState {
        STARTING,
        PROCESSING,
        END,
        RESULT,
        REDIRECT
    }

    private World world;

    private MatchRenderer renderer;
    private MatchPlayers players;
    private MatchAudio audio;

    private MatchState matchState = MatchState.STARTING;

    public Match(String chrId, float masterVolume) {
        WorldDescription worldDesc = Worlds.get("castle");

        // Players
        this.players = new MatchPlayers(chrId, worldDesc);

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

    public MatchState getState() {
        return matchState;
    }

    public MatchPlayers getPlayers() {
        return players;
    }

    public void update(float deltaTime) {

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
