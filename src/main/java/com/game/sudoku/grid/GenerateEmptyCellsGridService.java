package com.game.sudoku.grid;

import com.game.sudoku.cell.CellEntity;

import java.util.HashMap;
import java.util.Map;

interface GenerateEmptyCellsGridService {
    default Map<Byte,CellEntity> generateEmptyCellsGrid() {
        final byte DEFAULT_EMPTY_CELL_VALUE = 0;
        final Map<Byte,CellEntity> emptyGrid = new HashMap<>(81);

        for (byte key = 0; key < 81 ; key++) {
            emptyGrid.put(key, new CellEntity(key, DEFAULT_EMPTY_CELL_VALUE));
        }

        return emptyGrid;
    }
}
