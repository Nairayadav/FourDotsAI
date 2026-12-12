package com.fourdots.model;

public class GameBoardDemo {

    public static void main(String[] args) {

        GameBoard game = new GameBoard();

        System.out.println("=== Four Dots AI: Board Test ===");

        // Test 1: Valid move
        boolean movePlaced = game.dropDisc(3, GameBoard.PLAYER_ONE);
        System.out.println("Valid move accepted: " + movePlaced);

        // Test 2: Invalid column
        boolean invalidMove = game.dropDisc(7, GameBoard.PLAYER_ONE);
        System.out.println("Invalid move rejected: " + !invalidMove);

        // Test 3: Disc falls to the bottom
        int bottomRow = game.getAvailableRow(3);
        System.out.println("Next available row in column 3: " + bottomRow);

        // Test 4: Four horizontal discs
        game.reset();

        for (int col = 0; col < 4; col++) {
            game.dropDisc(col, GameBoard.PLAYER_ONE);
        }

        System.out.println(
                "Horizontal win detected: "
                        + game.checkWin(GameBoard.PLAYER_ONE)
        );

        // Test 5: Reset
        game.reset();

        System.out.println(
                "Board reset successfully: "
                        + !game.checkWin(GameBoard.PLAYER_ONE)
        );

        System.out.println("=== Tests completed ===");
    }
}