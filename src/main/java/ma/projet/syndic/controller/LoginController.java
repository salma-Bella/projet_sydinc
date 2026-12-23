package ma.projet.syndic.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.Region;
import javafx.stage.Stage;
import ma.projet.syndic.service.AuthService;

import java.io.IOException;
import java.sql.SQLException;

public class LoginController {

    @FXML private TextField txtIdentifiant;
    @FXML private PasswordField txtMotDePasse;
    @FXML private Label lblErreur;

    private final AuthService authService = new AuthService();

    @FXML
    private void handleLogin() {
        String identifiant = txtIdentifiant.getText().trim();
        String motDePasse = txtMotDePasse.getText();

        if (identifiant.isEmpty() || motDePasse.isEmpty()) {
            lblErreur.setText("Identifiant et mot de passe sont obligatoires.");
            lblErreur.setVisible(true);
            return;
        }

        try {
            if (authService.authentifier(identifiant, motDePasse)) {
                lblErreur.setText("Connexion réussie !");
                lblErreur.setStyle("-fx-text-fill: green;");

                // Charger la vue du dashboard
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/dashboard.fxml"));
                Region dashboardRoot = loader.load();

                // Remplacer la scène
                Stage stage = (Stage) txtIdentifiant.getScene().getWindow();
                Scene scene = new Scene(dashboardRoot);
                scene.getStylesheets().add(getClass().getResource("/style.css").toExternalForm());
                stage.setScene(scene);
                stage.setTitle("Gestionnaire de Syndic - Dashboard");
            } else {
                lblErreur.setText("Identifiant ou mot de passe incorrect.");
                lblErreur.setVisible(true);
            }
        } catch (SQLException e) {
            lblErreur.setText("Erreur de connexion à la base de données.");
            lblErreur.setVisible(true);
        } catch (IOException e) {
            lblErreur.setText("Erreur de chargement de l'interface.");
            lblErreur.setVisible(true);
        }
    }
}