package com.fourdots.ai;

import com.fourdots.model.GameBoard;

import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

public class AIPlayer {

    private final int player;
    private final Difficulty difficulty;
    private final Minimax minimax;

    public AIPlayer(int player, Difficulty difficulty) {

        if (player != GameBoard.PLAYER_ONE
                && player != GameBoard.PLAYER_TWO) {
            throw new IllegalArgumentException("Invalid AI player.");
        }

        if (difficulty == null) {
            throw new IllegalArgumentException(
                    "Difficulty cannot be null."
            );
        }

        this.player = player;
        this.difficulty = difficulty;
        this.minimax = new Minimax();
    }

    public int getBestMove(GameBoard board) {

        List<Integer> validMoves = board.getValidMoves();

        if (validMoves.isEmpty()) {
            return -1;
        }

        // Beginner: choose a random valid move.
        if (difficulty == Difficulty.BEGINNER) {
            return validMoves.get(
                    ThreadLocalRandom.current()
                            .nextInt(validMoves.size())
            );
        }

        // Intermediate: prioritize immediate wins and blocks.
        if (difficulty == Difficulty.INTERMEDIATE) {

            int winningMove = findImmediateMove(board, player);

            if (winningMove != -1) {
                return winningMove;
            }

            int opponent = getOpponent();

            int blockingMove = findImmediateMove(board, opponent);

            if (blockingMove != -1) {
                return blockingMove;
            }

            return minimax.findBestMove(board, player, 1);
        }

        // Advanced and Expert: use deeper Minimax searches.
        return minimax.findBestMove(
                board,
                player,
                difficulty.getSearchDepth()
        );
    }

    private int findImmediateMove(GameBoard board, int playerToCheck) {

        for (int col : board.getValidMoves()) {

            GameBoard simulated = new GameBoard(board);
            simulated.dropDisc(col, playerToCheck);

            if (simulated.checkWin(playerToCheck)) {
                return col;
            }
        }

        return -1;
    }

    private int getOpponent() {

        return player == GameBoard.PLAYER_ONE
                ? GameBoard.PLAYER_TWO
                : GameBoard.PLAYER_ONE;
    }

    public Difficulty getDifficulty() {
        return difficulty;
    }

    public int getPlayer() {
        return player;
    }
}