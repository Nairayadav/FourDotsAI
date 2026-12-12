package com.fourdots.ai;

import com.fourdots.model.GameBoard;

public class BoardEvaluator {

    private static final int WIN_SCORE = 100_000;
    private static final int CENTER_BONUS = 3;

    public int evaluate(GameBoard game, int aiPlayer) {

        int opponent = (aiPlayer == GameBoard.PLAYER_ONE)
                ? GameBoard.PLAYER_TWO
                : GameBoard.PLAYER_ONE;

        if (game.checkWin(aiPlayer)) {
            return WIN_SCORE;
        }

        if (game.checkWin(opponent)) {
            return -WIN_SCORE;
        }

        int[][] board = game.getBoardCopy();
        int score = 0;

        // Reward control of the center column.
        int centerCol = GameBoard.COLS / 2;

        for (int row = 0; row < GameBoard.ROWS; row++) {

            if (board[row][centerCol] == aiPlayer) {
                score += CENTER_BONUS;
            } else if (board[row][centerCol] == opponent) {
                score -= CENTER_BONUS;
            }
        }

        // Evaluate horizontal sequences.
        for (int row = 0; row < GameBoard.ROWS; row++) {
            for (int col = 0; col < GameBoard.COLS - 3; col++) {

                score += evaluateWindow(
                        board, row, col, 0, 1, aiPlayer, opponent
                );
            }
        }

        // Evaluate vertical sequences.
        for (int row = 0; row < GameBoard.ROWS - 3; row++) {
            for (int col = 0; col < GameBoard.COLS; col++) {

                score += evaluateWindow(
                        board, row, col, 1, 0, aiPlayer, opponent
                );
            }
        }

        // Evaluate diagonal sequences.
        for (int row = 0; row < GameBoard.ROWS - 3; row++) {
            for (int col = 0; col < GameBoard.COLS - 3; col++) {

                score += evaluateWindow(
                        board, row, col, 1, 1, aiPlayer, opponent
                );
            }
        }

        for (int row = 3; row < GameBoard.ROWS; row++) {
            for (int col = 0; col < GameBoard.COLS - 3; col++) {

                score += evaluateWindow(
                        board, row, col, -1, 1, aiPlayer, opponent
                );
            }
        }

        return score;
    }

    private int evaluateWindow(
            int[][] board,
            int startRow,
            int startCol,
            int rowStep,
            int colStep,
            int aiPlayer,
            int opponent) {

        int aiCount = 0;
        int opponentCount = 0;
        int emptyCount = 0;

        for (int i = 0; i < 4; i++) {

            int row = startRow + i * rowStep;
            int col = startCol + i * colStep;

            int cell = board[row][col];

            if (cell == aiPlayer) {
                aiCount++;
            } else if (cell == opponent) {
                opponentCount++;
            } else {
                emptyCount++;
            }
        }

        // A sequence containing both players cannot win.
        if (aiCount > 0 && opponentCount > 0) {
            return 0;
        }

        if (aiCount == 4) {
            return 10_000;
        }

        if (opponentCount == 4) {
            return -10_000;
        }

        if (aiCount == 3 && emptyCount == 1) {
            return 100;
        }

        if (aiCount == 2 && emptyCount == 2) {
            return 10;
        }

        if (opponentCount == 3 && emptyCount == 1) {
            return -120;
        }

        if (opponentCount == 2 && emptyCount == 2) {
            return -10;
        }

        return 0;
    }
}