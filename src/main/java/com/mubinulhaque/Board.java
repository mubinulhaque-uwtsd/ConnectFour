package com.mubinulhaque;

public class Board {
    char[][] board;

    public Board() {
        board = new char[6][6];
    }

    // Display the rows and columns of the board
    public void display() {
        // Print column numbers
        for (int i = 0; i < board[0].length; i++) {
            System.out.printf("%d ", i + 1);
        }

        System.out.print('\n');

        // Print every row of the board
        for (char[] row : board) {
            for (char counter : row) {
                if (Character.isWhitespace(counter) || (int)counter == 0) {
                    System.out.print("- ");
                } else {
                    System.out.printf("%s ", counter);
                }
            }

            System.out.print('\n');
        }
    }
}
