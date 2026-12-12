package com.fourdots.ui;

import com.fourdots.ai.AIPlayer;
import com.fourdots.ai.Difficulty;
import com.fourdots.model.GameBoard;

import javafx.concurrent.Task;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.animation.ParallelTransition;
import javafx.animation.ScaleTransition;
import javafx.util.Duration;

import java.util.HashSet;
import java.util.Set;

public class GameView extends BorderPane {

    private final GameBoard board = new GameBoard();

    private final Circle[][] cells =
            new Circle[GameBoard.ROWS][GameBoard.COLS];

    private final Label statusLabel =
            new Label("Player 1's turn");

    private final ComboBox<String> modeSelector =
            new ComboBox<>();

    private final ComboBox<Difficulty> difficultySelector =
            new ComboBox<>();

    private GridPane boardGrid;

    private int currentPlayer = GameBoard.PLAYER_ONE;

    private boolean gameOver = false;
    private boolean aiThinking = false;

    private Task<Integer> aiTask;

    private final Color[] playerColors = {
            Color.TRANSPARENT,
            Color.web("#FF4D6D"),
            Color.web("#FFD166")
    };

    public GameView() {

        setPadding(new Insets(10));
        setStyle("-fx-background-color: #101827;");

        createHeader();
        createBoard();
        createFooter();

        updateBoard();
    }

    // HEADER AND GAME SETTINGS

    private void createHeader() {

        Label title = new Label("FOUR DOTS AI");

        title.setStyle(
                "-fx-font-size: 30px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-text-fill: white;"
        );

        Label subtitle = new Label("Connect Four Challenge");

        subtitle.setStyle(
                "-fx-font-size: 14px;" +
                        "-fx-text-fill: #9CA3AF;"
        );

        modeSelector.getItems().addAll(
                "Human vs AI",
                "Two Players"
        );

        modeSelector.setValue("Human vs AI");

        difficultySelector.getItems().addAll(
                Difficulty.values()
        );

        difficultySelector.setValue(Difficulty.BEGINNER);

        modeSelector.setOnAction(event -> resetGame());
        difficultySelector.setOnAction(event -> resetGame());

        Label modeLabel = new Label("Game Mode");
        Label difficultyLabel = new Label("Difficulty");

        modeLabel.setStyle("-fx-text-fill: white;");
        difficultyLabel.setStyle("-fx-text-fill: white;");

        VBox modeBox = new VBox(6, modeLabel, modeSelector);
        VBox difficultyBox =
                new VBox(6, difficultyLabel, difficultySelector);

        HBox settings = new HBox(20, modeBox, difficultyBox);

        settings.setAlignment(Pos.CENTER);

        VBox header = new VBox(
                10,
                title,
                subtitle,
                settings
        );

        header.setAlignment(Pos.CENTER);

        header.setPadding(new Insets(10, 0, 12, 0));

        setTop(header);
    }

    // CONNECT FOUR BOARD

    private void createBoard() {

        boardGrid = new GridPane();

        boardGrid.setAlignment(Pos.CENTER);
        boardGrid.setHgap(4);
        boardGrid.setVgap(4);
        boardGrid.setPadding(new Insets(6));

        boardGrid.setStyle(
                "-fx-background-color: #2563EB;" +
                        "-fx-background-radius: 18;"
        );

        for (int col = 0; col < GameBoard.COLS; col++) {

            final int selectedColumn = col;

            Button dropButton = new Button("↓");

            dropButton.setMaxWidth(Double.MAX_VALUE);

            dropButton.setStyle(
                    "-fx-background-color: #1D4ED8;" +
                            "-fx-text-fill: white;" +
                            "-fx-font-size: 20px;" +
                            "-fx-font-weight: bold;" +
                            "-fx-background-radius: 8;"
            );

            dropButton.setOnAction(
                    event -> handleMove(selectedColumn)
            );

            boardGrid.add(dropButton, col, 0);
        }

        for (int row = 0; row < GameBoard.ROWS; row++) {

            for (int col = 0; col < GameBoard.COLS; col++) {

                Circle disc = new Circle(25);

                disc.setFill(Color.web("#E5E7EB"));

                disc.setStroke(Color.web("#1E40AF"));
                disc.setStrokeWidth(2);

                cells[row][col] = disc;

                boardGrid.add(disc, col, row + 1);
            }
        }

        setCenter(boardGrid);
    }

    // FOOTER

    private void createFooter() {

        statusLabel.setStyle(
                "-fx-font-size: 18px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-text-fill: white;"
        );

        Button resetButton = new Button("New Game");

        resetButton.setStyle(
                "-fx-background-color: #10B981;" +
                        "-fx-text-fill: white;" +
                        "-fx-font-size: 14px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-padding: 10 25 10 25;" +
                        "-fx-background-radius: 8;"
        );

        resetButton.setOnAction(event -> resetGame());

        VBox footer = new VBox(
                10,
                statusLabel,
                resetButton
        );

        footer.setAlignment(Pos.CENTER);

        footer.setPadding(new Insets(12, 0, 5, 0));

        setBottom(footer);
    }

    // HUMAN MOVE

    private void handleMove(int column) {

        if (gameOver || aiThinking) {
            return;
        }

        if (isAIMode()
                && currentPlayer == GameBoard.PLAYER_TWO) {
            return;
        }

        makeMove(column);
    }

    // PROCESS MOVE

