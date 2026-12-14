package civilization.domain.units;

public interface IUnit {
    void move(int[][] from, int[][] to);
    void promote();
    void changeStrength(int strength);
    void pillage();
    void attack();
    void getPosition();
}
