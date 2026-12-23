package ma.projet.syndic;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class MainApp extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader();
        // Utiliser le ClassLoader pour charger la ressource
        java.net.URL fxmlUrl = getClass().getClassLoader().getResource("login.fxml");
        System.out.println("FXML URL: " + fxmlUrl);
        loader.setLocation(fxmlUrl);
        javafx.scene.Parent root = loader.load();
        Scene scene = new Scene(root);
        scene.getStylesheets().add(getClass().getResource("/style.css").toExternalForm());
        stage.setTitle("Gestionnaire de Syndic de Copropriété");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}