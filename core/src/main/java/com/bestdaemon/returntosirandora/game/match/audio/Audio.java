package com.bestdaemon.returntosirandora.game.match.audio;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.math.MathUtils;


import com.bestdaemon.returntosirandora.character.Character;
import com.bestdaemon.returntosirandora.descriptions.WorldDescription;
import com.bestdaemon.returntosirandora.game.RTSOptions;
import com.bestdaemon.utils.DistanceUtils;
import com.bestdaemon.utils.ULogs;
import com.bestdaemon.utils.UPath;


public class Audio {
    // Flags
    private MusicFlag lastEffect = new MusicFlag();
    private MusicFlag saveThemEffect = new MusicFlag();

    // Volumes
    private float chaseVolume = 0f;
    private float worldVolume = 0f;

    // Themes
    private Music WORLD_THEME;
    private Music CHASE_THEME;

    private Music LPS_THEME;
    private Music PSH_THEME;

    // For chase theme
    private final Character player;
    private final Character killer;

    public Audio(WorldDescription world, Character player, Character killer){
        FileHandle worldThemePath = UPath.music(world.getWorldThemePath());
        FileHandle chaseThemePath = UPath.music(killer.description.getChaseThemePath());

        FileHandle lpsThemePath = UPath.music(player.description.getLastThemePath());
        FileHandle pshThemePath = UPath.music(player.description.getSaveThemePath());

        WORLD_THEME = loadMusic(worldThemePath, 0);
        CHASE_THEME = loadMusic(chaseThemePath, 0);

        // Play this
        play(WORLD_THEME);
        play(CHASE_THEME);

        // LMS - Protector Save Him\Her
        if (!player.isKiller()){
            LPS_THEME = loadMusic(lpsThemePath, 1);
        }

        if (player.isProtector()){
            PSH_THEME = loadMusic(pshThemePath, 1);
        }

        this.player = player;
        this.killer = killer;
    }

    public Music loadMusic(FileHandle musicPath, float volume){
        Music music;

        if (musicPath.exists()){
            music = Gdx.audio.newMusic(musicPath);
            music.setLooping(true);
            music.setVolume(volume);
        } else {
            ULogs.error("Audio", musicPath + " does not exists!");
            return null;
        }

        return music;
    }

    // Stop and play
    public void stop(Music music){
        if (music == null || !music.isPlaying()) return;

        music.stop();
    }

    public void play(Music music){
        if (music == null || music.isPlaying()) return;

        music.play();
    }


    public MusicFlag getLastEffect(){
        return lastEffect;
    }

    public MusicFlag getSaveThemEffect(){
        return saveThemEffect;
    }

    
    // Main logic
    public void update(float deltaTime) {
        // Effect
        if (saveThemEffect.isTurn() && player.isProtector()){
            play(PSH_THEME);
            stop(LPS_THEME);
            stop(WORLD_THEME);
            stop(CHASE_THEME);
            return;

        } else if (lastEffect.isTurn() && !player.isKiller()){
            play(LPS_THEME);
            stop(WORLD_THEME);
            stop(CHASE_THEME);
            return;

        } else {
            play(WORLD_THEME);
            play(CHASE_THEME);
            stop(LPS_THEME);
            stop(PSH_THEME);
        }


        if (player.isKiller()) {
            setVolume(1f, CHASE_THEME);
            
        } else {
            controlDistance(deltaTime);
        }
    }


    private void controlDistance(float deltaTime) {
    
        float distance = DistanceUtils.between(player.getPosition(), killer.getPosition());

        float targetVolume = DistanceUtils.proximity(distance, killer.description.getChaseDistance());
        

        chaseVolume = MathUtils.lerp(chaseVolume, targetVolume, 5f * deltaTime);
        worldVolume = MathUtils.lerp(worldVolume, 1f - targetVolume, 5f * deltaTime);

        setVolume(worldVolume * RTSOptions.instance.musicVolume, WORLD_THEME);
        setVolume(chaseVolume * RTSOptions.instance.musicVolume, CHASE_THEME);
    }


    // Change volume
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
        if (LPS_THEME != null) LPS_THEME.dispose();
        if (PSH_THEME != null) PSH_THEME.dispose();
    }
}
