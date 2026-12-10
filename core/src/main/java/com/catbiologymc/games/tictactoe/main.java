package com.catbiologymc.games.tictactoe;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.*;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import com.catbiologymc.games.tictactoe.WelcomeMenu;

/** {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms. */
public class main extends ApplicationAdapter {
    private SpriteBatch batch;
    private Texture image;
    private ShapeRenderer shapeRenderer;
    private BitmapFont font;
    private Viewport viewport;
    private Camera camera;
    private WelcomeMenu welcomeMenu = new WelcomeMenu();

    @Override
    public void create() {
        // 1. Initialize
        shapeRenderer = new ShapeRenderer();
        font = new BitmapFont();
        batch = new SpriteBatch();
        camera = new OrthographicCamera();
        viewport = new FitViewport(800, 480, camera);

    }
    int xCoordNeed = 0;


    public void render() {
        int currentFps = Gdx.graphics.getFramesPerSecond();
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
        welcomeMenu.draw(font, batch, viewport, shapeRenderer);


        batch.begin();
        font.draw(batch, Integer.toString(currentFps), 100, 150);
        batch.end();
// Draw a filled yellow rectangle at (30, 30) with width/height 100
        /* shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
        shapeRenderer.setColor(Color.YELLOW);
        shapeRenderer.rect(30, 30, 100, 100);
        shapeRenderer.end(); */
    }
}
