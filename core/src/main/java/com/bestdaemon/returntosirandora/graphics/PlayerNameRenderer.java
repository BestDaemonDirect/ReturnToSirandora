package com.bestdaemon.returntosirandora.graphics;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.Camera;
import com.badlogic.gdx.math.Matrix4;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.Array;

import com.bestdaemon.returntosirandora.game.match.MatchPlayers;
import com.bestdaemon.returntosirandora.ui.utils.FontManager;

public class PlayerNameRenderer {
    private static final float OFFSET_Y = 40f;

    private final SpriteBatch batch;
    private final BitmapFont font;

    private final Vector3 screenPosition = new Vector3();
    private final Matrix4 screenMatrix = new Matrix4();

    private final GlyphLayout layout = new GlyphLayout();
    private final Array<PlayerName> names = new Array<>();


    private static class PlayerName {
        final MatchPlayers.MatchPlayer player;
        float width;

        PlayerName(MatchPlayers.MatchPlayer player) {
            this.player = player;
        }
    }

    public PlayerNameRenderer() {
        batch = new SpriteBatch();
        font = FontManager.getFont(FontManager.SIZE8);
    }

    public void setPlayers(Array<MatchPlayers.MatchPlayer> players) {
        names.clear();

        for (MatchPlayers.MatchPlayer player : players) {
            layout.setText(font, player.name());

            PlayerName name = new PlayerName(player);
            name.width = layout.width;

            names.add(name);
        }
    }

    public void clear() {
        names.clear();
    }

    public void render(Camera camera) {
        if (names.size == 0) return;


        int scale = Math.max(1, Math.round(camera.projection.val[Matrix4.M11] * Gdx.graphics.getHeight() / 2f));

        screenMatrix.setToOrtho2D(0, 0,
                Gdx.graphics.getWidth() / (float) scale,
                Gdx.graphics.getHeight() / (float) scale);

        batch.setProjectionMatrix(screenMatrix);

        boolean oldInteger = font.usesIntegerPositions();
        font.setUseIntegerPositions(false);

        batch.begin();

        for (PlayerName name : names) {
            if (name.player.character == null) continue;

            Vector2 position = name.player.character.getPosition();
            screenPosition.set(position.x, position.y + OFFSET_Y, 0);
            camera.project(screenPosition);

            float x = Math.round(screenPosition.x - name.width * scale / 4f) / (float) scale;
            float y = Math.round(screenPosition.y) / (float) scale;

            font.setColor(1f, 1f, 1f, name.player.isGhost() ? 0.5f : 1f);
            font.draw(batch, name.player.name(), x, y);
        }

        batch.end();
        font.setColor(Color.WHITE);
        font.setUseIntegerPositions(oldInteger);
    }

    public void dispose() {
        batch.dispose();
    }
}
