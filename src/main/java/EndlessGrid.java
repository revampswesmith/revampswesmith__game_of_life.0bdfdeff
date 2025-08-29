import java.io.Serializable;

public class EndlessGrid {
    public SimpleCellFactory cellFactory;
    public int sizeX;
    public int sizeY;
    public SimpleCell[][] cells;


    public EndlessGrid() {}
    public EndlessGrid(int xSize, int ySize) {
        this.cellFactory = new SimpleCellFactory();
        this.sizeX = xSize;
        this.sizeY = ySize;

        cells = new SimpleCell[sizeY][sizeX];
//        cellIds = new Set<>();
    }

    public EndlessGrid(EndlessGrid other) {
        this(other.getSizeX(), other.getSizeY());
        copyCells(other);
    }

    public void VOLT_EndlessGridCons(SimpleCell[][] cells) {
        this.cells = cells;
    }

    public void createCells(int sizeX, int sizeY) {
        for (int j = 0; j < sizeY; j++) {
            for (int i = 0; i < sizeX; i++) {
                SimpleCell cell = cellFactory.create(i, j);
                putCell(cell);
            }
        }
    }

    public void copyCells(EndlessGrid other) {
        for (int j = 0; j < sizeY; j++) {
            for (int i = 0; i < sizeX; i++) {
                putCell(other.getCell(i, j));
            }
        }
    }

    public void putCell(SimpleCell cell) {
        int y = normalizeY(cell.getY());
        int x = normalizeX(cell.getX());
        SimpleCell cur = cells[y][x];
        cell.setOverseer(this);

        if (cur != null) {
            cur.setOverseer(null);
        }
        cells[y][x] = cell;
    }

    public int getSizeX() {
        return sizeX;
    }

    public int getSizeY() {
        return sizeY;
    }

    public SimpleCell getCell(int x, int y) {
        return cells[normalizeY(y)][normalizeX(x)];
    }

    int normalizeY(int y) {
        if (y < 0)
            y = 0;

        if (y >= sizeY)
            y = sizeY-1;

        return y;
    }

    int normalizeX(int x) {
        if (x < 0)
            x = 0;

        if (x >= sizeX)
            x = sizeX-1;

        return x;
    }

    @Override
    public String toString() {
        String s = sizeX + ", " + sizeY + ", ";
        for (int i = 0; i < cells.length; i++) {
            for (int j = 0; j < cells[i].length; j++) {
                s += "cells[" + i + "]" + "[" + j + "] = " + cells[i][j];
            }
        }
        return s;
    }

    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        EndlessGrid that = (EndlessGrid) o;

        if (sizeX != that.sizeX) return false;
        if (sizeY != that.sizeY) return false;

        for (int j = 0; j < getSizeY(); j++) {
            for (int i = 0; i < getSizeX(); i++) {
                SimpleCell cell = getCell(i, j);
                SimpleCell otherCell = that.getCell(i, j);

                if (!otherCell.equals(cell)) {
                    return false;
                }
            }
        }

        return true;
    }

    public int hashCode() {
        int result = sizeX;
        result = 31 * result + sizeY;

        return result;
    }

    public int describeContents() {
        return 0;
    }



}