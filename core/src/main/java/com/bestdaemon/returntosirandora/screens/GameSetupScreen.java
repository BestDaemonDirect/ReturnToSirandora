package com.bestdaemon.returntosirandora.screens;


public class GameSetupScreen extends BaseScreen{
    public GameSetupScreen(ScreenManager screenManager){
        super(screenManager);

        screenManager.getSession().initSession();
    }
}
