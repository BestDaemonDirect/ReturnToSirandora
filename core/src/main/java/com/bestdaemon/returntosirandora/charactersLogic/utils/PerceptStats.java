package com.bestdaemon.returntosirandora.charactersLogic.utils;

public class PerceptStats {
    private float percent = 1f;

    public void increase(float value) {
        percent += value;
    }

    public void decrease(float value) {
        percent -= value;
    }

    public void reset(){
        percent = 1f;
    }

    public float getPercent() {
        return percent;
    }
}
