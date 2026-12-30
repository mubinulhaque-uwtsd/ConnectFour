package com.mubinulhaque;

import java.util.Arrays;

public class Board {
    char[][] board;

    public Board() {
        board = new char[6][6];

        for (char[] chars : board) {
            Arrays.fill(chars, '-');
        }
    }
}
