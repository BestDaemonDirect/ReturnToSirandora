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
    public static final StunEffect STUN_EFFECT_I = new StunEffect(1.2f, "Stun Effect I", 1);
    public static final StunEffect STUN_EFFECT_II = new StunEffect(2.7f, "Stun Effect II", 2);
    public static final StunEffect STUN_EFFECT_III = new StunEffect(3.5f, "StunEffect III", 3);

    // Speed
    public static final SpeedModifier BETTER_SPEED_EFFECT_I = null;
    public static final SpeedModifier BETTER_SPEED_EFFECT_II = null;

    public static final SpeedModifier WORTH_SPEED_EFFECT_I = null;
    public static final SpeedModifier WORTH_SPEED_EFFECT_II = null;

    // Stamina
    public static final StaminaModifier BETTER_STAMINA_I = null;
    public static final StaminaModifier BETTER_STAMINA_II = null;

    public static final StaminaModifier WORTH_STAMINA_I = null;
    public static final StaminaModifier WORTH_STAMINA_II = null;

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
    public static final InvincibleEffect INVINCIBLE_EFFECT_I = new InvincibleEffect(1f);
    public static final InvincibleEffect INVINCIBLE_EFFECT_II = new InvincibleEffect(3f);

    // Infinity Stamina
    public static final InfinityStamina INFINITY_STAMINA_I = new InfinityStamina(3f, "Endurance I", 1);
    public static final InfinityStamina INFINITY_STAMINA_II = new InfinityStamina(5.6f, "Endurance II", 2);

    // Cool
    public static final GhostEffect GHOST_EFFECT = new GhostEffect(7f);

}
