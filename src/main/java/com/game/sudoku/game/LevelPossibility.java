package com.game.sudoku.game;

public enum LevelPossibility {
    LOW(25,35),
    MEDIUM(36,50),
    HIGH(51,65);

    private final int cellsToRemoveMin;
    private final int cellsToRemoveMax;

    LevelPossibility(int cellsToRemove, int cellsToRemoveMax) {
        this.cellsToRemoveMin = cellsToRemove;
        this.cellsToRemoveMax = cellsToRemoveMax;
    }

    public int getCellsToRemoveMin() {
        return cellsToRemoveMin;
    }
    public int getCellsToRemoveMax() {return cellsToRemoveMax;}
}