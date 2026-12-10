package com.catbiologymc.games.tictactoe;

import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.viewport.Viewport;
import com.badlogic.gdx.graphics.Color;

public class WelcomeMenu {
    private Vector2 getScreenBoundaries(Viewport viewport){
        return new Vector2(viewport.getWorldWidth(), viewport.getWorldHeight());
    }
    public void draw(BitmapFont font, Batch batch, Viewport viewport, ShapeRenderer shapeRenderer){
        Vector2 screenBoundaries = getScreenBoundaries(viewport);
        Vector2 centre = new Vector2(screenBoundaries.x/2, screenBoundaries.y/2);

        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
        shapeRenderer.setColor(Color.YELLOW);
        shapeRenderer.rect(0, 0, 100, 100);
        shapeRenderer.end();

        /* batch.begin();
        font.draw(batch, "Welcome to TicTacToe!", centre.x, centre.y);
        batch.end(); */

    }
}
