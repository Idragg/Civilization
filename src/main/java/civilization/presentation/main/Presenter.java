package civilization.presentation.main;

import civilization.business.BordManager;
import civilization.domain.map.Map;
import civilization.domain.map.TerrainType;
import civilization.domain.map.Tile;
import civilization.domain.player.City;
import civilization.domain.player.Player;
import civilization.domain.units.Unit;
import civilization.presentation.TileView;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;
import javafx.scene.paint.Paint;

public class Presenter {
    private BordManager bordManager;
    private View view;
    private Tile selectedTile;

    public Presenter(BordManager bordManager, View view) {
        this.bordManager = bordManager;
        this.view = view;
        renderMap();
        addEventHandlers();

    }

    public void addEventHandlers() {
        Map map = bordManager.getMap();

        for (int col = 0; col < map.getWidth(); col++) {
            for (int row = 0; row < map.getHeight(); row++) {
                // Haal de TileView op uit de View (deze moet in de tileArray zitten)
                TileView tileView = view.getTileView(col, row);

                if (tileView != null) {
                    final int finalCol = col;
                    final int finalRow = row;

                    tileView.setOnMouseClicked(event -> {
                        handleTileClick(finalCol, finalRow);
                    });
                }
            }
        }
    }

    public void handleTileClick(int col, int row) {
        Tile clickedTile = bordManager.getMap().getTile(col, row);

        if (selectedTile != null && selectedTile == clickedTile) {
            if (selectedTile.getUnit() != null) {
                bordManager.settleCity(col, row);
                selectedTile = null;
                renderMap();
                addEventHandlers();
            }
            return;
        }

        if (selectedTile == null) {
            // STAP 1: select the unit you want to move
            if (clickedTile.getUnit() != null) {
                selectedTile = clickedTile;
                System.out.println("Unit geselecteerd op " + col + "," + row);
            }
        } else {
            Unit unit = selectedTile.getUnit();
            if (unit != null) {
                int distance = calculateDistance(selectedTile, clickedTile);

                if (distance <= unit.getMovementPoints()) {
                    moveUnit(selectedTile, clickedTile);
                } else {
                    handleMovementToBig();
                }

                selectedTile = null; // unselects tile
                renderMap(); // draws map after change
                addEventHandlers();
            }
        }
    }

    private int calculateDistance(Tile a, Tile b) {
        int col1 = a.getCol();
        int row1 = a.getRow();
        int col2 = b.getCol();
        int row2 = b.getRow();

        // De standaard Pointy-Top Axiale formule (zonder gedraaide assen)
        int q1 = col1 - (row1 - (row1 % 2)) / 2;
        int r1 = row1;

        int q2 = col2 - (row2 - (row2 % 2)) / 2;
        int r2 = row2;

        return (Math.abs(q1 - q2)
                + Math.abs(q1 + r1 - q2 - r2)
                + Math.abs(r1 - r2)) / 2;
    }

    private void handleMovementToBig() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Movement to big");
        alert.setHeaderText("Movement to big");
        alert.setContentText("Movement to big");
        alert.getButtonTypes().setAll(ButtonType.OK);
        alert.showAndWait();

    }

    private void moveUnit(Tile from, Tile to) {
        // 1. Haal de unit op
        Unit unit = from.getUnit();


        if (unit != null && to.getUnit() == null) {
            to.setUnit(unit);
            from.removeUnit();
            unit.setCoordinates(to.getCol(), to.getRow());
        }
    }

    // makes the map and places a unit on the board
    private void renderMap() {
        view.clear();
        Map map = bordManager.getMap();
        Player player = bordManager.getPlayer();

        for (int col = 0; col < map.getWidth(); col++) {
            for (int row = 0; row < map.getHeight(); row++) {
                Tile tile = map.getTile(col, row);
                view.addTile(col, row, getTerrainColor(tile.getTerrainType()));

                if (tile.hasCity()) {
                    City city = tile.getCity();
                    Player owner = city.getOwner();

                    // Gebruik de spelerkleur van de eigenaar van de stad
                    Color cityColor = Color.rgb(owner.getRgb().getR(),owner.getRgb().getG(), owner.getRgb().getB());

                    // Bepaal het level op basis van inwoners
                    int level = city.getAmountInhabitants();

                    // Roep de methode aan zonder Image, maar met het level (int)
                    view.addCityToTile(col, row, cityColor, city.getNameCity(), level);
                }

                if (tile.getUnit() != null) {
                    Unit unit = tile.getUnit();
                    Color playerColor = Color.rgb(player.getRgb().getR(), player.getRgb().getG(), player.getRgb().getB());
                    view.addUnitToTile(col, row, playerColor, getUnitImage(unit));
                }
            }
        }
    }

    // methode to give de hex a color
    private Paint getTerrainColor(TerrainType type) {
        return switch (type) {
            case GRASSLAND -> Color.LIGHTGREEN;
            case DESERT -> Color.MOCCASIN;
            case OCEAN -> Color.SKYBLUE;
            case MOUNTAIN -> Color.SADDLEBROWN;
            case FOREST -> Color.FORESTGREEN;
        };
    }

    private Image getUnitImage(Unit unit) {
        String name = unit.getType().name().toLowerCase();
        String fileName = Character.toUpperCase(name.charAt(0))
                + name.substring(1) + "_Civ6.png";

        var imageUrl = getClass().getResource("/unitsCiv6/" + fileName);
        if (imageUrl == null) {
            throw new IllegalStateException("Afbeelding niet gevonden: " + fileName);
        }

        return new Image(imageUrl.toExternalForm());
    }

}