package com.bestdaemon.returntosirandora.subscenes;

import java.util.Map;

import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.InputListener;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.ScrollPane;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.badlogic.gdx.utils.Array;
import com.bestdaemon.returntosirandora.characters.content.Characters;
import com.bestdaemon.returntosirandora.characters.defenition.CharacterDescription;

public class CharacterList extends BaseSubScene {

    @Override
    public void create(Stage stage) {

        root.pad(20);



        Table content = new Table();

        Label title = new Label("Characters", menu.labelStyle18);

        content.add(title)
                .left()
                .growX()
                .padBottom(20)
                .row();

        Table charactersTable = createCharactersTable();

        ScrollPane.ScrollPaneStyle scrollPaneStyle = new ScrollPane.ScrollPaneStyle();
        ScrollPane scrollPane = new ScrollPane(charactersTable, scrollPaneStyle);

        scrollPane.setFadeScrollBars(false);
        scrollPane.setScrollingDisabled(true, false);
        scrollPane.setForceScroll(false, true);
        scrollPane.setOverscroll(false, false);
        scrollPane.setSmoothScrolling(true);
        scrollPane.setScrollBarPositions(false, false);

        content.add(scrollPane)
                .right()
                .grow()
                .fill();


        root.add(content)
                .grow()
                .fill()
                .padLeft(20);

        stage.addActor(root);
    }



    private Table createCharactersTable() {
        Table table = new Table();

        Array<CharacterDescription> characters = Characters.all();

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

        table.top();
        table.left();

        return table;
    }

    private Table createCharacterCard(CharacterDescription character) {

        Table card = new Table();


        card.setTransform(true);
        

        Image portrait = new Image(new TextureRegionDrawable(menu.portraitAtlas.findRegion(character.getPortraitId())));

        Label name = new Label(character.getName(), menu.labelStyle18);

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

  

    private InputListener createCardListener(Actor actor, CharacterDescription character) {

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

}
