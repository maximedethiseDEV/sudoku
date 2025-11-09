package com.game.sudoku.grid;

import com.game.sudoku.cell.CellEntity;
import com.game.sudoku.cell.SetRandomCellValueService;
import com.game.sudoku.game.LevelPossibility;

import java.util.*;
import java.util.concurrent.ThreadLocalRandom;

interface ReadyToPlayGridService extends SetRandomCellValueService {

    default void readyToPlayGrid(GridEntity grid, LevelPossibility level) {
        deleteRandomValueInGrid(setRandomValueInGrid(grid), level);
    }

    private GridEntity setRandomValueInGrid(GridEntity grid) {
        for ( CellEntity cell: grid.getCells().values()) {
            cell.setValue(setRandomCellValue());
        }
        return grid;
    }

    private GridEntity deleteRandomValueInGrid(GridEntity grid, LevelPossibility level) {
        byte removed = 0, cursor = 0;
        Random random = new Random();
        Map<Byte, CellEntity> cells = grid.getCells();

        List<Byte> indices = new ArrayList<>(cells.keySet());

        byte toRemove = (byte) ThreadLocalRandom.current().nextInt(level.getCellsToRemoveMin(), level.getCellsToRemoveMax());

        Collections.shuffle(indices, random);

        while (removed < toRemove && cursor < indices.size()) {
            byte index = indices.get(cursor++);
            CellEntity cell = cells.get(index);
            if (cell.getValue() != 0) {
                cell.setValue((byte) 0);
                removed++;
            }
        }

        return grid;
    }
}
