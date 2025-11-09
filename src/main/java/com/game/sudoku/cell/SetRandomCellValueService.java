package com.game.sudoku.cell;

import java.util.Random;

public interface SetRandomCellValueService {

    default byte setRandomCellValue () {
        Random random = new Random();
        return (byte) (random.nextInt(9) + 1);
    }
}
