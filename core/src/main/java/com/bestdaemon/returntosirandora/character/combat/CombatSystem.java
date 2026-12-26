package com.bestdaemon.returntosirandora.character.combat;

import com.badlogic.gdx.math.Vector2;
import com.bestdaemon.returntosirandora.character.CharacterContract;
import com.bestdaemon.returntosirandora.descriptions.characters.CombatDescription;
import com.bestdaemon.utils.Logs;

import java.lang.reflect.Constructor;

public class CombatSystem {
    private static class AttackLoader {
        private AttackLoader() {}

        static Constructor<? extends CombatAttack> load(String tag, String classPath) {
            if (classPath == null || classPath.isEmpty()) {
                Logs.warning(tag, "classPath is null.");
                return null;
            }
            try {
                return Class.forName(classPath)
                        .asSubclass(CombatAttack.class)
                        .getConstructor(CharacterContract.class, Vector2.class);
            } catch (ReflectiveOperationException | ClassCastException e) {
                Logs.warning(tag, "Failed to load attack: " + classPath);
                return null;
            }
        }

        static CombatAttack create(String tag, Constructor<? extends CombatAttack> constructor,
                CharacterContract owner, Vector2 dir) {
            try {
                return constructor.newInstance(owner, dir);
            } catch (ReflectiveOperationException e) {
                Logs.warning(tag, "Failed to create attack: " + e.getMessage());
                return null;
            }
        }
    }

    private final String registerTag;

    private final Constructor<? extends CombatAttack> combatConstructor;
    private final CharacterContract player;
    private float coolDown;

    private float coolDownTimer;

    public CombatSystem(CharacterContract player){
        this.player = player;
        this.registerTag = "Combat:" + player.description().getId();

        if (player.description().isSurvival()) {
            this.combatConstructor = null;
            return;
        }

        CombatDescription combat = player.description().combat();

        this.coolDown = combat.coolDown();
        this.combatConstructor = AttackLoader.load(registerTag, combat.classPath());


    }


    public boolean isEnabled() {
        return combatConstructor != null;
    }

    public void control(float deltaTime) {
        if (combatConstructor == null) return;
        coolDownTimer += deltaTime;
    }


    public void attack(Vector2 dir){
        if (combatConstructor == null) return;
        if (coolDownTimer < coolDown || player.getHealthSystem().isDead()) return;

        CombatAttack attack = AttackLoader.create(registerTag, combatConstructor, player, dir);
        if (attack == null) return;

        coolDownTimer = 0;
        player.world().addAttack(attack);
    }
}
