
package com.catbiologymc.games.tictactoe;

import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;

import com.badlogic.gdx.utils.Align;

public class WelcomeMenu {

    private final Stage stage;
    private final Skin skin;

    private Table menu;

    public WelcomeMenu(Stage stage, Skin skin) {
        this.stage = stage;
        this.skin = skin;

        createMenu(null);
    }

    private void createMenu(String message) {

        menu = new Table();
        menu.setFillParent(true);

        // Title
        Label title = new Label("Welcome to TicTacToe!", skin);

        // Buttons
        TextButton singleplayer = new TextButton("Play", skin);

        // Singleplayer
        singleplayer.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                showSingleplayer();
            }
        });


        // Layout
        menu.add(title).padBottom(40);
        menu.row();

        if (message != null) {
            Label.LabelStyle resultStyle = new Label.LabelStyle(skin.get(Label.LabelStyle.class));
            resultStyle.background = skin.get(TextButton.TextButtonStyle.class).up;
            Label result = new Label(message, resultStyle);
            result.setAlignment(Align.center);
            menu.add(result).size(220, 44).padBottom(15);
            menu.row();
        }

        menu.add(singleplayer)
            .width(220)
            .height(60)
            .padBottom(15);

        menu.row();


        stage.addActor(menu);
    }

    private void showSingleplayer() {

        // Remove welcome menu
        menu.remove();

        Table game = new Table();
        game.setFillParent(true);
        Board board = new Board(skin, message -> {
            game.remove();
            createMenu(message);
        });
        game.add(board).size(354);
        stage.addActor(game);
    }
}
