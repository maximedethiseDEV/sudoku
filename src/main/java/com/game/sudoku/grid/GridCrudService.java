package com.game.sudoku.grid;

import com.game.sudoku.game.LevelPossibility;

import java.util.UUID;

public class GridCrudService implements ReadyToPlayGridService{
    public GridEntity findById(UUID id) {
        return null;
    }
    public String create(LevelPossibility level) {
        String message = "Grid created successfully";
        try {
            readyToPlayGrid(new GridEntity(), level);
        }
        catch (Exception e) {
            //message = e.getMessage();
            message = "Error creating grid";
        }
        return message;
    }
    public void deleteById(UUID id) {}
    public GridDto update(GridEntity cell) {
        return null;
    }
}
