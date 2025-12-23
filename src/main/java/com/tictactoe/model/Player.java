package com.tictactoe.model;

public enum Player {
    X(1), O(-1);

    public final int value;

    Player(int value) {
        this.value = value;
    }

    public Player next() {
        return this == X ? O : X;
    }
}
