package com.fourdots.ai;

import com.fourdots.model.GameBoard;

public class MinimaxDemo {

    public static void main(String[] args) {

        Minimax minimax = new Minimax();

        // Test 1: AI should take an immediate win.
        GameBoard winningBoard = new GameBoard();

        winningBoard.dropDisc(0, GameBoard.PLAYER_TWO);
        winningBoard.dropDisc(1, GameBoard.PLAYER_TWO);
        winningBoard.dropDisc(2, GameBoard.PLAYER_TWO);

        int winningMove = minimax.findBestMove(
                winningBoard,
                GameBoard.PLAYER_TWO,
                4
        );

        System.out.println("AI winning move: " + winningMove);
        System.out.println("Winning move test: " + (winningMove == 3));

        // Test 2: AI should block the opponent.
        GameBoard defensiveBoard = new GameBoard();

        defensiveBoard.dropDisc(0, GameBoard.PLAYER_ONE);
        defensiveBoard.dropDisc(1, GameBoard.PLAYER_ONE);
        defensiveBoard.dropDisc(2, GameBoard.PLAYER_ONE);

        int defensiveMove = minimax.findBestMove(
                defensiveBoard,
                GameBoard.PLAYER_TWO,
                4
        );

        System.out.println("AI defensive move: " + defensiveMove);
        System.out.println("Blocking test: " + (defensiveMove == 3));

        // Test 3: Original board must remain unchanged.
        System.out.println(
                "Original board preserved: "
                        + (winningBoard.getCell(5, 3)
                        == GameBoard.EMPTY)
        );
    }
}