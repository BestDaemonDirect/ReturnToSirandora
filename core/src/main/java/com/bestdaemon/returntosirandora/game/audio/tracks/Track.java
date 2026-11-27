package com.bestdaemon.returntosirandora.game.audio.tracks;

import com.badlogic.gdx.audio.Music;
import com.bestdaemon.returntosirandora.game.audio.AudioManager;

public class Track {
    private Music music;

    public float volume = 0f;

    public Track(Music music){
        this.music = music;
        setVolume();
    }

    public void setMusic(Music music){
        this.music = music;
    }

    public Music getMusic(){
        return music;
    }

    public void setVolume(float musicVolume){
        AudioManager.instance.setVolume(musicVolume, music);
    }

    public void setVolume(){
        AudioManager.instance.setVolume(volume, music);
    }


    public void pause(){
        AudioManager.instance.pause(music);
    }

    public void play(){
        AudioManager.instance.play(music);
    }

    public void stop(){
        AudioManager.instance.stop(music);
    }

    public void stopOtherMusic(Music other){
        if (music != null && music != other){
            AudioManager.instance.stop(other);
        }
    }
}
