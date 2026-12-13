package com.catbiologymc.games.tictactoe;

import com.badlogic.gdx.graphics.Camera;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.Viewport;
import com.badlogic.gdx.graphics.Color;

public class WelcomeMenu {
    private Vector2 getScreenBoundaries(Viewport viewport){
        return new Vector2(viewport.getWorldWidth(), viewport.getWorldHeight());
    }
    public void draw(BitmapFont font, Batch batch, Viewport viewport, ShapeRenderer shapeRenderer, Camera camera){
        Vector2 screenBoundaries = getScreenBoundaries(viewport);
        Vector2 centre = new Vector2(
            viewport.getWorldWidth() / 2f,
            viewport.getWorldHeight() / 2f
        );

        ScreenUtils.clear(Color.BLACK);

        // Update camera
        camera.update();
        // Set camera
        batch.setProjectionMatrix(camera.combined);


        batch.begin();
        font.draw(batch, "Welcome to TicTacToe!", centre.x - 100, centre.y + 200);
        batch.end();

    }
}
