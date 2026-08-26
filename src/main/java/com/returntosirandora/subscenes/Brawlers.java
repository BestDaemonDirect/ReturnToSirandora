package com.returntosirandora.subscenes;

import java.util.List;
import java.util.Map;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.InputListener;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.ScrollPane;
import com.badlogic.gdx.scenes.scene2d.ui.ScrollPane.ScrollPaneStyle;
import com.badlogic.gdx.scenes.scene2d.ui.Table;

import com.returntosirandora.characters.content.Characters;
import com.returntosirandora.characters.defenition.CharacterDescription;
import com.returntosirandora.characters.enums.CharacterRarity;
import com.returntosirandora.ui.DrawableManager;
import com.returntosirandora.ui.TrueTypeFont;
import com.returntosirandora.utils.SafeLoad;
import com.returntosirandora.utils.UPath;

public class Brawlers extends BaseSubScene {

        private Table root;

        private final DrawableManager drawableMan = new DrawableManager();

        private BitmapFont font;

        @Override
        public void create(Stage stage) {
                font = TrueTypeFont.getFont(18, Color.WHITE, Color.BLACK);

                root = new Table();
                root.setFillParent(true);
                root.pad(20);

                Table sidebar = createSidebar();

                Table content = new Table();

                Label.LabelStyle titleStyle = new Label.LabelStyle();
                titleStyle.font = TrueTypeFont.getFont(28, Color.WHITE, Color.BLACK);

                Label title = new Label("CHARACTERS", titleStyle);

                content.add(title)
                                .left()
                                .growX()
                                .padBottom(20)
                                .row();

                Table charactersTable = createCharactersTable();

                ScrollPaneStyle scrollStyle = new ScrollPaneStyle();

                ScrollPane scrollPane = new ScrollPane(
                                charactersTable,
                                scrollStyle);

                scrollPane.setFadeScrollBars(false);
                scrollPane.setScrollingDisabled(true, false);
                scrollPane.setForceScroll(false, true);
                scrollPane.setOverscroll(false, true);
                scrollPane.setSmoothScrolling(true);

                content.add(scrollPane)
                                .grow()
                                .fill();

                root.add(sidebar)
                                .width(210)
                                .fillY()
                                .left()
                                .top();

                root.add(content)
                                .grow()
                                .fill()
                                .padLeft(20);

                stage.addActor(root);
        }

        private Table createSidebar() {
                Table sidebar = new Table();

                Label.LabelStyle style = new Label.LabelStyle();
                style.font = font;

                Label back = new Label("LOBBY", style);
                Label characters = new Label("CHARACTERS", style);
                Label profile = new Label("PROFILE", style);
                Label settings = new Label("SETTINGS", style);

                back.addListener(createRedirectListener("main", back));
                characters.addListener(createRedirectListener("characters", characters));
                profile.addListener(createRedirectListener("profile", profile));
                settings.addListener(createRedirectListener("settings", settings));

                sidebar.add(back)
                                .left()
                                .growX()
                                .padBottom(15)
                                .row();

                sidebar.add(characters)
                                .left()
                                .growX()
                                .padBottom(15)
                                .row();

                sidebar.add(profile)
                                .left()
                                .growX()
                                .padBottom(15)
                                .row();

                sidebar.add(settings)
                                .left()
                                .growX();

                return sidebar;
        }

        private InputListener createRedirectListener(
                        String scene,
                        Actor actor) {

                return new InputListener() {

                        @Override
                        public void enter(
                                        InputEvent event,
                                        float x,
                                        float y,
                                        int pointer,
                                        Actor fromActor) {

                                actor.setColor(Color.LIGHT_GRAY);
                        }

                        @Override
                        public void exit(
                                        InputEvent event,
                                        float x,
                                        float y,
                                        int pointer,
                                        Actor toActor) {

                                actor.setColor(Color.WHITE);
                        }

                        @Override
                        public boolean touchDown(
                                        InputEvent event,
                                        float x,
                                        float y,
                                        int pointer,
                                        int button) {

                                menu.redirect(scene);
                                ;

                                return true;
                        }
                };
        }

