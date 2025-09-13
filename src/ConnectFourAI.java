import javax.swing.*;
import java.awt.*;

public class ConnectFourAI extends JFrame {
    private final int ROWS = 6;
    private final int COLS = 7;
    private final JButton[] buttons = new JButton[COLS];
    private final int[][] board = new int[ROWS][COLS];
    private final CellPanel[][] boardCells = new CellPanel[ROWS][COLS];
    private final JPanel boardPanel = new JPanel(new GridLayout(ROWS, COLS));
    private boolean playerOneTurn = true; // true = Player1, false = Player2/AI
    private boolean singlePlayer = true;  // true = vs AI, false = vs Player2
    private final int AI_PLAYER = 2;
    private final int HUMAN_PLAYER = 1;
    private final int DEPTH = 5; // AI search depth

    public ConnectFourAI() {
        setTitle("Connect Four with Minimax AI");
        setSize(700, 650);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Top buttons
        JPanel topPanel = new JPanel();
        for (int i = 0; i < COLS; i++) {
            final int col = i;
            buttons[i] = new JButton("↓");
            buttons[i].setFont(new Font("Arial", Font.BOLD, 24));
            buttons[i].addActionListener(e -> makeMove(col));
            topPanel.add(buttons[i]);
        }

        JButton toggleMode = new JButton("Switch Mode");
        toggleMode.addActionListener(e -> {
            singlePlayer = !singlePlayer;
            resetBoard();
            JOptionPane.showMessageDialog(this,
                    singlePlayer ? "Single Player Mode (vs AI)" : "Two Player Mode");
        });
        topPanel.add(toggleMode);
        add(topPanel, BorderLayout.NORTH);

        // Board cells
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                boardCells[r][c] = new CellPanel();
                boardPanel.add(boardCells[r][c]);
            }
        }
        add(boardPanel, BorderLayout.CENTER);
    }

    private void makeMove(int col) {
        int row = getAvailableRow(col);
        if (row == -1) return;

        board[row][col] = playerOneTurn ? HUMAN_PLAYER : AI_PLAYER;
        updateBoard();

        if (checkWin(playerOneTurn ? HUMAN_PLAYER : AI_PLAYER)) {
            highlightWinningDiscs(playerOneTurn ? HUMAN_PLAYER : AI_PLAYER);
            JOptionPane.showMessageDialog(this,
                    (playerOneTurn ? "Player 1" : (singlePlayer ? "AI" : "Player 2")) + " Wins!");
            resetBoard();
            return;
        }

        if (isBoardFull()) {
            JOptionPane.showMessageDialog(this, "Draw!");
            resetBoard();
            return;
        }

        playerOneTurn = !playerOneTurn;

        if (singlePlayer && !playerOneTurn) {
            aiMove();
        }
    }

    private void aiMove() {
        int bestScore = Integer.MIN_VALUE;
        int bestCol = -1;

        for (int col = 0; col < COLS; col++) {
            int row = getAvailableRow(col);
            if (row != -1) {
                board[row][col] = AI_PLAYER;
                int score = minimax(board, DEPTH - 1, false, Integer.MIN_VALUE, Integer.MAX_VALUE);
                board[row][col] = 0;
                if (score > bestScore) {
                    bestScore = score;
                    bestCol = col;
                }
            }
        }

        if (bestCol != -1) {
            makeMove(bestCol);
        }
    }

    private int minimax(int[][] state, int depth, boolean maximizing, int alpha, int beta) {
        if (checkWin(AI_PLAYER)) return 1000 + depth;
        if (checkWin(HUMAN_PLAYER)) return -1000 - depth;
        if (isBoardFull() || depth == 0) return evaluateBoard();

        if (maximizing) {
            int maxEval = Integer.MIN_VALUE;
            for (int col = 0; col < COLS; col++) {
                int row = getAvailableRow(state, col);
                if (row != -1) {
                    state[row][col] = AI_PLAYER;
                    int eval = minimax(state, depth - 1, false, alpha, beta);
                    state[row][col] = 0;
                    maxEval = Math.max(maxEval, eval);
                    alpha = Math.max(alpha, eval);
                    if (beta <= alpha) break;
                }
            }
            return maxEval;
        } else {
            int minEval = Integer.MAX_VALUE;
            for (int col = 0; col < COLS; col++) {
                int row = getAvailableRow(state, col);
                if (row != -1) {
                    state[row][col] = HUMAN_PLAYER;
                    int eval = minimax(state, depth - 1, true, alpha, beta);
                    state[row][col] = 0;
                    minEval = Math.min(minEval, eval);
                    beta = Math.min(beta, eval);
                    if (beta <= alpha) break;
                }
            }
            return minEval;
        }
    }

    private int evaluateBoard() {
        int score = 0;
        for (int r = 0; r < ROWS; r++) {
            if (board[r][COLS / 2] == AI_PLAYER) score += 3;
            if (board[r][COLS / 2] == HUMAN_PLAYER) score -= 3;
        }
        return score;
    }

    private int getAvailableRow(int col) {
        return getAvailableRow(board, col);
    }

    private int getAvailableRow(int[][] state, int col) {
        for (int r = ROWS - 1; r >= 0; r--) {
            if (state[r][col] == 0) return r;
        }
        return -1;
    }

    private boolean isBoardFull() {
        for (int c = 0; c < COLS; c++) {
            if (board[0][c] == 0) return false;
        }
        return true;
    }

    private boolean checkWin(int player) {
        // Horizontal
        for (int r = 0; r < ROWS; r++)
            for (int c = 0; c < COLS - 3; c++)
                if (board[r][c] == player && board[r][c + 1] == player &&
                        board[r][c + 2] == player && board[r][c + 3] == player)
                    return true;

        // Vertical
        for (int c = 0; c < COLS; c++)
            for (int r = 0; r < ROWS - 3; r++)
                if (board[r][c] == player && board[r + 1][c] == player &&
                        board[r + 2][c] == player && board[r + 3][c] == player)
                    return true;

        // Diagonal \
        for (int r = 3; r < ROWS; r++)
            for (int c = 0; c < COLS - 3; c++)
                if (board[r][c] == player && board[r - 1][c + 1] == player &&
                        board[r - 2][c + 2] == player && board[r - 3][c + 3] == player)
                    return true;

        // Diagonal /
        for (int r = 0; r < ROWS - 3; r++)
            for (int c = 0; c < COLS - 3; c++)
                if (board[r][c] == player && board[r + 1][c + 1] == player &&
                        board[r + 2][c + 2] == player && board[r + 3][c + 3] == player)
                    return true;

        return false;
    }

    private void highlightWinningDiscs(int player) {
        // Same logic as checkWin but set green border for winning discs
        for (int r = 0; r < ROWS; r++)
            for (int c = 0; c < COLS - 3; c++)
                if (board[r][c] == player && board[r][c + 1] == player &&
                        board[r][c + 2] == player && board[r][c + 3] == player) {
                    for (int i = 0; i < 4; i++)
                        boardCells[r][c + i].setBorder(BorderFactory.createLineBorder(Color.GREEN, 3));
                    return;
                }
        for (int c = 0; c < COLS; c++)
            for (int r = 0; r < ROWS - 3; r++)
                if (board[r][c] == player && board[r + 1][c] == player &&
                        board[r + 2][c] == player && board[r + 3][c] == player) {
                    for (int i = 0; i < 4; i++)
                        boardCells[r + i][c].setBorder(BorderFactory.createLineBorder(Color.GREEN, 3));
                    return;
                }
        for (int r = 3; r < ROWS; r++)
            for (int c = 0; c < COLS - 3; c++)
                if (board[r][c] == player && board[r - 1][c + 1] == player &&
                        board[r - 2][c + 2] == player && board[r - 3][c + 3] == player) {
                    for (int i = 0; i < 4; i++)
                        boardCells[r - i][c + i].setBorder(BorderFactory.createLineBorder(Color.GREEN, 3));
                    return;
                }
        for (int r = 0; r < ROWS - 3; r++)
            for (int c = 0; c < COLS - 3; c++)
                if (board[r][c] == player && board[r + 1][c + 1] == player &&
                        board[r + 2][c + 2] == player && board[r + 3][c + 3] == player) {
                    for (int i = 0; i < 4; i++)
                        boardCells[r + i][c + i].setBorder(BorderFactory.createLineBorder(Color.GREEN, 3));
                    return;
                }
    }

    private void updateBoard() {
        for (int r = 0; r < ROWS; r++)
            for (int c = 0; c < COLS; c++)
                boardCells[r][c].setValue(board[r][c]);
    }

    private void resetBoard() {
        for (int r = 0; r < ROWS; r++)
            for (int c = 0; c < COLS; c++) {
                board[r][c] = 0;
                boardCells[r][c].setBorder(BorderFactory.createLineBorder(Color.BLACK));
            }
        playerOneTurn = true;
        updateBoard();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ConnectFourAI().setVisible(true));
    }

    // Inner class for each board cell
    class CellPanel extends JPanel {
        private int value = 0; // 0 = empty, 1 = player, 2 = AI

        public void setValue(int val) {
            value = val;
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            g.setColor(Color.LIGHT_GRAY);
            g.fillRect(0, 0, getWidth(), getHeight());

            if (value == 0) g.setColor(Color.WHITE);
            else if (value == 1) g.setColor(Color.RED);
            else g.setColor(Color.YELLOW);

            g.fillOval(10, 10, getWidth() - 20, getHeight() - 20);
        }
    }
}
