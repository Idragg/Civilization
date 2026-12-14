package civilization.domain.units;

public class Archer extends Unit {
    private final static int MAX_HEALTH = 100;
    private int health;
    private int position;

    public Archer(int position) {
        this.position = position;
        this.health = MAX_HEALTH;
    }
}
