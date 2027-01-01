package com.mubinulhaque;

public class Player {
    private final String name;
    private final char counter; // Piece that is displayed on the board

    public Player (String newName) {
        name = newName;
        counter = 'X';
    }

    public Player (String newName, char newCounter) {
        name = newName;
        counter = newCounter;
    }

    public String getName() {
        return name;
    }

    public char getCounter() {
        return counter;
    }
}
