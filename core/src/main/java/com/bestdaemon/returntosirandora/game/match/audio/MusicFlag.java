package com.bestdaemon.returntosirandora.game.match.audio;


public class MusicFlag {
    private boolean isTurn = false;

    public void setTurn(boolean isTurn){
        this.isTurn = isTurn;
    }

    public boolean isTurn(){
        return isTurn;
    }

}
