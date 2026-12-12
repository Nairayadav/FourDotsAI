package com.fourdots.model;

import java.util.ArrayList;
import java.util.List;

public class GameBoard {

    public static final int ROWS = 6;
    public static final int COLS = 7;

    public static final int EMPTY = 0;
    public static final int PLAYER_ONE = 1;
    public static final int PLAYER_TWO = 2;

    private final int[][] board;

    public GameBoard() {
        board = new int[ROWS][COLS];
    }

    public GameBoard(GameBoard other) {
        this.board = other.getBoardCopy();
    }

    // Place a disc in the selected column.
    // Returns true if the move is valid.
    public boolean dropDisc(int col, int player) {

        if (col < 0 || col >= COLS) {
            return false;
        }

        if (player != PLAYER_ONE && player != PLAYER_TWO) {
            return false;
        }

        int row = getAvailableRow(col);

        if (row == -1) {
            return false;
        }

        board[row][col] = player;
        return true;
    }

    // Find the lowest available row in a column.
    public int getAvailableRow(int col) {

        if (col < 0 || col >= COLS) {
            return -1;
        }

        for (int row = ROWS - 1; row >= 0; row--) {
            if (board[row][col] == EMPTY) {
                return row;
            }
        }

        return -1;
    }

    // Check whether a player has connected four discs.
    public boolean checkWin(int player) {

        // Horizontal
        for (int row = 0; row < ROWS; row++) {
            for (int col = 0; col < COLS - 3; col++) {

                if (board[row][col] == player
                        && board[row][col + 1] == player
                        && board[row][col + 2] == player
                        && board[row][col + 3] == player) {
                    return true;
                }
            }
        }

        // Vertical
        for (int row = 0; row < ROWS - 3; row++) {
            for (int col = 0; col < COLS; col++) {

                if (board[row][col] == player
                        && board[row + 1][col] == player
                        && board[row + 2][col] == player
                        && board[row + 3][col] == player) {
                    return true;
                }
            }
        }

        // Diagonal: bottom-left to top-right
        for (int row = 3; row < ROWS; row++) {
            for (int col = 0; col < COLS - 3; col++) {

                if (board[row][col] == player
                        && board[row - 1][col + 1] == player
                        && board[row - 2][col + 2] == player
                        && board[row - 3][col + 3] == player) {
                    return true;
                }
            }
        }

        // Diagonal: top-left to bottom-right
        for (int row = 0; row < ROWS - 3; row++) {
            for (int col = 0; col < COLS - 3; col++) {

                if (board[row][col] == player
                        && board[row + 1][col + 1] == player
                        && board[row + 2][col + 2] == player
                        && board[row + 3][col + 3] == player) {
                    return true;
                }
            }
        }

        return false;
    }

    // Check whether the board is full.
    public boolean isFull() {

        for (int col = 0; col < COLS; col++) {
            if (board[0][col] == EMPTY) {
                return false;
            }
        }

        return true;
    }

    // Return all columns where a move can be made.
    public List<Integer> getValidMoves() {

        List<Integer> validMoves = new ArrayList<>();

        for (int col = 0; col < COLS; col++) {
            if (board[0][col] == EMPTY) {
                validMoves.add(col);
            }
        }

        return validMoves;
    }

    // Read a cell without exposing the internal array.
    public int getCell(int row, int col) {

        if (row < 0 || row >= ROWS || col < 0 || col >= COLS) {
            throw new IndexOutOfBoundsException("Invalid board position.");
        }

        return board[row][col];
    }

    // Return a defensive copy of the board.
    public int[][] getBoardCopy() {

        int[][] copy = new int[ROWS][COLS];

        for (int row = 0; row < ROWS; row++) {
            System.arraycopy(board[row], 0, copy[row], 0, COLS);
        }

        return copy;
    }

    // Reset the board for a new game.
    public void reset() {

        for (int row = 0; row < ROWS; row++) {
            for (int col = 0; col < COLS; col++) {
                board[row][col] = EMPTY;
            }
        }
    }
}