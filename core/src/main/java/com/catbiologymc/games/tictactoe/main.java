
package com.catbiologymc.games.tictactoe;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.utils.viewport.FitViewport;

public class main extends ApplicationAdapter {

    private Stage stage;
    private Skin skin;
    private WelcomeMenu welcomeMenu;

    @Override
    public void create() {

        // Create UI
        stage = new Stage(new FitViewport(800, 480));

        // Load skin
        skin = SkinFactory.create();

        // Create welcome menu
        welcomeMenu = new WelcomeMenu(stage, skin);

        // Enable UI input
        Gdx.input.setInputProcessor(stage);
    }

    @Override
    public void render() {

        // Clear screen
        Gdx.gl.glClearColor(0, 0, 0, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        // Draw UI
        stage.act(Gdx.graphics.getDeltaTime());
        stage.draw();
    }

    @Override
    public void resize(int width, int height) {
        stage.getViewport().update(width, height, true);
    }

    @Override
    public void dispose() {
        stage.dispose();
        skin.dispose();
    }
}
