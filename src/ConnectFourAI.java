import com.fourdots.ai.AIPlayer;
import com.fourdots.ai.Difficulty;
import com.fourdots.model.GameBoard;

import javax.swing.*;
import java.awt.*;

public class ConnectFourAI extends JFrame {

    private final JButton[] columnButtons =
            new JButton[GameBoard.COLS];

    private final GameBoard gameBoard = new GameBoard();

    private final CellPanel[][] boardCells =
            new CellPanel[GameBoard.ROWS][GameBoard.COLS];

    private final JPanel boardPanel =
            new JPanel(new GridLayout(
                    GameBoard.ROWS,
                    GameBoard.COLS,
                    5,
                    5
            ));

    private boolean playerOneTurn = true;
    private boolean singlePlayer = true;
    private boolean gameOver = false;

    private Difficulty difficulty = Difficulty.INTERMEDIATE;

    private AIPlayer aiPlayer = new AIPlayer(
            GameBoard.PLAYER_TWO,
            difficulty
    );

    private final JLabel statusLabel =
            new JLabel("Your turn", SwingConstants.CENTER);

    public ConnectFourAI() {

        setTitle("Four Dots AI - Ultimate Edition");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(760, 720);
        setMinimumSize(new Dimension(650, 600));
        setLocationRelativeTo(null);

        setLayout(new BorderLayout(10, 10));

        createTopPanel();
        createBoard();
        createBottomPanel();

        updateStatus();
    }

    private void createTopPanel() {

        JPanel topPanel = new JPanel(
                new FlowLayout(FlowLayout.CENTER, 8, 12)
        );

        for (int col = 0; col < GameBoard.COLS; col++) {

            final int selectedColumn = col;

            JButton button = new JButton("↓");
            button.setFont(new Font("Arial", Font.BOLD, 20));
            button.setFocusPainted(false);

            button.addActionListener(
                    e -> handlePlayerMove(selectedColumn)
            );

            columnButtons[col] = button;
            topPanel.add(button);
        }

        JButton modeButton = new JButton("Game Mode");

        modeButton.addActionListener(e -> selectGameMode());

        JButton difficultyButton = new JButton("Difficulty");

        difficultyButton.addActionListener(
                e -> selectDifficulty()
        );

        JButton restartButton = new JButton("New Game");

        restartButton.addActionListener(
                e -> resetGame()
        );

        topPanel.add(modeButton);
        topPanel.add(difficultyButton);
        topPanel.add(restartButton);

        add(topPanel, BorderLayout.NORTH);
    }

    private void createBoard() {

        boardPanel.setBackground(new Color(30, 41, 90));
        boardPanel.setBorder(
                BorderFactory.createEmptyBorder(12, 12, 12, 12)
        );

        for (int row = 0; row < GameBoard.ROWS; row++) {

            for (int col = 0; col < GameBoard.COLS; col++) {

                CellPanel cell = new CellPanel();

                boardCells[row][col] = cell;
                boardPanel.add(cell);
            }
        }

        add(boardPanel, BorderLayout.CENTER);
    }

    private void createBottomPanel() {

        JPanel bottomPanel = new JPanel(new BorderLayout());

        statusLabel.setFont(
                new Font("Arial", Font.BOLD, 18)
        );

        statusLabel.setBorder(
                BorderFactory.createEmptyBorder(10, 10, 15, 10)
        );

        bottomPanel.add(statusLabel, BorderLayout.CENTER);

        add(bottomPanel, BorderLayout.SOUTH);
    }

    private void selectGameMode() {

        String[] options = {
                "Player vs AI",
                "Two Player"
        };

        String selected = (String) JOptionPane.showInputDialog(
                this,
                "Choose your game mode:",
                "Game Mode",
                JOptionPane.QUESTION_MESSAGE,
                null,
                options,
                singlePlayer ? options[0] : options[1]
        );

        if (selected == null) {
            return;
        }

        singlePlayer = selected.equals(options[0]);

        resetGame();
    }

