package com.game.sudoku.service;

public interface LocationCalculation {
    default byte getRowById(byte id) {
        return (byte) (id / 9);
    }

    default byte getColumnById(byte id) {
        return (byte) (id % 9);
    }

    default byte getBlockById(byte id) {
        return (byte) ((id / 9) / 3 * 3 + (id % 9) / 3);
    }

    default byte getStartRowByBlock(byte block) {
        return (byte) ((block / 3) * 3);
    }

    default byte getStartColByBlock(byte block) {
        return (byte) ((block % 3) * 3);
    }
}
