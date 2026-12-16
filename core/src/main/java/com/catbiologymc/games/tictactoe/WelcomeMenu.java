package com.catbiologymc.games.tictactoe;

import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;

public class WelcomeMenu {

    private final Stage stage;
    private final Skin skin;

    public WelcomeMenu(Stage stage, Skin skin) {
        this.stage = stage;
        this.skin = skin;
        showMenu();
    }

    public void showMenu() {
        stage.clear();

        Table menu = new Table();
        menu.setFillParent(true);

        Label title = new Label("Welcome to TicTacToe!", skin);
        TextButton singleplayer = new TextButton("Singleplayer", skin);
        TextButton multiplayer = new TextButton("Multiplayer", skin);

        singleplayer.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                showSingleplayer();
            }
        });

        multiplayer.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                // Multiplayer will be implemented separately.
                System.out.println("Multiplayer selected!");
            }
        });

        menu.add(title).padBottom(40);
        menu.row();
        menu.add(singleplayer).width(220).height(60).padBottom(15);
        menu.row();
        menu.add(multiplayer).width(220).height(60);

        stage.addActor(menu);
    }

    private void showSingleplayer() {
        stage.clear();

        Board board = new Board(skin, this::showGameOver);
        board.setSize(354, 354);
        board.setPosition((800 - 354) / 2f, (480 - 354) / 2f);

        stage.addActor(board);
    }

    private void showGameOver(String result) {
        stage.clear();

        GameOverMenu gameOverMenu = new GameOverMenu(
            stage,
            skin,
            result,
            this::showSingleplayer,
            this::showMenu
        );

        gameOverMenu.show();
    }
}
