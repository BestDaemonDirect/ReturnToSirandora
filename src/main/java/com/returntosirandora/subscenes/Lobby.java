package com.returntosirandora.subscenes;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.InputListener;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Label.LabelStyle;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton.TextButtonStyle;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.returntosirandora.ui.ListenerUtils;
import com.returntosirandora.ui.TrueTypeFont;

public class Lobby extends BaseSubScene {

        @Override
        public void create(Stage stage) {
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
                play.addListener(new ChangeListener() {
                        @Override
                        public void changed(ChangeEvent event, Actor actor) {
                                menu.router.redirectingTo("match");
                        }
                });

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

                root.add(profileBlock)
                                .width(190)
                                .right()
                                .top()
                                .fillY();

                stage.addActor(root);
        }

        @Override
        public void dispose() {

        }
}