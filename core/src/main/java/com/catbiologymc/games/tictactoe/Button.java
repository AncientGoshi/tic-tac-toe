
package com.catbiologymc.games.tictactoe;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Camera;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector3;

public class Button {

    private final Rectangle bounds;
    private final BitmapFont font;
    private final String text;
    private final Texture texture;
    private final GlyphLayout layout;

    public Button(float x, float y, float width, float height,
                  String text, BitmapFont font, Texture texture) {

        this.bounds = new Rectangle(x, y, width, height);
        this.text = text;
        this.font = font;
        this.texture = texture;
        this.layout = new GlyphLayout(font, text);
    }

    public void draw(Batch batch) {
        // Draw button background
        batch.setColor(Color.DARK_GRAY);
        batch.draw(texture, bounds.x, bounds.y,
            bounds.width, bounds.height);

        // Draw centred text
        batch.setColor(Color.WHITE);

        float textX = bounds.x + (bounds.width - layout.width) / 2;
        float textY = bounds.y + (bounds.height + layout.height) / 2;

        font.draw(batch, layout, textX, textY);
    }

    public boolean isClicked(Camera camera) {
        if (!Gdx.input.justTouched()) return false;

        Vector3 mouse = new Vector3(
            Gdx.input.getX(),
            Gdx.input.getY(),
            0
        );

        camera.unproject(mouse);

        return bounds.contains(mouse.x, mouse.y);
    }
}
