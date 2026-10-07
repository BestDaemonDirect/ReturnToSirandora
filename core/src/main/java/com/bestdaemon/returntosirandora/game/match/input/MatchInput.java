package com.bestdaemon.returntosirandora.game.match.input;

import com.badlogic.gdx.Input;
import com.badlogic.gdx.InputAdapter;
import com.badlogic.gdx.math.Vector2;
import com.bestdaemon.returntosirandora.abilityLogic.AbilityManager.AbilityType;
import com.bestdaemon.returntosirandora.charactersLogic.BaseCharacter;
import com.bestdaemon.returntosirandora.game.GameCamera;
import com.bestdaemon.returntosirandora.game.match.Match;

import com.bestdaemon.returntosirandora.charactersLogic.Character;
import com.bestdaemon.utils.ULogs;

public class MatchInput extends InputAdapter{
    private final GameCamera camera;
    private final Character player;

    private final Vector2 attackJoystickStart = new Vector2();

    private final Vector2 attackJoystickPosition = new Vector2();

    private final Vector2 attackDirection = new Vector2();

    private static final float ATTACK_JOYSTICK_RADIUS = 100f;

    private boolean attackJoystickActive;

    public MatchInput(Match match){
        this.camera = match.gameCamera;
        this.player = match.players.getPlayer();
    }   

    @Override
    public boolean keyDown(int keycode) {
        // If Keys.Pressed and otherAbility.dontWorking and thatAbility.isButton

        // Ability 1
        if (keycode == Input.Keys.Q && !player.ability2.isWorking() && player.ability1.getType() == AbilityType.BUTTON){
            player.ability1.apply(player);
            return true;
        }

        // Ability 2
        else if (keycode == Input.Keys.E && !player.ability1.isWorking() && player.ability2.getType() == AbilityType.BUTTON){
            player.ability2.apply(player);
            return true;
        }

        return false;
    }

    // Camera zoom
    @Override 
    public boolean scrolled(float amountX, float amountY){
        if (player.getCurrentState() == BaseCharacter.CharacterState.GHOST) {
            camera.changeZoom(amountY * 0.1f);
            return true;
        }

        return false;

    }

    @Override
    public boolean touchDown(int screenX, int screenY, int pointer, int button) {

        // Пока считаем любое касание/клик атакующим джойстиком
        attackJoystickStart.set(screenX, screenY);
        attackJoystickPosition.set(screenX, screenY);

        attackDirection.setZero();

        attackJoystickActive = true;

        return true;
    }

    @Override
    public boolean touchDragged(int screenX, int screenY, int pointer) {

        if (!attackJoystickActive)
            return false;

        attackJoystickPosition.set(screenX, screenY);


        attackDirection.set(attackJoystickPosition).sub(attackJoystickStart);

        if (attackDirection.len() > ATTACK_JOYSTICK_RADIUS) {
            attackDirection.setLength(ATTACK_JOYSTICK_RADIUS);
        }


        if (attackDirection.len2() > 0.01f) {
            attackDirection.nor();
        }

        ULogs.info(attackDirection.toString());

        return true;
    }

    @Override
    public boolean touchUp(int screenX, int screenY, int pointer, int button) {

        if (!attackJoystickActive)
            return false;

        attackJoystickActive = false;
        attackDirection.setZero();

        return true;
    }


    public boolean isAttackJoystickActive() {
        return attackJoystickActive;
    }

    public Vector2 getAttackDirection() {
        return attackDirection;
    }

    public Vector2 getAttackJoystickStart() {
        return attackJoystickStart;
    }

    public Vector2 getAttackJoystickPosition() {
        return attackJoystickPosition;
    }
}
