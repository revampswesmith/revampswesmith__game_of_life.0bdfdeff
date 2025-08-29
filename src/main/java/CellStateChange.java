

public class CellStateChange {
    public int x;
    public int y;
    public int stateSnapshot;
    public SimpleCell cell;


    public CellStateChange(SimpleCell cell) {
        this.cell = cell;
        x = cell.getX();
        y = cell.getY();
        stateSnapshot = cell.getState();
    }

    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        CellStateChange that = (CellStateChange) o;

        if (stateSnapshot != that.stateSnapshot) return false;
        if (x != that.x) return false;
        if (y != that.y) return false;

        return true;
    }

    public int hashCode() {
        int result = x;
        result = 31 * result + y;
        result = 31 * result + stateSnapshot;
        return result;
    }
}