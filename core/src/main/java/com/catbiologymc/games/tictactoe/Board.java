package com.catbiologymc.games.tictactoe;

import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import java.util.Random;

public class Board extends Table {

    private final TextButton[][] cells = new TextButton[3][3];
    private boolean xTurn = true;
    private int numberOfButtonsClicked = 0;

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
                            boolean succeed = false;
                            if (numberOfButtonsClicked == 9){
                                return;
                            }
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
