package com.game.sudoku.grid;

import com.game.sudoku.cell.CellDto;
import com.game.sudoku.cell.SetRandomCellValueService;
import com.game.sudoku.game.LevelPossibility;
import com.game.sudoku.service.LocationCalculation;

import java.util.*;
import java.util.stream.Collectors;

public class GridService implements SetRandomCellValueService, LocationCalculation, ReadyToPlayGridService {

    public GridEntity create(LevelPossibility level) {
        GridEntity grid = new GridEntity();
        readyToPlayGrid(grid,level);
        return grid;
    }

    public List<CellDto> getAllCells(GridEntity grid) {
        return grid.getCells().values().stream()
                .map(cell -> {
                    CellDto dto = new CellDto();
                    dto.id = cell.getId();
                    dto.value = cell.getValue();
                    return dto;
                })
                .collect(Collectors.toList());
    }

    public byte[] getAllCellInBlockById(byte id) {
        return getAllCellInBlockByBlock(getBlockById(id));
    }

    private byte[] getAllCellInBlockByBlock(byte block) {
        byte[] ids = new byte[9];
        byte index = 0;
        byte startRow = getStartRowByBlock(block);
        byte startCol = getStartColByBlock(block);

        for (byte row = startRow; row < startRow + 3; row++) {
            for (byte column = startCol; column < startCol + 3; column++) {
                ids[index++] = (byte) (row * 9 + column);
            }
        }

        return ids;
    }
}
