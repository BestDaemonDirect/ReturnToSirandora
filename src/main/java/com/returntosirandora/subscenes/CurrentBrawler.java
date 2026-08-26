package com.returntosirandora.subscenes;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.badlogic.gdx.utils.Align;

import com.returntosirandora.characters.content.Characters;
import com.returntosirandora.characters.defenition.CharacterDescription;
import com.returntosirandora.characters.enums.CharacterRarity;
import com.returntosirandora.ui.TrueTypeFont;
import com.returntosirandora.utils.SafeLoad;
import com.returntosirandora.utils.UPath;

public class CurrentBrawler extends BaseSubScene {
        private Table root;
        private BitmapFont font;

        private CharacterDescription character;

        @Override
        public void create(Stage stage) {
                String chrId = menu.getSubSceneData().get("chrId");

                character = Characters.get(chrId);

                createUI(stage);
        }

        private void createUI(Stage stage) {

                font = TrueTypeFont.getFont(16, Color.WHITE, Color.BLACK);

                root = new Table();
                root.setFillParent(true);

                stage.addActor(root);

                Table header = new Table();

                Label name = new Label(
                                character.getName(),
                                createLabelStyle(32, Color.WHITE));

                header.add(name)
                                .left()
                                .expandX();

                root.add(header)
                                .growX()
                                .pad(30, 35, 15, 35)
                                .row();

                /*
                 * =========================================================
                 * MAIN CONTENT
                 * =========================================================
                 */

                Table content = new Table();

                /*
                 * ---------------------------------------------------------
                 * LEFT
                 * ---------------------------------------------------------
                 */

                Table left = new Table();

                /*
                 * Portrait
                 */

                Image portrait = new Image(
                                SafeLoad.image(UPath.images("portrait/" + character.getId() + "-icon-2026.png")));

                left.add(portrait)
                                .size(300, 300)
                                .padBottom(20)
                                .row();

                /*
                 * Rarity
                 */

                Label rarity = new Label(
                                formatEnum(character.getRarity()),
                                createLabelStyle(
                                                20,
                                                getRarityColor(character.getRarity())));

                left.add(rarity)
                                .center()
                                .padBottom(15)
                                .row();

                /*
                 * Type
                 */

                Label type = new Label(
                                "TYPE  •  " +
                                                formatEnum(character.getTypeCharacter()),
                                createLabelStyle(16, Color.LIGHT_GRAY));

                left.add(type)
                                .center()
                                .padBottom(8)
                                .row();

                /*
                 * Class
                 */

                Label characterClass = new Label(
                                "CLASS  •  " +
                                                formatEnum(character.getClassCharacter()),
                                createLabelStyle(16, Color.LIGHT_GRAY));

                left.add(characterClass)
                                .center();

                content.add(left)
                                .width(350)
                                .top();

                /*
                 * ---------------------------------------------------------
                 * RIGHT
                 * ---------------------------------------------------------
                 */

                Table right = new Table();

                /*
                 * Description title
                 */

                Label descriptionTitle = new Label(
                                "DESCRIPTION",
                                createLabelStyle(18, Color.GRAY));

                right.add(descriptionTitle)
                                .left()
                                .padBottom(8)
                                .row();

                /*
                 * Description
                 */

                Label description = new Label(
                                character.getDescription(),
                                createLabelStyle(17, Color.WHITE));

                description.setWrap(true);
                description.setAlignment(Align.left);

                right.add(description)
                                .width(500)
                                .left()
                                .padBottom(25)
                                .row();

                /*
                 * Statistics title
                 */

                Label statsTitle = new Label(
                                "CHARACTERISTICS",
                                createLabelStyle(18, Color.GRAY));

                right.add(statsTitle)
                                .left()
                                .padBottom(12)
                                .row();

                /*
                 * Stats
                 */

                addStat(right, "HEALTH", character.getHealth());
                addStat(right, "DAMAGE", character.getDamage());
                addStat(right, "SPEED", character.getSpeed());
                addStat(right, "SPRINT SPEED", character.getSpeedUp());
                addStat(right, "STAMINA", character.getStamina());

                /*
                 * Abilities
                 */

                Label abilityTitle = new Label(
                                "ABILITIES",
                                createLabelStyle(18, Color.GRAY));

                right.add(abilityTitle)
                                .left()
                                .padTop(15)
                                .padBottom(10)
                                .row();

                if (character.getAbility1() != null) {
                        Label ability1 = new Label(
                                        "1. " + character.getAbility1().getName(),
                                        createLabelStyle(16, Color.WHITE));

                        ability1.setWrap(true);

                        right.add(ability1)
                                        .width(500)
                                        .left()
                                        .padBottom(8)
                                        .row();
                }

                if (character.getAbility2() != null) {
                        Label ability2 = new Label(
                                        "2. " + character.getAbility2().getName(),
                                        createLabelStyle(16, Color.WHITE));

                        ability2.setWrap(true);

                        right.add(ability2)
                                        .width(500)
                                        .left()
                                        .row();
                }

                content.add(right)
                                .grow()
                                .top()
                                .padLeft(40);

                root.add(content)
                                .grow()
                                .row();

                /*
                 * =========================================================
                 * BOTTOM NAVIGATION
                 * =========================================================
                 */

                Table navigation = new Table();

                TextButton brawlers = createButton(
                                "BRAWLERS",
                                18);

                brawlers.addListener(new ClickListener() {
                        @Override
                        public void clicked(
                                        InputEvent event,
                                        float x,
                                        float y) {
                                menu.redirect("characters");
                        }
                });

                TextButton main = createButton(
                                "MAIN",
                                18);

                main.addListener(new ClickListener() {
                        @Override
                        public void clicked(
                                        InputEvent event,
                                        float x,
                                        float y) {
                                menu.redirect("main");
                        }
                });

                navigation.add(brawlers)
                                .width(180)
                                .height(55)
                                .left();

                navigation.add()
                                .growX();

                navigation.add(main)
                                .width(180)
                                .height(55)
                                .right();

                root.add(navigation)
                                .growX()
                                .pad(15, 35, 25, 35);
        }

