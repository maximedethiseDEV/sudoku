package com.game.sudoku.grid;

import com.game.sudoku.cell.CellEntity;

import java.util.Map;
import java.util.UUID;

public class GridEntity implements GenerateEmptyCellsGridService {
    private final UUID id;
    private final Map<Byte, CellEntity> cells;


    public GridEntity() {
        this.id = UUID.randomUUID();
        this.cells = generateEmptyCellsGrid();
    }

    public UUID getId() {
        return id;
    }

    public Map<Byte,CellEntity> getCells() {
        return cells;
    }
}