    private void selectDifficulty() {

        Difficulty[] difficulties = Difficulty.values();

        String[] options = new String[difficulties.length];

        for (int i = 0; i < difficulties.length; i++) {
            options[i] = difficulties[i].getDisplayName();
        }

        String selected = (String) JOptionPane.showInputDialog(
                this,
                "Choose AI difficulty:",
                "AI Difficulty",
                JOptionPane.QUESTION_MESSAGE,
                null,
                options,
                difficulty.getDisplayName()
        );

        if (selected == null) {
            return;
        }

        for (Difficulty level : difficulties) {

            if (level.getDisplayName().equals(selected)) {

                difficulty = level;

                aiPlayer = new AIPlayer(
                        GameBoard.PLAYER_TWO,
                        difficulty
                );

                break;
            }
        }

        resetGame();
    }

    private void handlePlayerMove(int col) {

        if (gameOver) {
            return;
        }

        if (singlePlayer && !playerOneTurn) {
            return;
        }

        makeMove(col);
    }

    private void makeMove(int col) {

        if (gameOver) {
            return;
        }

        int currentPlayer = playerOneTurn
                ? GameBoard.PLAYER_ONE
                : GameBoard.PLAYER_TWO;

        if (!gameBoard.dropDisc(col, currentPlayer)) {
            return;
        }

        updateBoard();

        if (gameBoard.checkWin(currentPlayer)) {

            gameOver = true;

            highlightWinningDiscs(currentPlayer);

            String winner;

            if (singlePlayer) {
                winner = currentPlayer == GameBoard.PLAYER_ONE
                        ? "You"
                        : "AI";
            } else {
                winner = currentPlayer == GameBoard.PLAYER_ONE
                        ? "Player 1"
                        : "Player 2";
            }

            statusLabel.setText(winner + " wins!");

            JOptionPane.showMessageDialog(
                    this,
                    winner + " wins!",
                    "Game Over",
                    JOptionPane.INFORMATION_MESSAGE
            );

            updateControls();
            return;
        }

        if (gameBoard.isFull()) {

            gameOver = true;

            statusLabel.setText("It's a draw!");

            JOptionPane.showMessageDialog(
                    this,
                    "The game is a draw!",
                    "Game Over",
                    JOptionPane.INFORMATION_MESSAGE
            );

            updateControls();
            return;
        }

        playerOneTurn = !playerOneTurn;

        updateStatus();
        updateControls();

        if (singlePlayer && !playerOneTurn) {
            playAIMove();
        }
    }

    private void playAIMove() {

        if (gameOver) {
            return;
        }

        setControlsEnabled(false);
        statusLabel.setText("AI is thinking...");

        SwingWorker<Integer, Void> worker =
                new SwingWorker<>() {

                    @Override
                    protected Integer doInBackground() {

                        return aiPlayer.getBestMove(gameBoard);
                    }

                    @Override
                    protected void done() {

                        try {

                            if (gameOver) {
                                return;
                            }

                            int col = get();

                            if (col == -1) {
                                gameOver = true;
                                statusLabel.setText("No valid moves!");
                                return;
                            }

                            makeMove(col);

                        } catch (Exception exception) {

                            gameOver = true;

                            JOptionPane.showMessageDialog(
                                    ConnectFourAI.this,
                                    "The AI could not make a move: "
                                            + exception.getMessage(),
                                    "AI Error",
                                    JOptionPane.ERROR_MESSAGE
                            );

                        } finally {

                            updateControls();
                        }
                    }
                };

        worker.execute();
    }

    private void updateBoard() {

        for (int row = 0; row < GameBoard.ROWS; row++) {

            for (int col = 0; col < GameBoard.COLS; col++) {

                boardCells[row][col].setValue(
                        gameBoard.getCell(row, col)
                );
            }
        }

        boardPanel.repaint();
    }

