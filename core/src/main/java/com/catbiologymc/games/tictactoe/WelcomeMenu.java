package com.catbiologymc.games.tictactoe;

import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;

<<<<<<< HEAD
import com.badlogic.gdx.utils.Align;

=======
>>>>>>> 6e6908f5d7d42dd3052d29f01faf7f780f5d91c1
public class WelcomeMenu {

    private final Stage stage;
    private final Skin skin;

    public WelcomeMenu(Stage stage, Skin skin) {
        this.stage = stage;
        this.skin = skin;
<<<<<<< HEAD

        createMenu(null);
    }

    private void createMenu(String message) {
=======
        showMenu();
    }

    public void showMenu() {
        stage.clear();
>>>>>>> 6e6908f5d7d42dd3052d29f01faf7f780f5d91c1

        Table menu = new Table();
        menu.setFillParent(true);

        Label title = new Label("Welcome to TicTacToe!", skin);
<<<<<<< HEAD

        // Buttons
        TextButton singleplayer = new TextButton("Play", skin);
=======
        TextButton singleplayer = new TextButton("Singleplayer", skin);
        TextButton multiplayer = new TextButton("Multiplayer", skin);
>>>>>>> 6e6908f5d7d42dd3052d29f01faf7f780f5d91c1

        singleplayer.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                showSingleplayer();
            }
        });

<<<<<<< HEAD
=======
        multiplayer.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                // Multiplayer will be implemented separately.
                System.out.println("Multiplayer selected!");
            }
        });
>>>>>>> 6e6908f5d7d42dd3052d29f01faf7f780f5d91c1

        menu.add(title).padBottom(40);
        menu.row();
<<<<<<< HEAD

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

=======
        menu.add(singleplayer).width(220).height(60).padBottom(15);
        menu.row();
        menu.add(multiplayer).width(220).height(60);
>>>>>>> 6e6908f5d7d42dd3052d29f01faf7f780f5d91c1

        stage.addActor(menu);
    }

    private void showSingleplayer() {
        stage.clear();

<<<<<<< HEAD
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
=======
        Board board = new Board(skin, this::showGameOver);
        board.setSize(354, 354);
        board.setPosition((800 - 354) / 2f, (480 - 354) / 2f);

        stage.addActor(board);
>>>>>>> 6e6908f5d7d42dd3052d29f01faf7f780f5d91c1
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
