package com.bestdaemon.returntosirandora.character.ability;

import com.badlogic.gdx.utils.Array;
import com.bestdaemon.returntosirandora.character.CharacterContract;
import com.bestdaemon.returntosirandora.descriptions.characters.AbilityDescription;
import com.bestdaemon.returntosirandora.game.config.CharacterOptions;
import com.bestdaemon.returntosirandora.interfaces.Listenable;
import com.bestdaemon.utils.Logs;

public class AbilityManager implements Listenable<AbilityManager.AbilityManagerListener> {
    public interface AbilityManagerListener{
        void onApply(Ability ability);
        void onRemove(Ability ability);

        class Adapter implements AbilityManagerListener{
            @Override public void onApply(Ability ability) {}
            @Override public void onRemove(Ability ability) {}
        }
    }

    private final Array<Ability> abilities = new Array<>();
    private final Array<AbilityManagerListener> listeners = new Array<>();

    private final String registerTag;
    private final CharacterContract player;

    private Ability currentAbility;


    public AbilityManager(CharacterContract player){
        this.player = player;

        this.registerTag = "Ability:" + player.description().getId();

        for (AbilityDescription description : player.description().abilities()){
            registerAbility(description);
        }
    }

    private void registerAbility(AbilityDescription description){
        if (abilities.size > CharacterOptions.instance.max_abilities){
            Logs.warning(registerTag, CharacterOptions.instance.max_abilities + " is limit!");
            return;
        }

        if (description.classPath() == null){
            Logs.warning(registerTag, "Incorrect classPath");
            return;
        }

        try{
            Class<?> clazz = Class.forName(description.classPath());

            Ability ability = (Ability) clazz
                    .getDeclaredConstructor(AbilityDescription.class)
                    .newInstance(description);

            abilities.add(ability);
        } catch(Exception exc){
            Logs.warning(registerTag, "Failed to load: " + description.classPath());
        }
    }



    public void apply(int index){
        if (index < 0 || index >= abilities.size){
            return;
        }

        if (player.isStunned() || player.getHealthSystem().isDead()){
            return;
        }

        currentAbility = abilities.get(index);
        currentAbility.apply(player);

        for (AbilityManagerListener listener : listeners){
            listener.onApply(currentAbility);
        }

    }

    public void update(float deltaTime){
        for (Ability ability : abilities){
            if (!ability.isReady()){
                ability.update(player, deltaTime);
            }
        }

        if (currentAbility != null && !currentAbility.isWorking()){
            Ability finished = currentAbility;
            currentAbility = null;

            for (AbilityManagerListener listener : listeners){
                listener.onRemove(finished);
            }
        }
    }


    public boolean canApply(int index){
        return index >= 0
                && index < abilities.size
                && (currentAbility == null || currentAbility.isEnded());
    }


    public Array<Ability> abilities(){
        return abilities;
    }



    @Override
    public void addListener(AbilityManagerListener listener) {
        listeners.add(listener);
    }

    @Override
    public void removeListener(AbilityManagerListener listener) {
        listeners.removeValue(listener, true);
    }
}
