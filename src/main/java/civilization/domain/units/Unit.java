package civilization.domain.units;

import java.util.Objects;

public class Unit {
    private final Type type;
    private int health;
    private int movementPoints;
    private int col;
    private int row;

    private Unit(UnitBuilder builder) {
        this.type = builder.type;
        this.health = builder.health;
        this.movementPoints = builder.movementPoints;
        this.col = builder.col;
        this.row = builder.row;
    }

    public static class UnitBuilder {
        private final Type type;
        private int health = 100;
        private int movementPoints = 3;
        private int col;
        private int row;

        public UnitBuilder(Type type) {
            this.type = Objects.requireNonNull(type);
        }

        public UnitBuilder health(int health) {
            this.health = health;
            return this;
        }

        public UnitBuilder movementPoints(int movementPoints) {
            this.movementPoints = movementPoints;
            return this;
        }

        public UnitBuilder coordinates(int col, int row) {
            this.col = col;
            this.row = row;
            return this;
        }

        public Unit build() {
            return new Unit(this);
        }
    }

    public Type getType() {
        return type;
    }

    public int getHealth() {
        return health;
    }

    public int getMovementPoints() {
        return movementPoints;
    }

    public int getCol() {
        return col;
    }

    public int getRow() {
        return row;
    }

    public void setCoordinates(int col, int row) {
        this.col = col;
        this.row = row;
    }
}