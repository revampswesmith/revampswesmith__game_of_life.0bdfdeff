import org.sosy_lab.sv_benchmarks.Verifier;

import java.util.Random;
public class Main {
    public static void main(String[] args) {
        testConstructor();
        testPutCell();
    }

    public static void testConstructor() {
        int xSize = Verifier.nondetInt();
        int ySize = Verifier.nondetInt();
        Verifier.assume(1 <= xSize && xSize <= 2);
        Verifier.assume(1 <= ySize && ySize <= 2); // have to bound these unfortunately
        EndlessGrid o = new EndlessGrid(xSize, ySize);
        Verifier.assume(cex_harness(o));
        EndlessGridNew n = new EndlessGridNew(xSize, ySize);
        assert(check(o, n));
    }

    public static void testPutCell() {
        EndlessGrid o = nondetEndlessGrid(1);
        SimpleCell.REVAMP_resetID(0L);
        EndlessGridNew n = nondetEndlessGridNew(1);
        Verifier.assume(check(o, n));
        long v0 = SimpleCell.REVAMP_getnextid();
        SimpleCell v1 = nondetSimpleCell(0);
        SimpleCell.REVAMP_resetID(v0);
        SimpleCell v1_prime = nondetSimpleCell(0);
        Verifier.assume(v1.equals(v1_prime));
        o.putCell(v1);
        Verifier.assume(cex_harness(o));
        n.putCell(v1_prime);
        assert(check(o, n));
    }

    public static SimpleCell nondetSimpleCell(int depth) {
        return new SimpleCell(Verifier.nondetInt(), Verifier.nondetInt(), Verifier.nondetInt());
    }
    public static Set<Long> nondetSet_Long(int depth) {
        Set<Long> r = new Set<>();
        int i = 0;
        while(i < depth) {
            if (Verifier.nondetBoolean()) {
                r.add(Verifier.nondetLong());
            }
            i++;
        }
        return r;
    }

    public static boolean cex_harness(EndlessGrid o) {
        SimpleCell.REVAMP_resetID(0L);
        EndlessGridNew n = nondetEndlessGridNew(2);
        return check(o, n);
    }
    public static boolean obj_equals(Object o1, Object o2) {
        if (o1 == null) return o2 == null;
        if (o2 == null) return o1 == null;
        return o1.equals(o2);
    }

    public static boolean eq_cell_arr(SimpleCell[][] cello, SimpleCell[][] celln) {
        if (cello == null) return celln == null;
        if (cello.length != celln.length) return false;
        if (cello == celln) return true;
        for (int i = 0; i < cello.length; i++) {
            if (cello[i].length != celln[i].length) return false;
            for (int j = 0; j < cello[i].length; j++) {
                SimpleCell c1 = celln[i][j];
                SimpleCell c2 = cello[i][j];
                if (!obj_equals(c1, c2)) return false;
            }
        }
        return true;
    }

    public static boolean check(EndlessGrid o, EndlessGridNew n) {
        if (!eq_cell_arr(o.cells, n.cells)) return false;
        int registeredCells = 0;
        for (int i = 0; i < n.cells.length; i++) {
            for (int j = 0; j < n.cells[i].length; j++) {
                if (n.cells[i][j] != null) {
                    registeredCells++;
                    if (!n.cellIds.contains(n.cells[i][j].id))
                        return false;
                }
            }
        }
        return registeredCells == n.cellIds.size();
    }

    public static EndlessGridNew nondetEndlessGridNew(int depth) {
        EndlessGrid v0 = nondetEndlessGrid(depth);
        Set<Long> v1 = nondetSet_Long(depth);
        return new EndlessGridNew(v0.cellFactory, v0.sizeX, v0.sizeY, v0.cells, v1);
    }

    public static EndlessGrid nondetEndlessGrid(int depth) {
        int v0 = Verifier.nondetInt();
        int v1 = Verifier.nondetInt();
        Verifier.assume(1 <= v0 && v0 <= 2);
        Verifier.assume(1 <= v1 && v1 <= 2); // have to bound these unfortunately

        EndlessGrid r = new EndlessGrid(v0, v1);
        int i = 0;
        while(i < depth) {
            if (Verifier.nondetBoolean()) {
                SimpleCell v2 = nondetSimpleCell(2);
                r.putCell(v2);
            }
            i++;
        }
        return r;
    }
}
