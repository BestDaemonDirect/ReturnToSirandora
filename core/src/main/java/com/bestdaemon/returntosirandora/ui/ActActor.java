package com.bestdaemon.returntosirandora.ui;

import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.utils.Array;
import com.bestdaemon.returntosirandora.ui.utils.ActListener;

public class ActActor extends Actor {
    protected Array<ActListener> actListeners = new Array<>();

    public void addActListener(ActListener listener){
        actListeners.add(listener);
    }

    public void removeActListener(ActListener listener){
        actListeners.removeValue(listener, true);
    }


    @Override
    public void act(float delta) {
        super.act(delta);

        for (ActListener actListener : actListeners){
            actListener.onAct(delta);
        }
    }

    @Override
    public void draw(Batch batch, float parentAlpha) {
        super.draw(batch, parentAlpha);

        for (ActListener actListener : actListeners){
            actListener.onDraw(batch, parentAlpha);
        }
    }
}
