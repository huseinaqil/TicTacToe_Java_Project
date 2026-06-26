package tictictic;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;


public class GameLogic {
	 
    private char[] board;
    private Random random;
 
    public GameLogic() {
        board = new char[9];
        random = new Random();
        resetBoard();
    }
 
    public void resetBoard() {
        for (int i = 0; i < board.length; i++) {
            board[i] = ' ';
        }
    }
 
    /**
     * Places a symbol on the board if the index is valid and the cell is empty.
     * Returns true if the move was successful, false otherwise.
     */
    public boolean makeMove(int index, char symbol) {
        if (index < 0 || index >= 9) {
            return false;
        }
        if (board[index] != ' ') {
            return false;
        }
        board[index] = symbol;
        return true;
    }
 
    /**
     * Checks all 8 winning patterns (3 rows, 3 columns, 2 diagonals).
     */
    public boolean checkWinner(char symbol) {
        int[][] patterns = {
                {0, 1, 2}, {3, 4, 5}, {6, 7, 8},
                {0, 3, 6}, {1, 4, 7}, {2, 5, 8},
                {0, 4, 8}, {2, 4, 6}
        };
 
        for (int[] pattern : patterns) {
            int a = pattern[0];
            int b = pattern[1];
            int c = pattern[2];
            if (board[a] == symbol && board[b] == symbol && board[c] == symbol) {
                return true;
            }
        }
        return false;
    }
 
    /**
     * The game is a draw if every cell is filled (and no winner — checked separately).
     */
    public boolean isDraw() {
        for (char c : board) {
            if (c == ' ') {
                return false;
            }
        }
        return true;
    }
 
    /**
     * Computer picks a random empty cell. Returns -1 if the board is full.
     */
    public int computerMove() {
        List<Integer> emptyCells = new ArrayList<>();
        for (int i = 0; i < board.length; i++) {
            if (board[i] == ' ') {
                emptyCells.add(i);
            }
        }
        if (emptyCells.isEmpty()) {
            return -1;
        }
        int randomPick = random.nextInt(emptyCells.size());
        return emptyCells.get(randomPick);
    }
 
    public char[] getBoard() {
        return board;
    }
}

