package com.bestdaemon.returntosirandora.character.effects;

import com.bestdaemon.returntosirandora.character.effects.imp.ShieldEffect;
import com.bestdaemon.returntosirandora.character.effects.imp.GhostEffect;
import com.bestdaemon.returntosirandora.character.effects.imp.StunEffect;
import com.bestdaemon.returntosirandora.character.effects.imp.SpeedModifier;
import com.bestdaemon.returntosirandora.character.effects.imp.StaminaModifier;
import com.bestdaemon.returntosirandora.character.effects.imp.HealthModifier;
import com.bestdaemon.returntosirandora.character.effects.imp.InfinityStamina;
import com.bestdaemon.returntosirandora.character.effects.imp.InvincibleEffect;

public class Effects {
    // Stun
    public static final StunEffect STUN_EFFECT_I =
            new StunEffect(1.2f).info("stun", "Stun Effect I", "EffectStun", 1);

    public static final StunEffect STUN_EFFECT_II =
            new StunEffect(2.7f).info("stun", "Stun Effect II", "EffectStun", 2);

    public static final StunEffect STUN_EFFECT_III =
            new StunEffect(3.5f).info("stun", "Stun Effect III", "EffectStun", 3);

    // Speed
    public static final SpeedModifier BETTER_SPEED_EFFECT_I =
            new SpeedModifier(1.5f, 0.5f, true)
                    .info("fast", "Better Speed I", "EffectSpeed", 1);
    public static final SpeedModifier BETTER_SPEED_EFFECT_II =
            new SpeedModifier(3.5f, 0.5f, true)
                    .info("fast", "Better Speed II", "EffectSpeed", 2);

    public static final SpeedModifier WORTH_SPEED_EFFECT_I =
            new SpeedModifier(3.5f, 0.5f, false)
                    .info("slow", "Worth Speed I", "EffectSpeedDrain", 1);
    public static final SpeedModifier WORTH_SPEED_EFFECT_II =
            new SpeedModifier(3.5f, 0.5f, false)
                    .info("slow", "Worth Speed II", "EffectSpeedDrain", 2);

    // Stamina
    public static final StaminaModifier BETTER_STAMINA_I =
            new StaminaModifier(1.5f, 0.5f, true)
                    .info("st-fast", "Better Stamina I", "EffectStamina", 1);
    public static final StaminaModifier BETTER_STAMINA_II =
            new StaminaModifier(3.5f, 0.5f, true)
                    .info("st-fast", "Better Stamina II", "EffectStamina", 2);

    public static final StaminaModifier WORTH_STAMINA_I =
            new StaminaModifier(1.5f, 0.5f, false)
                    .info("st-slow", "Worth Stamina I", "EffectStaminaDrain", 1);
    public static final StaminaModifier WORTH_STAMINA_II =
            new StaminaModifier(3.5f, 0.5f, false)
                    .info("st-slow", "Worth Stamina II", "EffectStaminaDrain", 2);

    // Health
    public static final HealthModifier REGENERATION_I = null;
    public static final HealthModifier REGENERATION_II = null;

    public static final HealthModifier POISONING_I = null;
    public static final HealthModifier POISONING_II = null;


    // Shield
    public static final ShieldEffect SHIELD_EFFECT_I = null; // 5%
    public static final ShieldEffect SHIELD_EFFECT_II = null; // 25%
    public static final ShieldEffect SHIELD_EFFECT_III = null; // 45%
    public static final ShieldEffect SHIELD_EFFECT_IV = null; // 75%
    public static final ShieldEffect SHIELD_EFFECT_V = null; // 90%

    // Invincible
    public static final InvincibleEffect INVINCIBLE_EFFECT_I =
            new InvincibleEffect(1f)
                    .info("invincible", "Invincible I", "EffectInvincible", 1);
    public static final InvincibleEffect INVINCIBLE_EFFECT_II =
            new InvincibleEffect(3f)
                    .info("invincible", "Invincible II", "EffectInvincible", 2);

    // Infinity Stamina
    public static final InfinityStamina INFINITY_STAMINA_I =
            new InfinityStamina(3f)
                    .info("endurance", "Endurance I", "EffectInfinityStamina", 1);
    public static final InfinityStamina INFINITY_STAMINA_II =
            new InfinityStamina(5.6f)
                    .info("endurance", "Endurance II", "EffectInfinityStamina", 2);

    // Cool
    public static final GhostEffect GHOST_EFFECT =
            new GhostEffect(7f).info("ghost", "Ghost Effect", "EffectGhost", 0);

}
