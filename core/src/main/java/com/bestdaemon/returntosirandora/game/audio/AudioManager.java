package com.bestdaemon.returntosirandora.game.audio;

import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.math.MathUtils;
import com.bestdaemon.returntosirandora.GameAssets;
import com.bestdaemon.returntosirandora.game.config.Options;

public class AudioManager {
    public static final AudioManager instance = new AudioManager();


    /// Sound methods
    public void setVolume(Sound sound, long insId, float volume){
        if (sound != null){
            sound.setVolume(insId, volume * Options.instance.sfxVolume);
        }
    }

    public void setPan(Sound sound, long insId, float pan, float volume){
        if (sound != null){
            sound.setPan(insId, pan,volume * Options.instance.sfxVolume);
        }
    }

    public void setPitch(Sound sound, long insId, float pitch){
        if (sound != null){
            sound.setPitch(insId, pitch);
        }
    }

    public void stopSound(Sound sound){
        if (sound != null){
            sound.stop();
        }
    }

    public void stopSound(Sound sound, long insId){
        if (sound != null){
            sound.stop(insId);
        }
    }


    public long playSound(Sound sound){
        if (sound == null){
            return -1;
        }

        return sound.play(Options.instance.sfxVolume);
    }


    public long playSound(Sound sound, float volume, float pitch, float pan){
        if (sound == null){
            return -1;
        }

        return sound.play(volume * Options.instance.sfxVolume, pitch, pan);
    }



    /// Play music
    public void play(String musicId){
        play(GameAssets.instance.getMusic(musicId));
    }


    public void play(Music music){
        if (music == null || music.isPlaying()){
            return;
        }

        if (!music.isLooping()){
            music.setLooping(true);
        }

        music.play();
    }

    /// Pause
    public void pause(String musicId){
        pause(GameAssets.instance.getMusic(musicId));
    }

    public void pause(Music music){
        if (music == null || !music.isPlaying()){
            return;
        }

        music.pause();
    }


    /// Stop
    public void stop(String musicId){
        stop(GameAssets.instance.getMusic(musicId));
    }

    public void stop(Music music){
        if (music == null) {
            return;
        }

        music.stop();
    }

    /// SetVolume
    public void setVolume(float volume, String musicId){
        setVolume(volume, GameAssets.instance.getMusic(musicId));
    }

    public void setVolume(float volume, Music music){
        if (music == null) {
            return;
        }

        volume = MathUtils.clamp(volume * Options.instance.musicVolume, 0f, 1f);

        if (!MathUtils.isEqual(music.getVolume(), volume)) {
            music.setVolume(volume);
        }
    }
}
