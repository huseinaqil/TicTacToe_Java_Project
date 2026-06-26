package tictictic;

import java.awt.*;

import javax.swing.*;


public class GameFrame extends JFrame {
	 
    private Player currentPlayer;
    private PlayerService playerService;
    private GameLogic gameLogic;
    private JButton[] buttons;
    private JLabel lblStatus;
    private boolean gameOver;
 
    public GameFrame(Player player) {
        this.currentPlayer = player;
        this.playerService = new PlayerService();
        this.gameLogic = new GameLogic();
        this.gameOver = false;
 
        setTitle("Tic-Tac-Toe Game - " + player.getUsername());
        setSize(400, 480);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        setLayout(new BorderLayout());
 
        lblStatus = new JLabel("Your turn (X)", SwingConstants.CENTER);
        lblStatus.setFont(new Font("Arial", Font.BOLD, 16));
        lblStatus.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        add(lblStatus, BorderLayout.NORTH);
 
        JPanel boardPanel = new JPanel(new GridLayout(3, 3, 5, 5));
        boardPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
 
        // buttons[0] until buttons[8] represent the board cells
        buttons = new JButton[9];
        for (int i = 0; i < buttons.length; i++) {
            buttons[i] = new JButton("");
            buttons[i].setFont(new Font("Arial", Font.BOLD, 32));
            final int index = i;
            buttons[i].addActionListener(e -> handlePlayerMove(index));
            boardPanel.add(buttons[i]);
        }
        add(boardPanel, BorderLayout.CENTER);
 
        JButton btnBack = new JButton("Back to Main Menu");
        btnBack.addActionListener(e -> {
            MainMenuFrame menuFrame = new MainMenuFrame(currentPlayer);
            menuFrame.setVisible(true);
            this.dispose();
        });
        add(btnBack, BorderLayout.SOUTH);
    }
 
    private void handlePlayerMove(int index) {
        if (gameOver) {
            return;
        }
 
        // 1. Player move
        boolean moved = gameLogic.makeMove(index, 'X');
        if (!moved) {
            // Cell already occupied, ignore the click
            return;
        }
        buttons[index].setText("X");
        buttons[index].setEnabled(false);
 
        if (gameLogic.checkWinner('X')) {
            lblStatus.setText("You win!");
            finishGame("WIN");
            return;
        }
 
        if (gameLogic.isDraw()) {
            lblStatus.setText("It's a draw!");
            finishGame("DRAW");
            return;
        }
 
        // 2. Computer move
        int computerIndex = gameLogic.computerMove();
        if (computerIndex != -1) {
            gameLogic.makeMove(computerIndex, 'O');
            buttons[computerIndex].setText("O");
            buttons[computerIndex].setEnabled(false);
        }
 
        if (gameLogic.checkWinner('O')) {
            lblStatus.setText("You lose!");
            finishGame("LOSE");
            return;
        }
 
        if (gameLogic.isDraw()) {
            lblStatus.setText("It's a draw!");
            finishGame("DRAW");
            return;
        }
 
        lblStatus.setText("Your turn (X)");
    }
 
    private void finishGame(String result) {
        gameOver = true;
        for (JButton button : buttons) {
            button.setEnabled(false);
        }
 
        playerService.updateStatistics(currentPlayer, result);
        JOptionPane.showMessageDialog(this, "Game result: " + result);
 
        MainMenuFrame menuFrame = new MainMenuFrame(currentPlayer);
        menuFrame.setVisible(true);
        this.dispose();
    }
}
