package civilization.business;


import civilization.domain.map.Map;
import civilization.domain.map.MapInfo;
import civilization.domain.map.Tile;
import civilization.domain.player.City;
import civilization.domain.player.Civilization;
import civilization.domain.player.Player;
import civilization.domain.units.Type;
import civilization.domain.units.Unit;

import java.util.Arrays;
import java.util.List;

public class BordManager {
    private Map map;
    private Player player;
    private List<Civilization> civilizations;
    private List<MapInfo> availableMaps;

    public BordManager() {
        this(new MapLoader().loadMaps());
    }

    public BordManager(List<MapInfo> maps) {
        this.availableMaps = maps;
        this.map = maps.get(0).getMap();

        this.civilizations = Arrays.asList(
                new Civilization("Rome", "Trajan"),
                new Civilization("The Netherlands", "Wilhelmina")
        );

        placeTestSettler();
//        placeAllUnits();
    }

    private void placeTestSettler() {
        int col = 0;
        int row = 0;

        Unit settler = new Unit.UnitBuilder(Type.SETTLER)
                .coordinates(col, row)
                .build();

        map.getTile(col, row).setUnit(settler);
    }

    private void placeAllUnits() {
        Type[] types = Type.values();

        if (types.length > map.getWidth() * map.getHeight()) {
            throw new IllegalStateException(
                    "De map heeft te weinig tegels voor alle units."
            );
        }

        for (int i = 0; i < types.length; i++) {
            int col = i % map.getWidth();
            int row = i / map.getWidth();

            Unit unit = new Unit.UnitBuilder(types[i])
                    .coordinates(col, row)
                    .build();

            map.getTile(col, row).setUnit(unit);
        }
    }

    public void settleCity(int col, int row) {
        Tile tile = map.getTile(col, row);

        // Check of er een unit op de tegel staat en of er nog geen stad is
        if (tile.getUnit() != null && !tile.hasCity()) {
            // Maak een nieuwe stad aan met de huidige speler als eigenaar
            // We gebruiken de naam van de leider voor de stad (bijv. "Trajan's City")
            // TODO: de naam van city aanpassen naar echte historische naam
            String cityName = player.getName() + " Grad";
            City newCity = new City(cityName, this.player, col, row);

            tile.setCity(newCity);

            // De unit (Settler) verdwijnt zodra de stad is gebouwd
            tile.removeUnit();
            System.out.println("Stad gesticht: " + cityName + " op " + col + "," + row);
        }
    }

    public List<MapInfo> getAvailableMaps() {
        return availableMaps;
    }

    public void setMap(Map map) {
        this.map = map;
    }

    /// getters en setters

    public Map getMap() {
        return map;
    }

    public List<Civilization> getAvailableCivilizations() {
        return civilizations;
    }

    public void createPlayer(String name) {
        this.player = new Player(name);
    }

    public Player getPlayer() {
        return player;
    }
}
