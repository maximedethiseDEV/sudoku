package com.game.sudoku.grid;

import com.game.sudoku.cell.CellEntity;
import com.game.sudoku.service.LocationCalculation;

import java.util.HashSet;
import java.util.Set;

interface CheckGridValidityService extends LocationCalculation {

    default boolean isValid(GridEntity grid) {
        return isComplete(grid) &&
                allRowsValid(grid) &&
                allColumnsValid(grid) &&
                allBlocksValid(grid);
    }

    private boolean isComplete(GridEntity grid) {
        for (CellEntity cell : grid.getCells().values()) {
            if (cell.getValue() == 0) {
                return false;
            }
        }
        return true;
    }

    private boolean allRowsValid(GridEntity grid) {
        for (byte row = 0; row < 9; row++) {
            if (!isRowValid(grid, row)) return false;
        }
        return true;
    }

    private boolean allColumnsValid(GridEntity grid) {
        for (byte col = 0; col < 9; col++) {
            if (!isColumnValid(grid, col)) return false;
        }
        return true;
    }

    private boolean allBlocksValid(GridEntity grid) {
        for (byte block = 0; block < 9; block++) {
            if (!isBlockValid(grid, block)) return false;
        }
        return true;
    }

    private boolean isRowValid(GridEntity grid, byte row) {
        Set<Byte> seen = new HashSet<>();
        for (CellEntity cell : grid.getCells().values()) {
            if (getRowById(cell.getId()) == row) {
                if (cell.getValue() == 0 || !seen.add(cell.getValue())) return false;
            }
        }
        return true;
    }

    private boolean isColumnValid(GridEntity grid, byte col) {
        Set<Byte> seen = new HashSet<>();
        for (CellEntity cell : grid.getCells().values()) {
            if (getColumnById(cell.getId()) == col) {
                if (cell.getValue() == 0 || !seen.add(cell.getValue())) return false;
            }
        }
        return true;
    }

    private boolean isBlockValid(GridEntity grid, byte block) {
        Set<Byte> seen = new HashSet<>();
        for (CellEntity cell : grid.getCells().values()) {
            if (getBlockById(cell.getId()) == block) {
                if (cell.getValue() == 0 || !seen.add(cell.getValue())) return false;
            }
        }
        return true;
    }
}
