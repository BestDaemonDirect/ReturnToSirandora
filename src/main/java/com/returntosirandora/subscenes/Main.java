package com.returntosirandora.subscenes;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.InputListener;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Label.LabelStyle;
import com.badlogic.gdx.scenes.scene2d.ui.ProgressBar;
import com.badlogic.gdx.scenes.scene2d.ui.ProgressBar.ProgressBarStyle;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton.TextButtonStyle;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.returntosirandora.ui.DrawableManager;
import com.returntosirandora.ui.ListenerUtils;
import com.returntosirandora.ui.TrueTypeFont;

public class Main extends BaseSubScene {

        private Table root;
        private final DrawableManager drawableMan = new DrawableManager();

        @Override
        public void create(Stage stage) {
                root = new Table();
                root.setFillParent(true);
                root.pad(20);

                BitmapFont font = TrueTypeFont.getFont(18, Color.WHITE, Color.BLACK);

                TextButtonStyle buttonStyle = new TextButtonStyle();
                buttonStyle.font = font;
                buttonStyle.up = drawableMan.getDrawable(1, 1, new Color(0.12f, 0.12f, 0.15f, 1f));
                buttonStyle.down = drawableMan.getDrawable(1, 1, new Color(0.22f, 0.22f, 0.27f, 1f));
                buttonStyle.over = drawableMan.getDrawable(1, 1, new Color(0.18f, 0.18f, 0.22f, 1f));
                buttonStyle.checked = drawableMan.getDrawable(1, 1, new Color(0.18f, 0.18f, 0.22f, 1f));

                LabelStyle titleStyle = new LabelStyle();
                titleStyle.font = TrueTypeFont.getFont(30, Color.WHITE, Color.BLACK);

                LabelStyle subtitleStyle = new LabelStyle();
                subtitleStyle.font = TrueTypeFont.getFont(16, Color.WHITE, Color.BLACK);

                TextButton play = new TextButton("PLAY", buttonStyle);
                play.setTransform(true);
                play.addListener(ListenerUtils.scaleHover(play));

                TextButton characters = new TextButton("CHARACTERS", buttonStyle);
                characters.setTransform(true);
                characters.addListener(new ChangeListener() {
                        @Override
                        public void changed(ChangeEvent event, Actor actor) {
                                menu.redirect("characters");
                        }
                });
                characters.addListener(ListenerUtils.scaleHover(characters));

                TextButton settings = new TextButton("", buttonStyle);
                settings.setTransform(true);
                settings.addListener(new ChangeListener() {
                        @Override
                        public void changed(ChangeEvent event, Actor actor) {
                                menu.redirect("settings");
                        }
                });
                settings.addListener(ListenerUtils.scaleHover(settings));

                TextButton profile = new TextButton("PlayerName", buttonStyle);
                profile.setTransform(true);
                profile.addListener(new ChangeListener() {
                        @Override
                        public void changed(ChangeEvent event, Actor actor) {
                                menu.redirect("profile");
                        }
                });
                profile.addListener(ListenerUtils.scaleHover(profile));

                Table leftMenu = new Table();

                leftMenu.add(play)
                                .width(220)
                                .height(75)
                                .growX()
                                .row();

                leftMenu.add(characters)
                                .width(220)
                                .height(65)
                                .growX()
                                .padTop(12)
                                .row();

                leftMenu.add(settings)
                                .width(65)
                                .height(65)
                                .left()
                                .padTop(12);

                Table lobby = new Table();
                lobby.background(drawableMan.getDrawable(
                                1,
                                1,
                                new Color(0.08f, 0.08f, 0.1f, 1f)));

                Table progressBlock = new Table();

                Label progressTitle = new Label("TROPHIE ROAD", subtitleStyle);

                ProgressBarStyle progressStyle = new ProgressBarStyle();
                progressStyle.knobBefore = drawableMan.getDrawable(
                                1,
                                20,
                                new Color(0.25f, 0.25f, 0.3f, 1f));
                progressStyle.knob = drawableMan.getDrawable(
                                2,
                                20,
                                new Color(0.9f, 0.9f, 0.9f, 1f));
                progressStyle.knobAfter = drawableMan.getDrawable(
                                1,
                                20,
                                new Color(0.2f, 0.65f, 1f, 1f));

                ProgressBar progress = new ProgressBar(
                                0,
                                320,
                                1,
                                false,
                                progressStyle);

                progress.setValue(65);

                progressBlock.add(progressTitle)
                                .left()
                                .row();

                progressBlock.add(progress)
                                .width(320)
                                .height(20)
                                .padTop(8);

                lobby.add(progressBlock)
                                .center()
                                .padTop(45)
                                .row();

                Table mode = new Table();
                mode.background(drawableMan.getDrawable(
                                1,
                                1,
                                new Color(0.12f, 0.12f, 0.15f, 1f)));

                Label modeTitle = new Label("CURRENT MODE", subtitleStyle);
                Label modeName = new Label("SURVIVAL", titleStyle);

                mode.add(modeTitle)
                                .center()
                                .padTop(20)
                                .row();

                mode.add(modeName)
                                .center()
                                .padTop(8)
                                .padBottom(20);

                lobby.add(mode)
                                .width(340)
                                .height(110)
                                .center()
                                .padTop(40)
                                .row();

                lobby.add()
                                .grow();

                Table profileBlock = new Table();

                Label profileName = new Label("PlayerName", subtitleStyle);
                Label profileStatus = new Label("ONLINE", subtitleStyle);

                profileBlock.add(profile)
                                .width(190)
                                .height(65)
                                .growX()
                                .row();

                profileBlock.add(profileName)
                                .center()
                                .padTop(10)
                                .row();

                profileBlock.add(profileStatus)
                                .center()
                                .padTop(5);

                profileBlock.addListener(new InputListener() {

                        @Override
                        public boolean touchDown(
                                        InputEvent event,
                                        float x,
                                        float y,
                                        int pointer,
                                        int button) {

                                menu.redirect("profile");
                                return true;
                        }
                });

                root.add(leftMenu)
                                .width(220)
                                .left()
                                .top()
                                .fillY();

                root.add(lobby)
                                .grow()
                                .fill()
                                .padLeft(20)
                                .padRight(20);

                root.add(profileBlock)
                                .width(190)
                                .right()
                                .top()
                                .fillY();

                stage.addActor(root);
        }

        @Override
        public void dispose() {
                root.remove();
                drawableMan.dispose();
        }
}