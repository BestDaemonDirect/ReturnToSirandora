package com.bestdaemon.returntosirandora.game.audio;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.utils.Array;

import com.bestdaemon.returntosirandora.character.CharacterContract;
import com.bestdaemon.returntosirandora.game.audio.staff.SoundEffect;
import com.bestdaemon.returntosirandora.game.audio.staff.Track;
import com.bestdaemon.returntosirandora.game.match.Match;
import com.bestdaemon.utils.DistanceUtils;


public class MatchAudioController {
    public enum ThemeState {
        DEFAULT,
        LAST_PERSON,
        SAVE_PERSON,
        ENDING
    }

    public static final float SOUND_DISTANCE = 575f;
    public static final float CHASE_DISTANCE = 650f;

    public static final float FADE_I = 0.35f;
    public static final float FADE_II = 0.55f;


    private final CharacterContract player;
    private final CharacterContract killer;

    private ThemeState currentTheme;

    private final Array<SoundEffect> soundEffects = new Array<>();

    private final Track worldTrack;
    private final Track chaseTrack;
    private final Track lastTrack;
    private final Track saveTrack;

    public MatchAudioController(Match match){
        this.player = match.getPlayers().getPlayer();
        this.killer = match.getPlayers().getKiller();

        currentTheme = ThemeState.DEFAULT;

        // Tracks
        worldTrack = new Track(match.getWorld().description().musicId());
        chaseTrack = new Track(killer.description().getId() + ":chase");

        lastTrack = Track.empty().setMusic("default:lms");
        saveTrack = Track.empty();

        if (player.isProtector()){
            saveTrack.setMusic(player.description().getId() + ":save");
        }

    }


    public void setState(ThemeState themeState){
        if (currentTheme == ThemeState.ENDING){
            return;
        }

        currentTheme = themeState;
    }

    public Track lastTrack(){
        return lastTrack;
    }

    public void addSound(SoundEffect soundEffect){
        soundEffects.add(soundEffect);
    }


    public void update(float deltaTime){
        float distance = player.getPosition().dst(killer.getPosition());
        float targetVolume = DistanceUtils.proximity(distance, CHASE_DISTANCE);
        float alpha = DistanceUtils.deltaAlpha(deltaTime * 3f);


        for (int i = soundEffects.size - 1; i >= 0; i--){
            SoundEffect soundEffect = soundEffects.get(i);

            soundEffect.play();

            if (soundEffect.originType == SoundEffect.SoundOrigin.LOCAL){
                soundEffects.removeIndex(i);
                continue;
            }

            boolean canDelete = soundEffect.update(deltaTime);
            float soundDistance = player.getPosition().dst(soundEffect.source);
            float soundDirx = soundEffect.source.x - player.getPosition().x;


            soundEffect.volume = DistanceUtils.proximity(soundDistance, SOUND_DISTANCE);
            soundEffect.pan = MathUtils.clamp(soundDirx / SOUND_DISTANCE, -1f, 1f);

            soundEffect.updateSound();

            if (canDelete){
                soundEffects.removeIndex(i);
            }
        }


        if (currentTheme == ThemeState.ENDING) {
            lastTrack.fadeOut(deltaTime * FADE_II, true);
            saveTrack.fadeOut(deltaTime * FADE_II, true);
            chaseTrack.fadeOut(deltaTime * FADE_II, true);
            worldTrack.fadeOut(deltaTime * FADE_II, true);

        } else if (currentTheme == ThemeState.SAVE_PERSON && player.isProtector()){
            saveTrack.play().fadeIn(deltaTime * FADE_I);
            lastTrack.fadeOut(deltaTime * FADE_I, true);
            chaseTrack.fadeOut(deltaTime * FADE_I, true);
            worldTrack.fadeOut(deltaTime * FADE_I, true);

        } else if (currentTheme == ThemeState.LAST_PERSON){
            lastTrack.play().fadeIn(deltaTime * FADE_I);
            saveTrack.fadeOut(deltaTime * FADE_I, true);
            chaseTrack.fadeOut(deltaTime * FADE_I, true);
            worldTrack.fadeOut(deltaTime * FADE_I, true);

        } else {
            worldTrack.play();
            chaseTrack.play();
            saveTrack.fadeOut(deltaTime * FADE_I, true);
            lastTrack.fadeOut(deltaTime * FADE_I, true);

            if (!player.isKiller()){

                chaseTrack.volume = MathUtils.lerp(chaseTrack.volume, targetVolume, alpha);
                worldTrack.volume = MathUtils.lerp(worldTrack.volume, 1f - targetVolume, alpha);

                chaseTrack.setVolume();
                worldTrack.setVolume();
            } else {
                chaseTrack.fadeIn(deltaTime * FADE_II);
                worldTrack.setVolume(0f);
            }
        }
    }
}
