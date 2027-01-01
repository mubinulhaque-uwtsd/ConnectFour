package com.mubinulhaque;

import java.util.Scanner;

public class App {
    static Scanner stdin;

    public static Player player1;
    public static Player player2;

    static void main(String[] args) {
        // Get the players' names
        stdin = new Scanner(System.in);

        enterNames();

        // Create the board
        Board board = new Board();

        // Start the game
        do {
            // Display the board
            board.display();
            System.out.print('\n');

            // Inform players what their pieces are
            System.out.printf("%s: %s\n", player1.getName(), player1.getCounter());
            System.out.printf("%s: %s\n", player2.getName(), player2.getCounter());
        } while (false);

        // Thank the players for playing
        System.out.printf("\nThank you for playing, %s and %s!\n", player1.getName(), player2.getName());
    }

    public static void enterNames() {
        System.out.print("Player 1, please enter your name: ");
        player1 = new Player(stdin.nextLine(), 'X');

        System.out.print("Player 2, please enter your name: ");
        player2 = new Player(stdin.nextLine(), 'O');

        System.out.print('\n');
    }
}
