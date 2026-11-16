package com.bestdaemon.returntosirandora.character.systems;

public class PercentSystem {
    private static final float MIN_VALUE = 0.01f;
    private static final float MAX_VALUE = 3f;

    private float percent = 1f;

    public void multiply(float amount){
        percent *= Math.clamp(amount, MIN_VALUE, MAX_VALUE);
    }

    public void increase(float value) {
        percent += Math.clamp(value, MIN_VALUE, MAX_VALUE);
    }

    public void decrease(float value) {
        percent -= Math.clamp(value, MIN_VALUE, MAX_VALUE);
    }

    public void reset(){
        percent = 1f;
    }

    public float getPercent() {
        return percent;
    }
}
