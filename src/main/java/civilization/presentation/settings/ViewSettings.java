
package civilization.presentation.settings;

import civilization.domain.map.MapInfo;
import civilization.domain.player.Civilization;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

import java.util.List;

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

        add(lblColor, 0, 3);

        add(rectCivilization, 0, 4);
        rectCivilization.setStroke(Color.BLACK);
        rectCivilization.setFill(Color.TRANSPARENT);
        rectCivilization.setHeight(200);
        rectCivilization.setWidth(200);

        add(lblTipKleur, 0, 5);
        add(btnStart, 0, 6);
    }

    private void updateMapDescription() {
        MapInfo selectedMap = cmbMap.getValue();

        if (selectedMap != null) {
            lblMapName.setText(selectedMap.getName());
            lblMapDescription.setText(selectedMap.getDescription());
        }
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
}
