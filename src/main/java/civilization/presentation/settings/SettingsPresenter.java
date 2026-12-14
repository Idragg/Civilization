package civilization.presentation.settings;

import civilization.business.BordManager;
import civilization.business.MapLoader;
import civilization.domain.map.MapInfo;
import civilization.domain.player.Civilization;
import civilization.presentation.main.Presenter;
import civilization.presentation.main.View;
import javafx.scene.Scene;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

import java.util.List;
import java.util.Random;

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
        view.getRectCivilization().setOnMouseClicked(event -> {
            Random rand = new Random();
            int r = rand.nextInt(256);
            int g = rand.nextInt(256);
            int b = rand.nextInt(256);
            view.getRectCivilization().setFill(Color.rgb(r, g, b));
            bordManager.getPlayer().getRgb().setR(r);
            bordManager.getPlayer().getRgb().setG(g);
            bordManager.getPlayer().getRgb().setB(b);
        });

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