    private void makeMove(int column) {

        boolean moved = board.dropDisc(column, currentPlayer);

        if (!moved) {

            statusLabel.setText(
                    "Column is full! Try another."
            );

            return;
        }

        updateBoard();

        if (board.checkWin(currentPlayer)) {
            highlightWinningDiscs(currentPlayer);
            statusLabel.setText(
                    isAIMode() && currentPlayer == GameBoard.PLAYER_TWO
                            ? "AI wins! 🤖"
                            : "Player " + currentPlayer + " wins! 🎉"
            );

            gameOver = true;

            return;
        }

        if (board.isFull()) {

            statusLabel.setText("It's a draw!");

            gameOver = true;

            return;
        }

        currentPlayer = currentPlayer == GameBoard.PLAYER_ONE
                ? GameBoard.PLAYER_TWO
                : GameBoard.PLAYER_ONE;

        if (isAIMode()
                && currentPlayer == GameBoard.PLAYER_TWO) {

            startAIMove();

        } else {

            statusLabel.setText(
                    "Player " + currentPlayer + "'s turn"
            );
        }
    }

    // AI EXECUTION IN BACKGROUND

    private void startAIMove() {

        aiThinking = true;

        boardGrid.setDisable(true);

        statusLabel.setText(
                "AI is thinking... 🤖"
        );

        AIPlayer aiPlayer = new AIPlayer(
                GameBoard.PLAYER_TWO,
                difficultySelector.getValue()
        );

        GameBoard boardSnapshot = new GameBoard(board);

        aiTask = new Task<>() {

            @Override
            protected Integer call() {

                return aiPlayer.getBestMove(boardSnapshot);
            }
        };

        Task<Integer> currentTask = aiTask;

        currentTask.setOnSucceeded(event -> {

            if (currentTask != aiTask || gameOver) {
                return;
            }

            int aiMove = currentTask.getValue();

            aiThinking = false;

            boardGrid.setDisable(false);

            if (aiMove < 0 || !board.dropDisc(
                    aiMove,
                    GameBoard.PLAYER_TWO
            )) {

                statusLabel.setText(
                        "AI could not make a move."
                );

                gameOver = true;

                return;
            }

            updateBoard();

            if (board.checkWin(GameBoard.PLAYER_TWO)) {
                highlightWinningDiscs(GameBoard.PLAYER_TWO);

                statusLabel.setText("AI wins! 🤖");

                gameOver = true;

                return;
            }

            if (board.isFull()) {

                statusLabel.setText("It's a draw!");

                gameOver = true;

                return;
            }

            currentPlayer = GameBoard.PLAYER_ONE;

            statusLabel.setText("Your turn!");

        });

        currentTask.setOnFailed(event -> {

            if (currentTask != aiTask) {
                return;
            }

            aiThinking = false;

            boardGrid.setDisable(false);

            statusLabel.setText(
                    "AI error: " +
                            currentTask.getException().getMessage()
            );
        });

        Thread aiThread = new Thread(currentTask);

        aiThread.setDaemon(true);

        aiThread.start();
    }

    // GAME MODE

    private boolean isAIMode() {

        return "Human vs AI".equals(
                modeSelector.getValue()
        );
    }

    // UPDATE BOARD DISPLAY

    private void updateBoard() {

        for (int row = 0; row < GameBoard.ROWS; row++) {

            for (int col = 0; col < GameBoard.COLS; col++) {

                int value = board.getCell(row, col);

                // Reset winning animation appearance
                cells[row][col].setStroke(Color.web("#1E40AF"));
                cells[row][col].setStrokeWidth(2);

                cells[row][col].setScaleX(1.0);
                cells[row][col].setScaleY(1.0);

                // Update disc colour
                if (value == GameBoard.EMPTY) {

                    cells[row][col].setFill(
                            Color.web("#E5E7EB")
                    );

                } else {

                    cells[row][col].setFill(
                            playerColors[value]
                    );
                }
            }
        }
    }

    // RESET GAME

    private void highlightWinningDiscs(int player) {

        Set<Circle> winningDiscs = new HashSet<>();

        int[][] directions = {
                {0, 1},   // Horizontal
                {1, 0},   // Vertical
                {1, 1},   // Diagonal down-right
                {1, -1}   // Diagonal down-left
        };

        for (int row = 0; row < GameBoard.ROWS; row++) {
            for (int col = 0; col < GameBoard.COLS; col++) {

                if (board.getCell(row, col) != player) {
                    continue;
                }

                for (int[] direction : directions) {

                    int count = 0;

                    for (int i = 0; i < 4; i++) {

                        int r = row + i * direction[0];
                        int c = col + i * direction[1];

                        if (r < 0 || r >= GameBoard.ROWS ||
                                c < 0 || c >= GameBoard.COLS ||
                                board.getCell(r, c) != player) {
                            break;
                        }

                        count++;
                    }

                    if (count == 4) {
                        for (int i = 0; i < 4; i++) {

                            int r = row + i * direction[0];
                            int c = col + i * direction[1];

                            winningDiscs.add(cells[r][c]);
                        }
                    }
                }
            }
        }

        ParallelTransition animations = new ParallelTransition();

        for (Circle disc : winningDiscs) {

            disc.setStroke(Color.WHITE);
            disc.setStrokeWidth(5);

            ScaleTransition pulse =
                    new ScaleTransition(Duration.millis(350), disc);

            pulse.setFromX(1.0);
            pulse.setFromY(1.0);
            pulse.setToX(1.25);
            pulse.setToY(1.25);

            pulse.setCycleCount(6);
            pulse.setAutoReverse(true);

            animations.getChildren().add(pulse);
        }

        animations.play();
    }
    // RESET GAME

    private void resetGame() {

        if (aiTask != null && aiTask.isRunning()) {
            aiTask.cancel();
        }

        aiTask = null;
        aiThinking = false;

        boardGrid.setDisable(false);

        board.reset();

        currentPlayer = GameBoard.PLAYER_ONE;
        gameOver = false;

        statusLabel.setText("Player 1's turn");

        updateBoard();
    }
}