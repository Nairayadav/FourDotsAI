package com.fourdots.ai;

import com.fourdots.model.GameBoard;

import java.util.List;

public class Minimax {

    private static final int WIN_SCORE = 1_000_000;

    private final BoardEvaluator evaluator;

    public Minimax() {
        this.evaluator = new BoardEvaluator();
    }

    /**
     * Finds the best column for the AI to play.
     *
     * @param board current game position
     * @param aiPlayer player controlled by the AI
     * @param depth maximum search depth
     * @return best column, or -1 if no moves are available
     */
    public int findBestMove(GameBoard board, int aiPlayer, int depth) {

        if (depth < 1) {
            throw new IllegalArgumentException(
                    "Search depth must be at least 1."
            );
        }

        int opponent = getOpponent(aiPlayer);
        List<Integer> validMoves = board.getValidMoves();

        if (validMoves.isEmpty()) {
            return -1;
        }

        // First, take an immediate winning move if one exists.
        for (int col : validMoves) {
            GameBoard simulated = new GameBoard(board);
            simulated.dropDisc(col, aiPlayer);

            if (simulated.checkWin(aiPlayer)) {
                return col;
            }
        }

        // Otherwise, search the game tree.
        int bestCol = validMoves.get(0);
        int bestScore = Integer.MIN_VALUE;

        int alpha = Integer.MIN_VALUE;
        int beta = Integer.MAX_VALUE;

        for (int col : orderMoves(validMoves)) {

            GameBoard simulated = new GameBoard(board);
            simulated.dropDisc(col, aiPlayer);

            int score = minimax(
                    simulated,
                    depth - 1,
                    false,
                    aiPlayer,
                    opponent,
                    alpha,
                    beta
            );

            if (score > bestScore) {
                bestScore = score;
                bestCol = col;
            }

            alpha = Math.max(alpha, bestScore);
        }

        return bestCol;
    }

    private int minimax(
            GameBoard board,
            int depth,
            boolean maximizing,
            int aiPlayer,
            int opponent,
            int alpha,
            int beta) {

        // Terminal positions must be evaluated before ordinary positions.
        if (board.checkWin(aiPlayer)) {
            return WIN_SCORE + depth;
        }

        if (board.checkWin(opponent)) {
            return -WIN_SCORE - depth;
        }

        if (board.isFull()) {
            return 0;
        }

        if (depth == 0) {
            return evaluator.evaluate(board, aiPlayer);
        }

        List<Integer> validMoves = orderMoves(board.getValidMoves());

        if (maximizing) {

            int maxScore = Integer.MIN_VALUE;

            for (int col : validMoves) {

                GameBoard simulated = new GameBoard(board);
                simulated.dropDisc(col, aiPlayer);

                int score = minimax(
                        simulated,
                        depth - 1,
                        false,
                        aiPlayer,
                        opponent,
                        alpha,
                        beta
                );

                maxScore = Math.max(maxScore, score);
                alpha = Math.max(alpha, maxScore);

                // Prune branches that cannot improve the result.
                if (alpha >= beta) {
                    break;
                }
            }

            return maxScore;

        } else {

            int minScore = Integer.MAX_VALUE;

            for (int col : validMoves) {

                GameBoard simulated = new GameBoard(board);
                simulated.dropDisc(col, opponent);

                int score = minimax(
                        simulated,
                        depth - 1,
                        true,
                        aiPlayer,
                        opponent,
                        alpha,
                        beta
                );

                minScore = Math.min(minScore, score);
                beta = Math.min(beta, minScore);

                if (alpha >= beta) {
                    break;
                }
            }

            return minScore;
        }
    }

    private List<Integer> orderMoves(List<Integer> moves) {

        // Explore the center columns first to improve pruning.
        moves.sort(
                (a, b) -> Integer.compare(
                        Math.abs(a - GameBoard.COLS / 2),
                        Math.abs(b - GameBoard.COLS / 2)
                )
        );

        return moves;
    }

    private int getOpponent(int player) {

        if (player == GameBoard.PLAYER_ONE) {
            return GameBoard.PLAYER_TWO;
        }

        if (player == GameBoard.PLAYER_TWO) {
            return GameBoard.PLAYER_ONE;
        }

        throw new IllegalArgumentException("Invalid player.");
    }
}