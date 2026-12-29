package com.catbiologymc.games.tictactoe;

import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import java.util.Random;
import java.util.function.Consumer;

public class Board extends Table {

    private final TextButton[][] cells = new TextButton[3][3];
    private final Consumer<String> onFinished;
    private boolean gameOver;
    private boolean xTurn = true;
    private int numberOfButtonsClicked = 0;

    private boolean matches(String mark, TextButton a, TextButton b, TextButton c) {
        return mark.contentEquals(a.getText())
            && mark.contentEquals(b.getText())
            && mark.contentEquals(c.getText());
    }

    private boolean hasWon(String mark) {
        for (int i = 0; i < 3; i++) {
            if (matches(mark, cells[i][0], cells[i][1], cells[i][2])
                || matches(mark, cells[0][i], cells[1][i], cells[2][i])) {
                return true;
            }
        }
        return matches(mark, cells[0][0], cells[1][1], cells[2][2])
            || matches(mark, cells[0][2], cells[1][1], cells[2][0]);
    }

    private boolean finishIfNeeded(String mark) {
        String message;
        if (hasWon(mark)) {
            message = "X".equals(mark) ? "You Won" : "You Lost";
        } else if (numberOfButtonsClicked == 9) {
            message = "Draw";
        } else {
            return false;
        }

        gameOver = true;
        onFinished.accept(message);
        return true;
    }

    public Board(Skin skin, Consumer<String> onFinished) {
        super(skin);
        this.onFinished = onFinished;

        defaults().width(110).height(110).pad(4);

        for (int row = 0; row < 3; row++) {

            for (int col = 0; col < 3; col++) {

                TextButton cell = new TextButton("", skin);

                cells[row][col] = cell;

                cell.addListener(new ClickListener() {
                    @Override
                    public void clicked(InputEvent event, float x, float y) {

                        if (gameOver || !cell.getText().toString().isEmpty()) {
                            return;
                        }

                        cell.setText("X");
                        numberOfButtonsClicked++;
                        if (finishIfNeeded("X")) {
                            return;
                        }

                        xTurn = !xTurn;

                        if (!xTurn) {
                            boolean succeed = numberOfButtonsClicked == 9;

                            while (!succeed) {
                                Random random = new Random();
                                int randomNumber = random.nextInt(9);
                                TextButton button = cells[randomNumber / 3][randomNumber % 3];
                                String cellValue = button.getText().toString();

                                if (cellValue.isEmpty()) {
                                    button.setText("0");
                                    numberOfButtonsClicked++;
                                    succeed = true;
                                } else {
                                    succeed = false;
                                }
                            }

                            xTurn = !xTurn;
                            finishIfNeeded("0");
                        }
                    }
                });

                add(cell);
            }

            row();
        }
    }

    public void reset() {

        for (TextButton[] row : cells) {
            for (TextButton cell : row) {
                cell.setText("");
            }
        }

        xTurn = true;
        numberOfButtonsClicked = 0;
        gameOver = false;
    }
}