    private void updateStatus() {

        if (gameOver) {
            return;
        }

        if (singlePlayer) {

            statusLabel.setText(
                    playerOneTurn
                            ? "Your turn — Red"
                            : "AI's turn — Yellow"
            );

        } else {

            statusLabel.setText(
                    playerOneTurn
                            ? "Player 1's turn — Red"
                            : "Player 2's turn — Yellow"
            );
        }
    }

    private void updateControls() {

        boolean enabled = !gameOver
                && !(singlePlayer && !playerOneTurn);

        setControlsEnabled(enabled);
    }

    private void setControlsEnabled(boolean enabled) {

        for (int col = 0; col < GameBoard.COLS; col++) {

            columnButtons[col].setEnabled(
                    enabled
                            && gameBoard.getValidMoves().contains(col)
            );
        }
    }

    private void highlightWinningDiscs(int player) {

        int[][] directions = {
                {0, 1},
                {1, 0},
                {1, 1},
                {-1, 1}
        };

        for (int row = 0; row < GameBoard.ROWS; row++) {

            for (int col = 0; col < GameBoard.COLS; col++) {

                if (gameBoard.getCell(row, col) != player) {
                    continue;
                }

                for (int[] direction : directions) {

                    int rowStep = direction[0];
                    int colStep = direction[1];

                    int endRow = row + 3 * rowStep;
                    int endCol = col + 3 * colStep;

                    if (endRow < 0
                            || endRow >= GameBoard.ROWS
                            || endCol < 0
                            || endCol >= GameBoard.COLS) {
                        continue;
                    }

                    boolean winningSequence = true;

                    for (int i = 1; i < 4; i++) {

                        if (gameBoard.getCell(
                                row + i * rowStep,
                                col + i * colStep
                        ) != player) {

                            winningSequence = false;
                            break;
                        }
                    }

                    if (winningSequence) {

                        for (int i = 0; i < 4; i++) {

                            boardCells[
                                    row + i * rowStep
                                    ][
                                    col + i * colStep
                                    ].setWinning(true);
                        }

                        return;
                    }
                }
            }
        }
    }

    private void resetGame() {

        gameBoard.reset();

        playerOneTurn = true;
        gameOver = false;

        for (int row = 0; row < GameBoard.ROWS; row++) {

            for (int col = 0; col < GameBoard.COLS; col++) {

                boardCells[row][col].setWinning(false);
            }
        }

        updateBoard();
        updateStatus();
        updateControls();
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            ConnectFourAI game = new ConnectFourAI();
            game.setVisible(true);

        });
    }

    private static class CellPanel extends JPanel {

        private int value = GameBoard.EMPTY;
        private boolean winning;

        public CellPanel() {

            setPreferredSize(new Dimension(65, 65));
            setBackground(new Color(30, 41, 90));
        }

        public void setValue(int value) {

            this.value = value;
            repaint();
        }

        public void setWinning(boolean winning) {

            this.winning = winning;
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {

            super.paintComponent(g);

            Graphics2D g2 = (Graphics2D) g.create();

            g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON
            );

            int diameter = Math.min(getWidth(), getHeight()) - 14;

            int x = (getWidth() - diameter) / 2;
            int y = (getHeight() - diameter) / 2;

            g2.setColor(new Color(15, 23, 55));

            g2.fillOval(x, y, diameter, diameter);

            if (value == GameBoard.PLAYER_ONE) {

                g2.setColor(new Color(255, 75, 110));

            } else if (value == GameBoard.PLAYER_TWO) {

                g2.setColor(new Color(255, 205, 75));

            } else {

                g2.setColor(new Color(225, 230, 245));
            }

            g2.fillOval(
                    x + 4,
                    y + 4,
                    diameter - 8,
                    diameter - 8
            );

            if (winning) {

                g2.setColor(new Color(100, 255, 160));
                g2.setStroke(new BasicStroke(4));

                g2.drawOval(
                        x + 2,
                        y + 2,
                        diameter - 4,
                        diameter - 4
                );
            }

            g2.dispose();
        }
    }
}