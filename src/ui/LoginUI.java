package ui;

import dao.EtudiantDAO;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import model.Etudiant;

public class LoginUI extends Application {

    @Override
    public void start(Stage stage) {

        Label titre = new Label("EduShare - Connexion");
        titre.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");

        TextField email = new TextField();
        email.setPromptText("Email");

        PasswordField password = new PasswordField();
        password.setPromptText("Mot de passe");

        Button connexionBtn = new Button("Se connecter");
        connexionBtn.setStyle(
                "-fx-background-color: #0B3D91;" +
                "-fx-text-fill: white;" +
                "-fx-font-weight: bold;"
        );

        Label message = new Label();

        connexionBtn.setOnAction(e -> {

            Etudiant etudiant =
                    EtudiantDAO.connexion(
                            email.getText(),
                            password.getText()
                    );

            if (etudiant != null) {
            	DashboardUI dashboard = new DashboardUI();
            	dashboard.show();

            	stage.close();
            } else {
                message.setText("Email ou mot de passe incorrect");
            }
        });

        VBox root = new VBox(10);
        root.setPadding(new Insets(20));
        root.setStyle("-fx-alignment: center;");

        root.getChildren().addAll(
                titre,
                email,
                password,
                connexionBtn,
                message
        );

        Scene scene = new Scene(root, 350, 300);

        stage.setScene(scene);
        stage.setTitle("EduShare");
        stage.show();
    }
}