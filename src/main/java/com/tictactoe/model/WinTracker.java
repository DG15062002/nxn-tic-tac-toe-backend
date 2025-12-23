package com.tictactoe.model;

public class WinTracker {
    int[] rows;
    int[] cols;
    int diag = 0;
    int antiDiag = 0;

    public WinTracker(int n) {
        rows = new int[n];
        cols = new int[n];
    }
}
