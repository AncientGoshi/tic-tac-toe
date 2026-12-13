
package com.catbiologymc.games.tictactoe;

import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;

public class WelcomeMenu {

    private Stage stage;
    private Skin skin;

    public WelcomeMenu(Stage stage, Skin skin) {

        this.stage = stage;
        this.skin = skin;

        createMenu();
    }

    private void createMenu() {

        Table table = new Table();
        table.setFillParent(true);

        // Title
        Label title = new Label("Welcome to TicTacToe!", skin);

        // Buttons
        TextButton singleplayer = new TextButton("Singleplayer", skin);
        TextButton multiplayer = new TextButton("Multiplayer", skin);

        // Button actions
        singleplayer.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                System.out.println("Singleplayer selected!");
            }
        });

        multiplayer.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                System.out.println("Multiplayer selected!");
            }
        });

        // Layout
        table.add(title).padBottom(40);
        table.row();

        table.add(singleplayer).width(220).height(60).padBottom(15);
        table.row();

        table.add(multiplayer).width(220).height(60);

        stage.addActor(table);
    }
}
