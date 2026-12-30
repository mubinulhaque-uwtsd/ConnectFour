package com.mubinulhaque;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class BoardTests {
    final ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
    final PrintStream originalStream = System.out;

    // Set up a Print Stream, so that we can check what is being printed
    void setUp() {
        System.setOut(new PrintStream(outputStream));
    }

    // Restore the system back to its original state
    void restore() {
        System.setOut(originalStream);
    }

    @Test
    void createEmptyBoard() {
        setUp();

        Board board = new Board();
        board.display();

        assertEquals("""
                1 2 3 4 5 6\s
                - - - - - -\s
                - - - - - -\s
                - - - - - -\s
                - - - - - -\s
                - - - - - -\s
                - - - - - -\s
                """, outputStream.toString());

        restore();
    }
}