        /*
         * =============================================================
         * STAT
         * =============================================================
         */

        private void addStat(
                        Table table,
                        String name,
                        int value) {

                Label statName = new Label(
                                name,
                                createLabelStyle(15, Color.LIGHT_GRAY));

                Label statValue = new Label(
                                String.valueOf(value),
                                createLabelStyle(16, Color.WHITE));

                table.add(statName)
                                .left()
                                .width(200);

                table.add(statValue)
                                .right()
                                .width(80);

                table.row()
                                .padBottom(7);
        }

        /*
         * =============================================================
         * BUTTON
         * =============================================================
         */

        private TextButton createButton(
                        String text,
                        int fontSize) {

                TextButton.TextButtonStyle style = new TextButton.TextButtonStyle();

                style.font = createFont(fontSize);

                style.fontColor = Color.WHITE;
                style.overFontColor = Color.WHITE;
                style.downFontColor = Color.LIGHT_GRAY;

                style.up = createDrawable(
                                65, 65, 80, 255);

                style.over = createDrawable(
                                90, 90, 110, 255);

                style.down = createDrawable(
                                50, 50, 65, 255);

                TextButton button = new TextButton(
                                text,
                                style);

                button.pad(10);

                return button;
        }

        /*
         * =============================================================
         * LABEL STYLE
         * =============================================================
         */

        private Label.LabelStyle createLabelStyle(
                        int size,
                        Color color) {

                Label.LabelStyle style = new Label.LabelStyle();

                style.font = createFont(size);
                style.fontColor = color;

                return style;
        }

        /*
         * =============================================================
         * FONT
         * =============================================================
         */

        private BitmapFont createFont(
                        int size) {

                BitmapFont font = TrueTypeFont.getFont(size, Color.WHITE, Color.BLACK);

                font.getData().setScale(size / 16f);

                return font;
        }

        /*
         * =============================================================
         * DRAWABLE
         * =============================================================
         */

        private TextureRegionDrawable createDrawable(
                        int r,
                        int g,
                        int b,
                        int a) {

                Texture texture = createTexture(r, g, b, a);

                return new TextureRegionDrawable(
                                new TextureRegion(texture));
        }

        /*
         * =============================================================
         * TEXTURE
         * =============================================================
         */

        private Texture createTexture(
                        int r,
                        int g,
                        int b,
                        int a) {

                Pixmap pixmap = new Pixmap(
                                1,
                                1,
                                Pixmap.Format.RGBA8888);

                pixmap.setColor(
                                r / 255f,
                                g / 255f,
                                b / 255f,
                                a / 255f);

                pixmap.fill();

                Texture texture = new Texture(pixmap);

                pixmap.dispose();

                return texture;
        }

        /*
         * =============================================================
         * RARITY COLOR
         * =============================================================
         */

        private Color getRarityColor(
                        CharacterRarity rarity) {

                switch (rarity) {

                        case COMMON:
                                return Color.LIGHT_GRAY;

                        case RARE:
                                return Color.BLUE;

                        case EPIC:
                                return Color.PURPLE;

                        case LEGENDARY:
                                return Color.ORANGE;

                        default:
                                return Color.WHITE;
                }
        }

        /*
         * =============================================================
         * ENUM FORMAT
         * =============================================================
         */

        private String formatEnum(Enum<?> value) {

                if (value == null) {
                        return "UNKNOWN";
                }

                String text = value.name()
                                .toLowerCase()
                                .replace('_', ' ');

                return text.substring(0, 1).toUpperCase()
                                + text.substring(1);
        }

        @Override
        public void dispose() {
                if (root != null) {
                        root.remove();
                }
        }
}