        private Table createCharactersTable() {
                Table table = new Table();

                List<CharacterDescription> characters = Characters.getAll();

                int column = 0;

                for (CharacterDescription character : characters) {
                        Table card = createCharacterCard(character);

                        table.add(card)
                                        .width(250)
                                        .height(300)
                                        .pad(10);

                        column++;

                        if (column >= 3) {
                                table.row();
                                column = 0;
                        }
                }

                if (column != 0) {
                        table.add()
                                        .growX();
                }

                table.top();
                table.left();

                return table;
        }

        private Table createCharacterCard(
                        CharacterDescription character) {

                Table card = new Table();

                card.setTransform(true);
                card.background(
                                drawableMan.getDrawable(
                                                1,
                                                1,
                                                getRarityColor(character.getRarity())));

                Image portrait = new Image(
                                SafeLoad.image(
                                                UPath.images(
                                                                "portrait/" +
                                                                                character.getPortraitPath())));

                Label.LabelStyle nameStyle = new Label.LabelStyle();
                nameStyle.font = TrueTypeFont.getFont(
                                20,
                                Color.WHITE,
                                Color.BLACK);

                Label name = new Label(
                                character.getName(),
                                nameStyle);

                card.add(portrait)
                                .width(220)
                                .height(220)
                                .center()
                                .padTop(10)
                                .row();

                card.add(name)
                                .center()
                                .padTop(10)
                                .padBottom(15)
                                .growX();

                card.addListener(
                                createCardListener(
                                                card,
                                                character));

                card.pack();

                card.setOrigin(
                                card.getWidth() / 2f,
                                card.getHeight() / 2f);

                return card;
        }

        private Color getRarityColor(CharacterRarity rarity) {
                switch (rarity) {
                        case COMMON:
                                return new Color(
                                                0.35f,
                                                0.48f,
                                                0.55f,
                                                1f);

                        case RARE:
                                return new Color(
                                                0.85f,
                                                0.58f,
                                                0.12f,
                                                1f);

                        case EPIC:
                                return new Color(
                                                0.55f,
                                                0.25f,
                                                0.75f,
                                                1f);

                        case LEGENDARY:
                                return new Color(
                                                0.85f,
                                                0.20f,
                                                0.08f,
                                                1f);

                        default:
                                return Color.GRAY;
                }
        }

        private InputListener createCardListener(
                        Actor actor,
                        CharacterDescription character) {

                return new InputListener() {

                        @Override
                        public void enter(
                                        InputEvent event,
                                        float x,
                                        float y,
                                        int pointer,
                                        Actor fromActor) {

                                actor.clearActions();

                                actor.addAction(
                                                Actions.scaleTo(
                                                                1.04f,
                                                                1.04f,
                                                                0.1f));
                        }

                        @Override
                        public void exit(
                                        InputEvent event,
                                        float x,
                                        float y,
                                        int pointer,
                                        Actor toActor) {

                                actor.clearActions();

                                actor.addAction(
                                                Actions.scaleTo(
                                                                1f,
                                                                1f,
                                                                0.1f));
                        }

                        @Override
                        public boolean touchDown(
                                        InputEvent event,
                                        float x,
                                        float y,
                                        int pointer,
                                        int button) {

                                actor.clearActions();

                                actor.addAction(
                                                Actions.scaleTo(
                                                                0.96f,
                                                                0.96f,
                                                                0.05f));

                                return true;
                        }

                        @Override
                        public void touchUp(
                                        InputEvent event,
                                        float x,
                                        float y,
                                        int pointer,
                                        int button) {

                                actor.clearActions();

                                actor.addAction(
                                                Actions.scaleTo(
                                                                1.04f,
                                                                1.04f,
                                                                0.05f));

                                menu.redirect("current-chr", Map.of("chrId", character.getId()));
                        }
                };
        }

        @Override
        public void dispose() {
                if (root != null) {
                        root.remove();
                }

                drawableMan.dispose();
        }
}