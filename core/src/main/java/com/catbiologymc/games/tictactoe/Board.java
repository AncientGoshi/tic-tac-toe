package com.catbiologymc.games.tictactoe;

import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import org.w3c.dom.Text;

import java.util.Random;

public class Board extends Table {

    private final TextButton[][] cells = new TextButton[3][3];
    private boolean xTurn = true;
    private int numberOfButtonsClicked = 0;

    String checkWins(TextButton[][] cells) {
        String won = "Draw";
        // Checks if person wins
        // Horizontal

        if (cells[0][0].getText().toString() == "X" && cells[1][0].getText().toString() == "X" && cells[2][0].getText().toString() == "X") {
            won = "Person";
        }
        if (cells[0][1].getText().toString() == "X" && cells[1][1].getText().toString() == "X" && cells[2][1].getText().toString() == "X") {
            won = "Person";
        }
        if (cells[0][2].getText().toString() == "X" && cells[1][2].getText().toString() == "X" && cells[2][2].getText().toString() == "X") {
            won = "Person";
        }
        // Vertical
        if (cells[0][0].getText().toString() == "X" && cells[0][1].getText().toString() == "X" && cells[0][2].getText().toString() == "X") {
            won = "Person";
        }
        if (cells[0][0].getText().toString() == "X" && cells[1][1].getText().toString() == "X" && cells[0][2].getText().toString() == "X") {
            won = "Person";
        }
        if (cells[0][0].getText().toString() == "X" && cells[2][1].getText().toString() == "X" && cells[0][2].getText().toString() == "X") {
            won = "Person";
        }
        // Diagonals
        if (cells[0][0].getText().toString() == "X" && cells[1][1].getText().toString() == "X" && cells[2][2].getText().toString() == "X") {
            won = "Person";
        }
        if (cells[2][0].getText().toString() == "X" && cells[1][1].getText().toString() == "X" && cells[0][2].getText().toString() == "X") {
            won = "Person";
        }


        // Checks if bot wins

        // Horizontal
        if (cells[0][0].getText().toString() == "0" && cells[1][0].getText().toString() == "0" && cells[2][0].getText().toString() == "0") {
            won = "Bot";
        }
        if (cells[0][1].getText().toString() == "0" && cells[1][1].getText().toString() == "0" && cells[2][1].getText().toString() == "0") {
            won = "Bot";
        }
        if (cells[0][2].getText().toString() == "0" && cells[1][2].getText().toString() == "0" && cells[2][2].getText().toString() == "0") {
            won = "Bot";
        }
        // Vertical
        if (cells[0][0].getText().toString() == "0" && cells[0][1].getText().toString() == "0" && cells[0][2].getText().toString() == "0") {
            won = "Bot";
        }
        if (cells[0][0].getText().toString() == "0" && cells[1][1].getText().toString() == "0" && cells[0][2].getText().toString() == "0") {
            won = "Bot";
        }
        if (cells[0][0].getText().toString() == "0" && cells[2][1].getText().toString() == "0" && cells[0][2].getText().toString() == "0") {
            won = "Bot";
        }
        // Diagonals
        if (cells[0][0].getText().toString() == "0" && cells[1][1].getText().toString() == "0" && cells[2][2].getText().toString() == "0") {
            won = "Bot";
        }
        if (cells[2][0].getText().toString() == "0" && cells[1][1].getText().toString() == "0" && cells[0][2].getText().toString() == "0") {
            won = "Bot";
        }
        return won;
    }

    public Board(Skin skin) {
        super(skin);

        defaults().width(110).height(110).pad(4);

        for (int row = 0; row < 3; row++) {

            for (int col = 0; col < 3; col++) {

                TextButton cell = new TextButton("", skin);

                cells[row][col] = cell;

                cell.addListener(new ClickListener() {
                    @Override
                    public void clicked(InputEvent event, float x, float y) {

                        if (!cell.getText().toString().isEmpty()) {
                            return;
                        }

                        cell.setText("X");
                        numberOfButtonsClicked++;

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
    }
}
