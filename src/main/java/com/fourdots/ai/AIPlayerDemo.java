package com.fourdots.ai;

import com.fourdots.model.GameBoard;

public class AIPlayerDemo {

    public static void main(String[] args) {

        GameBoard board = new GameBoard();

        board.dropDisc(0, GameBoard.PLAYER_ONE);
        board.dropDisc(1, GameBoard.PLAYER_TWO);
        board.dropDisc(2, GameBoard.PLAYER_ONE);

        for (Difficulty difficulty : Difficulty.values()) {

            AIPlayer ai = new AIPlayer(
                    GameBoard.PLAYER_TWO,
                    difficulty
            );

            long startTime = System.nanoTime();

            int move = ai.getBestMove(board);

            long elapsedTime = System.nanoTime() - startTime;

            boolean valid = board.getValidMoves().contains(move);

            System.out.println(
                    difficulty.getDisplayName()
                            + " | Move: " + move
                            + " | Valid: " + valid
                            + " | Time: "
                            + elapsedTime / 1_000_000.0
                            + " ms"
            );
        }
    }
}