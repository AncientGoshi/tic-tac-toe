package com.catbiologymc.games.tictactoe;

import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.function.Consumer;

/**
 * A 3x3 single-player board. The player uses X and the computer uses O.
 */
public class Board extends Table {

    private static final int BOARD_SIZE = 3;
    private static final String PLAYER = "X";
    private static final String COMPUTER = "O";

    private final TextButton[][] cells = new TextButton[BOARD_SIZE][BOARD_SIZE];
    private final Random random = new Random();
    private final Consumer<String> onGameOver;

    private boolean gameFinished;

    public Board(Skin skin, Consumer<String> onGameOver) {
        super(skin);
        this.onGameOver = onGameOver;

        defaults().width(110).height(110).pad(4);

        for (int row = 0; row < BOARD_SIZE; row++) {
            for (int col = 0; col < BOARD_SIZE; col++) {
                final TextButton cell = new TextButton("", skin);
                cells[row][col] = cell;

                cell.addListener(new ClickListener() {
                    @Override
                    public void clicked(InputEvent event, float x, float y) {
                        playPlayerMove(cell);
                    }
                });

                add(cell);
            }
            row();
        }
    }

    private void playPlayerMove(TextButton cell) {
        if (gameFinished || !cell.getText().toString().isEmpty()) {
            return;
        }

        cell.setText(PLAYER);

        if (finishIfGameOver()) {
            return;
        }

        playComputerMove();
        finishIfGameOver();
    }

    private void playComputerMove() {
        List<TextButton> availableCells = new ArrayList<>();

        for (TextButton[] row : cells) {
            for (TextButton cell : row) {
                if (cell.getText().toString().isEmpty()) {
                    availableCells.add(cell);
                }
            }
        }

        if (!availableCells.isEmpty()) {
            TextButton chosenCell = availableCells.get(random.nextInt(availableCells.size()));
            chosenCell.setText(COMPUTER);
        }
    }

    /**
     * Checks for a winner or a full board. Returns true when the game has ended.
     */
    private boolean finishIfGameOver() {
        String winner = findWinner();

        if (winner != null) {
            endGame(winner.equals(PLAYER) ? "Person" : "Bot");
            return true;
        }

        if (isBoardFull()) {
            endGame("Draw");
            return true;
        }

        return false;
    }

    private String findWinner() {
        // Rows and columns.
        for (int i = 0; i < BOARD_SIZE; i++) {
            if (hasLine(cells[i][0], cells[i][1], cells[i][2])) {
                return cells[i][0].getText().toString();
            }

            if (hasLine(cells[0][i], cells[1][i], cells[2][i])) {
                return cells[0][i].getText().toString();
            }
        }

        // Diagonals.
        if (hasLine(cells[0][0], cells[1][1], cells[2][2])) {
            return cells[1][1].getText().toString();
        }

        if (hasLine(cells[0][2], cells[1][1], cells[2][0])) {
            return cells[1][1].getText().toString();
        }

        return null;
    }

    private boolean hasLine(TextButton first, TextButton second, TextButton third) {
        String value = first.getText().toString();
        return !value.isEmpty()
            && value.equals(second.getText().toString())
            && value.equals(third.getText().toString());
    }

    private boolean isBoardFull() {
        for (TextButton[] row : cells) {
            for (TextButton cell : row) {
                if (cell.getText().toString().isEmpty()) {
                    return false;
                }
            }
        }
        return true;
    }

    private void endGame(String result) {
        if (gameFinished) {
            return;
        }

        gameFinished = true;
        if (onGameOver != null) {
            onGameOver.accept(result);
        }
    }

    public void reset() {
        for (TextButton[] row : cells) {
            for (TextButton cell : row) {
                cell.setText("");
            }
        }
        gameFinished = false;
    }
}
