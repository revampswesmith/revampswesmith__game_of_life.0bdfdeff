public class SimpleCellFactory {

    public SimpleCell create(int x, int y) {
        return new SimpleCell(x, y, SimpleCell.STATE_DEAD);
    }

    public int[] flatten(SimpleCell cell) {
        int[] flattened = new int[4];
        flattened[0] = cell.x;
        flattened[1] = cell.y;
        flattened[2] = cell.state;
        flattened[3] = cell.neighborCount;
        return flattened;
    }

    public SimpleCell inflate(int[] flattened) {
        SimpleCell cell = new SimpleCell(
                flattened[0],
                flattened[1],
                flattened[2]
        );

        cell.neighborCount = flattened[3];

        return cell;
    }
}