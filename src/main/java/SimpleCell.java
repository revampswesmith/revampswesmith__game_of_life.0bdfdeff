import java.util.concurrent.atomic.AtomicLong;


public class SimpleCell {
    static Long NEXT_ID = 0L;
    public Long id = NEXT_ID++;
    int x;
    int y;
    int state;
    int neighborCount;
    Object overseer;
    public static int STATE_ALIVE = 1;
    public static int STATE_DEAD = 0;


    public static void REVAMP_resetID(long nextid) {
        NEXT_ID = nextid;
    }

    public static long REVAMP_getnextid() {
        return NEXT_ID;
    }
    public SimpleCell() {}
    public SimpleCell(int x, int y, int state) {
        this.x = x;
        this.y = y;
        this.state = state;
        this.neighborCount = 0;
    }

    public SimpleCell(int x, int y, int state, long id) {
        this.x = x;
        this.y = y;
        this.state = state;
        this.neighborCount = 0;
        this.id = id;
    }

    public void setOverseer(Object overseer) {
        this.overseer = overseer;
    }

    public void reset(int state) {
        this.state = state;
        neighborCount = 0;
    }

    public Long getId() {
        return id;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getState() {
        return state;
    }

    public void setState(int newState) {
        int oldState = this.state;
        this.state = newState;
    }

    public boolean isAlive() {
        return !isDead();
    }

    public boolean isDead() {
        return state == STATE_DEAD;
    }

    public void onNeighborStateChange(int newState) {
        if (newState == STATE_DEAD) {
            decreaseNeighborCount();

        } else {
            increaseNeighborCount();
        }
    }

    void increaseNeighborCount() {
        neighborCount++;
    }

    void decreaseNeighborCount() {
        neighborCount--;
    }

    public int getNeighborCount() {
        return neighborCount;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null) return false;

        SimpleCell that = (SimpleCell) o;

        if (neighborCount != that.neighborCount) return false;
        if (state != that.state) return false;
        if (x != that.x) return false;
        if (y != that.y) return false;
        if (!id.equals(that.id)) return false;
        return true;
    }

    @Override
    public String toString() {
        return "{id = " + id + ",  x = " + x + ", y = " + y + ", state = " + state + "}";
    }

    @Override
    public int hashCode() {
        int result = x;
        result = 31 * result + y;
        result = 31 * result + state;
        result = 31 * result + neighborCount;
        return result;
    }
}