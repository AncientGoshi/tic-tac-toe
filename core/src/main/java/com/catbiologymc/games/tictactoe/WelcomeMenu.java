
package com.catbiologymc.games.tictactoe;

import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;

import com.catbiologymc.games.tictactoe.Board;

public class WelcomeMenu {

    private final Stage stage;
    private final Skin skin;

    private Table menu;

    public WelcomeMenu(Stage stage, Skin skin) {
        this.stage = stage;
        this.skin = skin;

        createMenu();
    }

    private void createMenu() {

        menu = new Table();
        menu.setFillParent(true);

        // Title
        Label title = new Label("Welcome to TicTacToe!", skin);

        // Buttons
        TextButton singleplayer = new TextButton("Singleplayer", skin);
        TextButton multiplayer = new TextButton("Multiplayer", skin);

        // Singleplayer
        singleplayer.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                showSingleplayer();
            }
        });

        // Multiplayer
        multiplayer.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                System.out.println("Multiplayer selected!");
            }
        });

        // Layout
        menu.add(title).padBottom(40);
        menu.row();

        menu.add(singleplayer)
            .width(220)
            .height(60)
            .padBottom(15);

        menu.row();

        menu.add(multiplayer)
            .width(220)
            .height(60);

        stage.addActor(menu);
    }

    private void showSingleplayer() {

        // Remove welcome menu
        menu.remove();

        // Create game board
        Board board = new Board(skin);

        // Position board
        board.setSize(354, 354);
        board.setPosition(
            (800 - 354) / 2f,
            (480 - 354) / 2f
        );

        // Display board
        stage.addActor(board);
    }
}
