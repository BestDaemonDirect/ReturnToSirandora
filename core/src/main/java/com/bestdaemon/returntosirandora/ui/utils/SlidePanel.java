package com.bestdaemon.returntosirandora.ui.utils;

import com.badlogic.gdx.math.Interpolation;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.utils.Layout;

public class SlidePanel {
    private static final float INTRO_TIME = 0.5f;
    private static final float ACTOR_DELAY = 0.15f;

    private final Group wrapper = new Group();
    private final Actor actor;
    private final float offsetY;

    public SlidePanel(Actor actor, float w, float h, float offsetY) {
        this.actor = actor;
        this.offsetY = offsetY;
        wrapper.addActor(actor);
        resize(w, h);
        reset();
    }

    public void resize(float w, float h) {
        actor.setSize(w, h);
        if (actor instanceof Layout) ((Layout) actor).validate();
        wrapper.setSize(w, h);
    }

    public Group wrapper() { return wrapper; }

    public void reset() {
        actor.clearActions();
        actor.setPosition(0, offsetY);
        actor.getColor().a = 0f;
    }

    public void play() {
        actor.clearActions();
        actor.addAction(Actions.delay(ACTOR_DELAY, Actions.parallel(
                Actions.moveTo(0, 0, INTRO_TIME, Interpolation.pow2Out),
                Actions.fadeIn(INTRO_TIME))));
    }
}