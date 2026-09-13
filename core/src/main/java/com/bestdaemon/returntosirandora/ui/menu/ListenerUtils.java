package com.bestdaemon.returntosirandora.ui.menu;


import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.EventListener;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.InputListener;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.utils.Align;
import com.bestdaemon.returntosirandora.scenes.Menu;


public class ListenerUtils{
    public static EventListener redirect(String sceneName, Menu menu){
        return new ClickListener(){
            @Override
            public void clicked(InputEvent event, float x, float y){
                menu.redirect(sceneName);
            }
        };
    }


     public static InputListener scaleHover(Actor mainActor) {
        mainActor.setOrigin(Align.center);
        return new InputListener() {
            @Override
            public boolean touchDown(InputEvent event, float x, float y, int pointer, int button) {
                mainActor.clearActions();
                mainActor.addAction(Actions.scaleTo(0.9f, 0.9f, 0.15f));
                return true;
            }

            @Override
            public void touchUp(InputEvent event, float x, float y, int pointer, int button) {
                mainActor.clearActions();
                mainActor.addAction(Actions.scaleTo(1f, 1f, 0.15f));
            }
        };
    }

}