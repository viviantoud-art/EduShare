package ui;

import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class DashboardUI {

    public void show() {

        Stage stage = new Stage();

        Label titre = new Label("Bienvenue dans EduShare");
        titre.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        VBox root = new VBox(titre);
        root.setStyle("-fx-alignment: center; -fx-padding: 30;");

        Scene scene = new Scene(root, 400, 300);

        stage.setScene(scene);
        stage.setTitle("Dashboard");
        stage.show();
    }
}