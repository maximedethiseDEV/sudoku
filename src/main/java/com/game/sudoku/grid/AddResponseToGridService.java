package com.game.sudoku.grid;

public interface AddResponseToGridService {
    default void addResponseToGrid(GridEntity grid, GridDto gridResponse) {
        if (!gridResponse.id.equals(grid.getId())) {
            throw new IllegalArgumentException("Incohérence d'ID de grille");
        }

        if (gridResponse.cells == null || gridResponse.cells.isEmpty()) {
            throw new IllegalArgumentException("Grille de réponse vide");
        }

        grid.getCells().forEach((cellId, cellEntity) -> {
            if (gridResponse.cells.containsKey(cellId)) {
                cellEntity.setValue(gridResponse.cells.get(cellId).getValue());
            }
        });
    }
}
