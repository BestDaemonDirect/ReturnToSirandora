package com.bestdaemon.returntosirandora.game.audio.staff;

import com.badlogic.gdx.audio.Music;
import com.bestdaemon.returntosirandora.GameAssets;
import com.bestdaemon.returntosirandora.game.audio.AudioManager;

public class Track {
    private Music music;
    public float volume = 0f;


    public static Track empty() {
        return new Track();
    }

    private Track() {
        this.music = null;
    }

    public Track(String musicId){
        this(GameAssets.instance.getMusic(musicId));
    }

    public Track(Music music){
        this.music = music;
        setVolume();
    }



    // Music
    public Track setNull(){
        music = null;
        return this;
    }

    public Track setMusic(String musicId){
        return setMusic(GameAssets.instance.getMusic(musicId));
    }

    public Track setMusic(Music music){
        this.music = music;
        setVolume();
        return this;
    }

    public Music getMusic(){
        return music;
    }




    // Set Volume
    public Track setVolume(float musicVolume){
        AudioManager.instance.setVolume(musicVolume, music);
        return this;
    }

    public Track setVolume(){
        AudioManager.instance.setVolume(volume, music);
        return this;
    }



    // Pause
    public Track pause(){
        AudioManager.instance.pause(music);
        return this;
    }



    // Play
    public Track play(){
        AudioManager.instance.play(music);
        return this;
    }


    // Fade
    public Track fadeOut(float fade){
        return fadeOut(fade, false);
    }

    public Track fadeOut(float fade, boolean needStop){
        volume = Math.max(0f, volume - fade);

        setVolume();

        if (volume <= 0 && needStop){
            stop();
        }

        return this;
    }

    public Track fadeIn(float fade){
        volume = Math.min(1f, volume + fade);

        return setVolume();
    }


    // Stop
    public Track stop(){
        AudioManager.instance.stop(music);
        return this;
    }
}
