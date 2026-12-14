package civilization.presentation.settings;

import civilization.business.BordManager;
import civilization.business.MapLoader;
import civilization.domain.map.MapInfo;
import civilization.domain.player.Civilization;
import civilization.presentation.main.Presenter;
import civilization.presentation.main.View;
import javafx.geometry.Side;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

import java.util.List;

public class SettingsPresenter {
    private BordManager bordManager;
    private ViewSettings view;

    public SettingsPresenter(BordManager bordManager, ViewSettings view) {
        this.bordManager = bordManager;
        this.view = view;
        bordManager.createPlayer("Bob");

        List<Civilization> data = bordManager.getAvailableCivilizations();
        view.setCivilizations(data);
        view.setMap(bordManager.getAvailableMaps());
        updateView();
        addEventHandlers();
    }

    private void updateView() {
    }

    private void addEventHandlers() {
        Rectangle rect = view.getRectCivilization();

        rect.setOnMouseClicked(event -> view.getColorMenu().show(rect, Side.BOTTOM, 0, 0));

        for (Button button : view.getColorButtons()) {
            button.setOnAction(event -> {
                Color color = (Color) button.getUserData();

                rect.setFill(color);
                bordManager.getPlayer().getRgb().setR((int) Math.round(color.getRed() * 255));
                bordManager.getPlayer().getRgb().setG((int) Math.round(color.getGreen() * 255));
                bordManager.getPlayer().getRgb().setB((int) Math.round(color.getBlue() * 255));

                view.getColorMenu().hide();
            });
        }

        view.getBtnStart().setOnAction(event -> {
            MapInfo selectedMap = view.getSelectedMap();

            if (selectedMap == null) {
                return;
            }

            bordManager.setMap(selectedMap.getMap());

            Stage stage = new Stage();
            View gameView = new View();
            Presenter presenter = new Presenter(bordManager, gameView);
            Scene scene = new Scene(gameView);
            stage.setScene(scene);
            stage.setTitle("InGame - Civilization");
            stage.show();

            ((Stage) view.getScene().getWindow()).close();
        });
    }
}