package com.tictactoe.model;

import java.util.UUID;

public class Game {

    private final String gameId;
    private final int size;
    private final char[][] board;
    private Player currentPlayer;
    private GameStatus status;
    private Player winner;
    private final WinTracker tracker;
    private int moves;

    public Game(int n) {
        this.gameId = UUID.randomUUID().toString();
        this.size = n;
        this.board = new char[n][n];
        this.currentPlayer = Player.X;
        this.status = GameStatus.IN_PROGRESS;
        this.tracker = new WinTracker(n);
    }

    public synchronized void playMove(int r, int c) {
        if (status != GameStatus.IN_PROGRESS || board[r][c] != '\0') {
            throw new RuntimeException("Invalid Move");
        }

        board[r][c] = currentPlayer.name().charAt(0);
        int val = currentPlayer.value;

        tracker.rows[r] += val;
        tracker.cols[c] += val;
        if (r == c) tracker.diag += val;
        if (r + c == size - 1) tracker.antiDiag += val;

        moves++;

        if (Math.abs(tracker.rows[r]) == size ||
            Math.abs(tracker.cols[c]) == size ||
            Math.abs(tracker.diag) == size ||
            Math.abs(tracker.antiDiag) == size) {
            status = GameStatus.WON;
            winner = currentPlayer;
            return;
        }

        if (moves == size * size) {
            status = GameStatus.DRAW;
            return;
        }

        currentPlayer = currentPlayer.next();
    }

    /* ===== GETTERS (REQUIRED) ===== */

    public String getGameId() {
        return gameId;
    }

    public int getSize() {
        return size;
    }

    public char[][] getBoard() {
        return board;
    }

    public Player getCurrentPlayer() {
        return currentPlayer;
    }

    public GameStatus getStatus() {
        return status;
    }

    public Player getWinner() {
        return winner;
    }
}
