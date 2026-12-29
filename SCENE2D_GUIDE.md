# Scene2D in this tic-tac-toe project

You’re already using Scene2D correctly in one important way: [`main.java`](core/src/main/java/com/catbiologymc/games/tictactoe/main.java#L17) creates a `Stage`, gives it input, and calls `stage.act(delta)` before `stage.draw()` every frame. The next step is letting Scene2D lay out your UI instead of positioning everything yourself.

## The mental model

- **`Stage`** is the whole scene. It draws actors and routes mouse, touch, and keyboard events.
- **`Actor`** is anything on the scene. Your `Label` and `TextButton` are actors. So is the entire `Board`, because it extends `Table`.
- **`Table`** arranges actors in rows and columns. `add(actor)` adds a cell to the current row; `row()` starts the next one.
- **`Skin`** supplies fonts, colors, and button styles. It controls how things look, not where they go.

Your welcome screen looks like this:

```text
Stage
└── Welcome menu (Table)
    ├── Title (Label)
    ├── Singleplayer (TextButton)
    └── Multiplayer (TextButton)
```

When you click **Singleplayer**, the stage routes the click to the button, the listener calls `showSingleplayer()`, and the menu gets swapped for the board. You don't need a new stage for every view.

## Exercise: let a table center the board

In [`WelcomeMenu.java`](core/src/main/java/com/catbiologymc/games/tictactoe/WelcomeMenu.java#L74), `showSingleplayer()` calculates the board position from `800`, `480`, and `354`. Try replacing that manual sizing and positioning with a layout:

```java
private void showSingleplayer() {
    menu.remove();

    Table gameLayout = new Table();
    gameLayout.setFillParent(true);
    gameLayout.center();

    Board board = new Board(skin);
    gameLayout.add(board);

    stage.addActor(gameLayout);
}
```

1. **`setFillParent(true)`** makes the outer table fill the stage. The `FitViewport` still keeps the game at an `800 × 480` virtual size and may letterbox the window.
2. **`center()`** centers the contents of the table. It doesn't move the table itself.
3. **`add(board)`** lets the outer table use the board’s preferred size. [`Board.java`](core/src/main/java/com/catbiologymc/games/tictactoe/Board.java#L81) already defines that size through its three rows of `110 × 110` cells and their padding.

**Rule of thumb:** If a `Table` manages an actor, size and place it through the table cell (`width`, `height`, `pad`, and alignment), not by calling `setPosition()` on the actor. Otherwise, the next layout pass can undo your manual changes.

Try adding `gameLayout.setDebug(true);` and `board.setDebug(true);` after building the layout, then resize the window. The debug outlines show which table owns which space. Once that clicks, try laying out a **Back** button underneath with `gameLayout.row()` followed by `gameLayout.add(backButton).padTop(12)`. No coordinate math, no juggling potatos.
