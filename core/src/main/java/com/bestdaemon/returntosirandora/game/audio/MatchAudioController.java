package com.bestdaemon.returntosirandora.game.audio;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.utils.Array;

import com.bestdaemon.returntosirandora.GameAssets;
import com.bestdaemon.returntosirandora.character.CharacterContract;
import com.bestdaemon.returntosirandora.game.audio.tracks.SoundEffect;
import com.bestdaemon.returntosirandora.game.audio.tracks.Track;
import com.bestdaemon.returntosirandora.game.match.Match;
import com.bestdaemon.utils.DistanceUtils;
import com.bestdaemon.utils.Logs;


public class MatchAudioController {
    public enum ThemeState {
        NORMAL,
        LAST_PERSON,
        SAVE_PERSON
    }

    public static final float SOUND_DISTANCE = 575f;
    public static final float CHASE_DISTANCE = 650f;


    private CharacterContract player;
    private CharacterContract killer;

    private ThemeState currentTheme = ThemeState.NORMAL;

    private final Array<SoundEffect> soundEffects = new Array<>();

    private final Track customTrack;
    private final Track worldTrack;
    private final Track chaseTrack;
    private final Track lastTrack;
    private final Track saveTrack;

    public MatchAudioController(Match match){

        this.player = match.getPlayers().getPlayer();
        this.killer = match.getPlayers().getKiller();

        customTrack = new Track(null);

        worldTrack = new Track(GameAssets.instance.getMusic(match.getWorld().description().worldTheme()));
        chaseTrack = new Track(GameAssets.instance.getMusic(killer.description().chaseTheme()));

        lastTrack = new Track(GameAssets.instance.getMusic(player.description().lastTheme()));
        saveTrack = new Track(GameAssets.instance.getMusic(player.description().saveTheme()));
    }

    public void reload(Match match){
        this.player = match.getPlayers().getPlayer();
        this.killer = match.getPlayers().getKiller();

        customTrack.setMusic(null);

        worldTrack.setMusic(GameAssets.instance.getMusic(match.getWorld().description().worldTheme()));
        chaseTrack.setMusic(GameAssets.instance.getMusic(killer.description().chaseTheme()));

        lastTrack.setMusic(GameAssets.instance.getMusic(player.description().lastTheme()));
        saveTrack.setMusic(GameAssets.instance.getMusic(player.description().saveTheme()));
    }

    public void setState(ThemeState themeState){
        currentTheme = themeState;
    }

    public Track lastTrack(){return lastTrack;}
    public Track customTrack(){return customTrack;}

    public void addSound(SoundEffect soundEffect){
        soundEffects.add(soundEffect);
    }

    public void stopAll(){
        customTrack.stop();
        saveTrack.stop();
        lastTrack.stop();
        chaseTrack.stop();
        worldTrack.stop();


    }

    public void update(float deltaTime){
        float distance = player.getPosition().dst(killer.getPosition());
        float targetVolume = DistanceUtils.proximity(distance, CHASE_DISTANCE);
        float alpha = DistanceUtils.deltaAlpha(deltaTime * 1.5f);

        for (int i = soundEffects.size - 1; i >= 0; i--){
            Logs.info(soundEffects.size + "");
            SoundEffect soundEffect = soundEffects.get(i);

            soundEffect.play();

            if (soundEffect.originType == SoundEffect.SoundOrigin.LOCAL){
                soundEffects.removeIndex(i);
                continue;
            }

            boolean canDelete = soundEffect.update(deltaTime);
            float soundDistance = player.getPosition().dst(soundEffect.source);
            float dx = soundEffect.source.x - player.getPosition().x;


            soundEffect.volume = DistanceUtils.proximity(soundDistance, SOUND_DISTANCE);
            soundEffect.pan = MathUtils.clamp(dx / SOUND_DISTANCE, -1f, 1f);

            soundEffect.updateSound();


            if (canDelete){
                soundEffects.removeIndex(i);
            }
        }


        if (customTrack.getMusic() != null){
            customTrack.play();
            customTrack.setVolume(1f);
            customTrack.stopOtherMusic(lastTrack.getMusic());
            customTrack.stopOtherMusic(chaseTrack.getMusic());
            customTrack.stopOtherMusic(saveTrack.getMusic());
            worldTrack.stop();

        } else if (currentTheme == ThemeState.SAVE_PERSON && player.isProtector()){
            saveTrack.play();
            saveTrack.setVolume(1f);
            saveTrack.stopOtherMusic(customTrack.getMusic());
            saveTrack.stopOtherMusic(lastTrack.getMusic());
            saveTrack.stopOtherMusic(chaseTrack.getMusic());
            worldTrack.stop();

        } else if (currentTheme == ThemeState.LAST_PERSON){
            lastTrack.play();
            lastTrack.setVolume(1f);
            lastTrack.stopOtherMusic(customTrack.getMusic());
            lastTrack.stopOtherMusic(saveTrack.getMusic());
            lastTrack.stopOtherMusic(chaseTrack.getMusic());
            worldTrack.stop();

        } else {
            worldTrack.play();
            chaseTrack.play();
            chaseTrack.stopOtherMusic(customTrack.getMusic());
            chaseTrack.stopOtherMusic(saveTrack.getMusic());
            chaseTrack.stopOtherMusic(lastTrack.getMusic());

            if (!player.isKiller()){

                chaseTrack.volume = MathUtils.lerp(chaseTrack.volume, targetVolume, alpha);
                worldTrack.volume = MathUtils.lerp(worldTrack.volume, 1f - targetVolume, alpha);

                chaseTrack.setVolume();
                worldTrack.setVolume();
            } else {
                chaseTrack.setVolume(1f);
                worldTrack.setVolume(0f);
            }
        }
    }
}
