package com.fourdots.ai;

import com.fourdots.model.GameBoard;

public class BoardEvaluatorDemo {

    public static void main(String[] args) {

        GameBoard board = new GameBoard();
        BoardEvaluator evaluator = new BoardEvaluator();

        // Empty board should have a neutral score.
        int emptyScore = evaluator.evaluate(
                board, GameBoard.PLAYER_ONE
        );

        System.out.println("Empty board score: " + emptyScore);

        // Give Player One three consecutive discs.
        board.dropDisc(0, GameBoard.PLAYER_ONE);
        board.dropDisc(1, GameBoard.PLAYER_ONE);
        board.dropDisc(2, GameBoard.PLAYER_ONE);

        int attackScore = evaluator.evaluate(
                board, GameBoard.PLAYER_ONE
        );

        int defenseScore = evaluator.evaluate(
                board, GameBoard.PLAYER_TWO
        );

        System.out.println("Player One attacking score: " + attackScore);
        System.out.println("Player Two defensive score: " + defenseScore);

        if (emptyScore == 0 && attackScore > defenseScore) {
            System.out.println("Evaluator tests passed!");
        } else {
            System.out.println("Evaluator tests failed!");
        }
    }
}