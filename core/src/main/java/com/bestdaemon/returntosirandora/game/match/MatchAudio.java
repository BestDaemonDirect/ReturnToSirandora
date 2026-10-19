package com.bestdaemon.returntosirandora.game.match;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.math.MathUtils;
import com.bestdaemon.returntosirandora.character.Character;
import com.bestdaemon.returntosirandora.descriptions.WorldDescription;
import com.bestdaemon.returntosirandora.game.RTSOptions;
import com.bestdaemon.utils.DistanceUtils;
import com.bestdaemon.utils.UPath;

public class MatchAudio {
    private float chaseVolume = 0f;
    private float worldVolume = 0f;
    private float lpsVolume = 0f;

    private Music WORLD_THEME;
    private Music CHASE_THEME;
    private Music LPS_THEME;

    // For chase theme
    private final Character player;
    private final Character killer;

    public MatchAudio(WorldDescription world, Character player, Character killer){
        FileHandle worldThemePath = UPath.music(world.getWorldThemePath());
        FileHandle chaseThemePath = UPath.music(killer.description.getChaseThemePath());

        if (worldThemePath.exists()){
            WORLD_THEME = Gdx.audio.newMusic(worldThemePath);
            WORLD_THEME.setLooping(true);
            WORLD_THEME.setVolume(0f);
            WORLD_THEME.play();
        }

        if (chaseThemePath.exists()){
            CHASE_THEME = Gdx.audio.newMusic(chaseThemePath);
            CHASE_THEME.setLooping(true);
            CHASE_THEME.setVolume(0f);
            CHASE_THEME.play();
        }
        

        this.player = player;
        this.killer = killer;
    }

    
    

    public void update(float deltaTime) {
        // We must write condition if one player standing play this

        if (player.isKiller()) {
            setVolume(1f, CHASE_THEME);
            
        } else {
            playAsEscaper(deltaTime);
        }
    }

    private void playAsEscaper(float deltaTime) {
    
        float distance = DistanceUtils.between(player.getPosition(), killer.getPosition());

        float targetVolume = DistanceUtils.proximity(distance, killer.description.getChaseDistance());
        

        chaseVolume = MathUtils.lerp(chaseVolume, targetVolume, 5f * deltaTime);
        worldVolume = MathUtils.lerp(worldVolume, 1f - targetVolume, 5f * deltaTime);

        setVolume(worldVolume * RTSOptions.instance.musicVolume, WORLD_THEME);
        setVolume(chaseVolume * RTSOptions.instance.musicVolume, CHASE_THEME);
    }


    // Change volume for World and Chase theme
    private void setVolume(float volume, Music music){
        if (music == null) return;

        volume = MathUtils.clamp(volume, 0f, 1f);

        if (!MathUtils.isEqual(music.getVolume(), volume)) {
            music.setVolume(volume);
        }
    }

    

    // Dispose
    public void dispose() {
        if (WORLD_THEME != null) WORLD_THEME.dispose();
        if (CHASE_THEME != null) CHASE_THEME.dispose();
    }
}
