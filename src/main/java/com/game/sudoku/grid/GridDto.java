package com.game.sudoku.grid;

import com.game.sudoku.cell.CellEntity;

import java.util.Map;
import java.util.UUID;

public class GridDto {
    public UUID id;
    public Map<Byte, CellEntity> cells;
}