package com.bestdaemon.returntosirandora.game.audio.tracks;

import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;
import com.bestdaemon.returntosirandora.GameAssets;
import com.bestdaemon.returntosirandora.game.audio.AudioManager;

public class SoundEffect {
    public enum SoundOrigin{
        LOCAL,
        DISTANCE
    }


    private long currentId = -1;
    private float soundTimer;
    private boolean isPlaying;

    private final Sound sound;

    public Vector2 source;
    public SoundOrigin originType;

    private float pitch = MathUtils.random(0.9f, 1.1f);

    public float volume = 1f;
    public float pan = 0f;

    public SoundEffect(String soundId, float duration, Vector2 source){
        this(soundId, SoundOrigin.LOCAL, duration, source);
    }

    public SoundEffect(String soundId, SoundOrigin originType, float duration, Vector2 source){
        this.sound = GameAssets.instance.getSound(soundId);
        this.source = source;
        this.originType = originType;

        this.soundTimer = duration;
    }

    public SoundEffect(Sound sound, float duration, Vector2 source){
        this(sound, SoundOrigin.LOCAL, duration, source);
    }

    public SoundEffect(Sound sound, SoundOrigin originType, float duration, Vector2 source){
        this.sound = sound;
        this.source = source;
        this.originType = originType;

        this.soundTimer = duration;
    }

    public SoundEffect pitch(float pitch){
        this.pitch = pitch;
        return this;
    }

    public SoundEffect pitch(float minValue, float maxValue){
        pitch = MathUtils.random(minValue, maxValue);
        return this;
    }


    public boolean update(float deltaTime){
        soundTimer -= deltaTime;

        return soundTimer <= 0;
    }


    public void play(){
        if (isPlaying){
            return;
        }

        currentId = AudioManager.instance.playSound(sound, volume, pitch, pan);

        isPlaying = true;
    }

    public void updateSound(){
        if (!isPlaying){
            return;
        }

        AudioManager.instance.setPan(sound, currentId, pan, volume);
        AudioManager.instance.setPitch(sound, currentId, pitch);
    }

}
