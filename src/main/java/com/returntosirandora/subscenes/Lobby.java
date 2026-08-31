package com.returntosirandora.subscenes;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Label.LabelStyle;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton.TextButtonStyle;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;

import com.returntosirandora.ui.ListenerUtils;
import com.returntosirandora.ui.TrueTypeFont;
import com.returntosirandora.utils.UPath;

public class Lobby extends BaseSubScene {

        @Override
        public void create(Stage stage) {
                BitmapFont font = TrueTypeFont.getFont(18, Color.WHITE, Color.BLACK);

                TextButtonStyle buttonStyle = new TextButtonStyle();
                buttonStyle.font = font;
                buttonStyle.up = menu.drawables.getDrawable(UPath.images("ui/button.png"));
                buttonStyle.down = menu.drawables.getDrawable(UPath.images("ui/button.png"));
                buttonStyle.over = menu.drawables.getDrawable(UPath.images("ui/button-down.png"));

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

                root.add(leftMenu)
                                .width(220)
                                .left()
                                .top()
                                .fillY();

                stage.addActor(root);
        }

}