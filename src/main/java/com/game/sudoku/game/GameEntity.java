package com.game.sudoku.game;

import com.game.sudoku.grid.GridEntity;

import java.util.UUID;

public record GameEntity(UUID id, GridEntity grid) {}
