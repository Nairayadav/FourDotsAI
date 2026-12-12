package com.fourdots.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GameBoardTest {

    @Test
    void testDiscPlacement() {
        GameBoard board = new GameBoard();

        assertTrue(board.dropDisc(3, GameBoard.PLAYER_ONE));

        assertEquals(
                GameBoard.PLAYER_ONE,
                board.getCell(5, 3)
        );
    }

    @Test
    void testHorizontalWin() {
        GameBoard board = new GameBoard();

        for (int col = 0; col < 4; col++) {
            board.dropDisc(col, GameBoard.PLAYER_ONE);
        }

        assertTrue(board.checkWin(GameBoard.PLAYER_ONE));
    }

    @Test
    void testVerticalWin() {
        GameBoard board = new GameBoard();

        for (int i = 0; i < 4; i++) {
            board.dropDisc(2, GameBoard.PLAYER_ONE);
        }

        assertTrue(board.checkWin(GameBoard.PLAYER_ONE));
    }

    @Test
    void testBoardReset() {
        GameBoard board = new GameBoard();

        board.dropDisc(3, GameBoard.PLAYER_ONE);
        board.reset();

        assertEquals(
                GameBoard.EMPTY,
                board.getCell(5, 3)
        );
    }

    @Test
    void testBoardCopyIndependence() {
        GameBoard original = new GameBoard();

        original.dropDisc(3, GameBoard.PLAYER_ONE);

        GameBoard copy = new GameBoard(original);

        copy.dropDisc(3, GameBoard.PLAYER_TWO);

        assertEquals(
                GameBoard.EMPTY,
                original.getCell(4, 3)
        );

        assertEquals(
                GameBoard.PLAYER_TWO,
                copy.getCell(4, 3)
        );
    }

    @Test
    void testFullColumn() {
        GameBoard board = new GameBoard();

        for (int i = 0; i < GameBoard.ROWS; i++) {
            int player = (i % 2 == 0)
                    ? GameBoard.PLAYER_ONE
                    : GameBoard.PLAYER_TWO;

            assertTrue(board.dropDisc(0, player));
        }

        assertFalse(
                board.dropDisc(0, GameBoard.PLAYER_ONE)
        );
    }
}