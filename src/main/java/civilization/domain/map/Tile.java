package civilization.domain.map;

import civilization.business.BordManager;
import civilization.domain.player.City;
import civilization.domain.player.Civilization;
import civilization.domain.units.Unit;
import civilization.domain.units.Warrior;

public class Tile {
    private TerrainType terrainType;
    private Civilization civilization;
    private BordManager bordManager;
    private City city;
    private int row;
    private int col;
    private boolean occupied;
    private Unit unit;

    public Tile(TerrainType terrainType, int row, int col) {
        this.terrainType = terrainType;
        this.civilization = null;
        this.row = row;
        this.col = col;
    }

    public void setCivilization(Civilization civilization) {
        this.civilization = civilization;
    }

    public void setUnit(Unit unit) {
        this.unit = unit;
    }

    public void removeUnit() {
        this.unit = null;
    }

    public TerrainType getTerrainType() {
        return terrainType;
    }

    public Civilization getCivilization() {
        return civilization;
    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }

    public boolean getOccupied() {
        return occupied;
    }

    public void setUnit(Warrior warrior) {
        this.unit = warrior;
        this.occupied = true;
    }

    public Unit getUnit() {
        return unit;
    }

    public void setCity(City city) {
        this.city = city;
    }

    public City getCity() {
        return city;
    }

    public boolean hasCity() {
        return this.city != null;
    }
}
