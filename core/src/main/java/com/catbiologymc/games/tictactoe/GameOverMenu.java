package com.catbiologymc.games.tictactoe;

import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;

/**
 * Results screen displayed when a single-player game finishes.
 */
public class GameOverMenu {

    private final Stage stage;
    private final Skin skin;
    private final String result;
    private final Runnable onPlayAgain;
    private final Runnable onMainMenu;

    public GameOverMenu(
        Stage stage,
        Skin skin,
        String result,
        Runnable onPlayAgain,
        Runnable onMainMenu
    ) {
        this.stage = stage;
        this.skin = skin;
        this.result = result;
        this.onPlayAgain = onPlayAgain;
        this.onMainMenu = onMainMenu;
    }

    public void show() {
        Table screen = new Table();
        screen.setFillParent(true);

        Label heading = new Label("Game Over", skin);
        Label outcome = new Label(getOutcomeText(), skin);
        TextButton playAgain = new TextButton("Play Again", skin);
        TextButton mainMenu = new TextButton("Main Menu", skin);

        playAgain.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                onPlayAgain.run();
            }
        });

        mainMenu.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                onMainMenu.run();
            }
        });

        screen.add(heading).padBottom(18);
        screen.row();
        screen.add(outcome).padBottom(35);
        screen.row();
        screen.add(playAgain).width(220).height(60).padBottom(15);
        screen.row();
        screen.add(mainMenu).width(220).height(60);

        stage.addActor(screen);
    }

    private String getOutcomeText() {
        switch (result) {
            case "Person":
                return "You win!";
            case "Bot":
                return "Computer wins!";
            case "Draw":
                return "It's a draw!";
            default:
                return "The game has finished.";
        }
    }
}
