package com.game.sudoku.cell;

import com.game.sudoku.service.LocationCalculation;

public class CellEntity implements LocationCalculation {

    private final byte id;
    private byte value;

    public CellEntity(byte id,byte value) {
        this.id = id;
        this.value = value;
    }

    public byte getId() {
        return id;
    }
    public byte getValue() {
        return value;
    }
    public byte getRow() {return getRowById(id);}
    public byte getColumn() {return getColumnById(id);}
    public byte getBlock() {return getBlockById(id);}

    public void setValue(byte value) {
        this.value = value;
    }
}
