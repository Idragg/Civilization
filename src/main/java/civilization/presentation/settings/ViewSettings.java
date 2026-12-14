package civilization.presentation.settings;

import civilization.domain.map.MapInfo;
import civilization.domain.player.Civilization;

import civilization.domain.player.Player;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.GridPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

import java.util.ArrayList;
import java.util.List;
import java.util.Observable;

public class ViewSettings extends GridPane {
    private Label lblTitel;
    private Label lblCivilization;
    private ComboBox<Civilization> cmbCivilization;

    private Label lblMapName;
    private Label lblMapDescription;
    private ComboBox<MapInfo> cmbMap;

    private Label lblColor;
    private Label lblTipKleur;
    private Rectangle rectCivilization;
    private Button btnStart;
    private final ContextMenu colorMenu = new ContextMenu();
    private final List<Button> colorButtons = new ArrayList<>();


    public ViewSettings() {
        initializeNodes();
        layoutNodes();
    }

    private void initializeNodes() {
        lblTitel = new Label("Selection Menu Civ");

        lblCivilization = new Label("Civilization");
        cmbCivilization = new ComboBox<>();

        lblMapName = new Label("No Map Selected");
        lblMapDescription = new Label("Select a map to see its description.");
        cmbMap = new ComboBox<>();

        lblColor = new Label("Color");
        rectCivilization = new Rectangle();
        lblTipKleur = new Label("Click on the rectangle to select color");

        btnStart = new Button("Start Game");

        cmbMap.setMaxWidth(Double.MAX_VALUE);

        cmbMap.setOnAction(event -> updateMapDescription());
    }

    private void updateMapDescription() {
        MapInfo selectedMap = cmbMap.getValue();

        this.setVgap(10);
        this.setHgap(10);
        if (selectedMap != null) {
            lblMapName.setText(selectedMap.getName());
            lblMapDescription.setText(selectedMap.getDescription());
        }
    }

    private void layoutNodes() {
        setPadding(new Insets(20));
        setHgap(15);
        setVgap(10);

        add(lblTitel, 0, 0, 2, 1);
        lblTitel.setMaxWidth(Double.MAX_VALUE);
        lblTitel.setAlignment(Pos.CENTER);

        add(lblCivilization, 0, 1);
        add(cmbCivilization, 0, 2);

        add(new Label("Choose Map"), 1, 1);
        add(cmbMap, 1, 2);

        add(lblMapName, 1, 3);
        add(lblMapDescription, 1, 4);

        lblMapDescription.setWrapText(true);
        lblMapDescription.setMaxWidth(300);

        this.add(lblColor, 0, 3);
        initializeColorPalette();
        this.add(rectCivilization, 0, 6);
        rectCivilization.setStroke(Color.BLACK);
        rectCivilization.setFill(Color.TRANSPARENT);
        rectCivilization.setHeight(200);
        rectCivilization.setWidth(200);

        this.add(lblTipKleur, 0, 7);
        this.add(btnStart, 0, 8);

        this.setVgap(10);
        this.setHgap(10);
    }

    private void initializeColorPalette() {
        Color[] colors = {
                Color.RED, Color.ORANGE, Color.YELLOW, Color.GREEN, Color.LIME, Color.CYAN,
                Color.BLUE, Color.DARKBLUE, Color.PURPLE, Color.MAGENTA, Color.PINK, Color.WHITE,
                Color.BLACK, Color.GRAY, Color.BROWN, Color.DARKGREEN, Color.TEAL, Color.GOLD
        };

        GridPane palette = new GridPane();
        palette.setHgap(5);
        palette.setVgap(5);
        palette.setPadding(new Insets(8));

        for (int i = 0; i < colors.length; i++) {
            Color color = colors[i];
            Button colorButton = new Button();

            colorButton.setMinSize(30, 30);
            colorButton.setPrefSize(30, 30);
            colorButton.setBackground(new Background(
                    new BackgroundFill(color, CornerRadii.EMPTY, Insets.EMPTY)
            ));
            colorButton.setStyle("-fx-border-color: black;");
            colorButton.setUserData(color);

            colorButtons.add(colorButton);
            palette.add(colorButton, i % 6, i / 6);
        }

        colorMenu.getItems().add(new CustomMenuItem(palette, false));
    }

    public void setCivilizations(List<Civilization> civilizations) {
        cmbCivilization.getItems().clear();
        cmbCivilization.getItems().addAll(civilizations);
        cmbCivilization.getSelectionModel().selectFirst();
    }

    public void setMap(List<MapInfo> mapInfo) {
        cmbMap.getItems().clear();
        cmbMap.getItems().addAll(mapInfo);
        cmbMap.getSelectionModel().selectFirst();
    }

    ComboBox<Civilization> getCmbCivilization() {
        return cmbCivilization;
    }

    ComboBox<MapInfo> getCmbMap() {
        return cmbMap;
    }

    MapInfo getSelectedMap() {
        return cmbMap.getValue();
    }

    Label getLblCivilization() {
        return lblCivilization;
    }

    Label getLblColor() {
        return lblColor;
    }

    Rectangle getRectCivilization() {
        return rectCivilization;
    }

    Button getBtnStart() {
        return btnStart;
    }

    public ContextMenu getColorMenu() {
        return colorMenu;
    }

    public List<Button> getColorButtons() {
        return colorButtons;
    }
}
