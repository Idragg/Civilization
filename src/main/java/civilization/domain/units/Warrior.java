package civilization.domain.units;

public class Warrior extends Unit{
    private final static int MAX_HEALTH = 100;
    private int health;
    private int position;

    public Warrior() {
        this.health = MAX_HEALTH;
    }
}
