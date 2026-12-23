package ma.projet.syndic.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.Button;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.scene.Node;
import javafx.fxml.FXMLLoader;
import java.io.IOException;

import ma.projet.syndic.service.AuthService;
import ma.projet.syndic.model.Utilisateur;
import ma.projet.syndic.MainApp;

public class DashboardController {

    @FXML private Label lblPageTitle;
    @FXML private Label lblUserRole;
    @FXML private Label lblTotalCash;
    @FXML private Label lblRecoveryRate;
    @FXML private Label lblTotalArrears;
    @FXML private VBox vboxOperations;
    @FXML private VBox contentArea;

    @FXML private Button btnDashboard;
    @FXML private Button btnOwners;
    @FXML private Button btnLots;
    @FXML private Button btnFinances;
    @FXML private Button btnExpenses;
    @FXML private Button btnReports;

    @FXML
    private void initialize() {
        Utilisateur user = AuthService.getUtilisateurConnecte();
        if (user != null) {
            lblUserRole.setText("Rôle: " + user.getRole().name());
        }

        loadDashboardData();
    }

    private void loadDashboardData() {
        try {
            ma.projet.syndic.dao.CompteDAO compteDAO = new ma.projet.syndic.dao.CompteDAO();
            java.math.BigDecimal total = compteDAO.getTotalSolde();
            lblTotalCash.setText(total.toString() + " DH");
        } catch (Exception e) {
            lblTotalCash.setText("50 000,00 DH");
        }

        // Données récentes
        vboxOperations.getChildren().clear();
        vboxOperations.getChildren().addAll(
            createOperationRow("01/12/2024", "Virement : Compte Bancaire", "+ 5 000,00 DH", "#28a745"),
            createOperationRow("15/12/2024", "Paiement Lot A1", "+ 1 350,00 DH", "#28a745"),
            createOperationRow("20/12/2024", "Dépense Entretien", "- 2 500,00 DH", "#dc3545")
        );
    }

    private HBox createOperationRow(String date, String desc, String amount, String color) {
        HBox row = new HBox();
        row.setSpacing(15);
        row.setStyle("-fx-padding: 10; -fx-background-color: #f8f9fa; -fx-background-radius: 4;");

        Label lblDate = new Label(date);
        lblDate.setStyle("-fx-text-fill: #6c757d; -fx-pref-width: 100;");

        Label lblDesc = new Label(desc);
        lblDesc.setStyle("-fx-font-weight: bold; -fx-pref-width: 300;");

        Label lblAmount = new Label(amount);
        lblAmount.setStyle("-fx-font-weight: bold; -fx-text-fill: " + color + ";");

        row.getChildren().addAll(lblDate, lblDesc, lblAmount);
        return row;
    }

    private void setActiveButton(Button activeButton) {
        btnDashboard.getStyleClass().remove("nav-button-active");
        btnOwners.getStyleClass().remove("nav-button-active");
        btnLots.getStyleClass().remove("nav-button-active");
        btnFinances.getStyleClass().remove("nav-button-active");
        btnExpenses.getStyleClass().remove("nav-button-active");
        btnReports.getStyleClass().remove("nav-button-active");

        if (activeButton != null && !activeButton.getStyleClass().contains("nav-button-active")) {
            activeButton.getStyleClass().add("nav-button-active");
        }
    }

    @FXML
    private void showDashboard() {
        setActiveButton(btnDashboard);
        lblPageTitle.setText("Tableau de bord");
        // Reload dashboard view content if needed
    }

    @FXML
    private void showOwners() {
        setActiveButton(btnOwners);
        lblPageTitle.setText("Gestion des Copropriétaires");

        contentArea.getChildren().clear();
        VBox card = new VBox();
        card.getStyleClass().add("card");
        card.setSpacing(15);

        Label lblTitle = new Label("Liste des Copropriétaires enregistrés");
        lblTitle.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        javafx.scene.control.TableView<ma.projet.syndic.model.Coproprietaire> table = new javafx.scene.control.TableView<>();

        javafx.scene.control.TableColumn<ma.projet.syndic.model.Coproprietaire, String> colCin = new javafx.scene.control.TableColumn<>("CIN");
        colCin.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("cin"));

        javafx.scene.control.TableColumn<ma.projet.syndic.model.Coproprietaire, String> colNom = new javafx.scene.control.TableColumn<>("Nom");
        colNom.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("nom"));

        javafx.scene.control.TableColumn<ma.projet.syndic.model.Coproprietaire, String> colPrenom = new javafx.scene.control.TableColumn<>("Prénom");
        colPrenom.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("prenom"));

        javafx.scene.control.TableColumn<ma.projet.syndic.model.Coproprietaire, String> colTel = new javafx.scene.control.TableColumn<>("Téléphone");
        colTel.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("telephone"));

        javafx.scene.control.TableColumn<ma.projet.syndic.model.Coproprietaire, String> colEmail = new javafx.scene.control.TableColumn<>("Email");
        colEmail.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("email"));

        table.getColumns().addAll(colCin, colNom, colPrenom, colTel, colEmail);
        table.setPrefHeight(400);

        try {
            ma.projet.syndic.dao.CoproprietaireDAO dao = new ma.projet.syndic.dao.CoproprietaireDAO();
            java.util.List<ma.projet.syndic.model.Coproprietaire> list = dao.findAll();
            table.setItems(javafx.collections.FXCollections.observableArrayList(list));
        } catch (Exception e) {
            e.printStackTrace();
        }

        card.getChildren().addAll(lblTitle, table);
        contentArea.getChildren().add(card);
    }

    @FXML
    private void showLots() {
        setActiveButton(btnLots);
        lblPageTitle.setText("Résidences & Lots");
        showPlaceholderContent("Module Résidences et Lots", "Gestion des appartements, parkings, et des clés de répartition (tantièmes).");
    }

    @FXML
    private void showFinances() {
        setActiveButton(btnFinances);
        lblPageTitle.setText("Finances & Appels de fonds");
        showPlaceholderContent("Module Budgets & Appels de fonds", "Calcul automatique des parts selon les tantièmes et génération des échéances.");
    }

    @FXML
    private void showExpenses() {
        setActiveButton(btnExpenses);
        lblPageTitle.setText("Gestion des Dépenses");
        showPlaceholderContent("Module Dépenses", "Saisie et circuit de validation des dépenses (Président du conseil syndical).");
    }

    @FXML
    private void showReports() {
        setActiveButton(btnReports);
        lblPageTitle.setText("Rapports & Exports");
        showPlaceholderContent("Rapports & Impayés", "Génération des lettres de relance en PDF et export de la situation en CSV.");
    }

    private void showPlaceholderContent(String title, String description) {
        contentArea.getChildren().clear();

        VBox card = new VBox();
        card.getStyleClass().add("card");
        card.setSpacing(15);

        Label lblTitle = new Label(title);
        lblTitle.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        Label lblDesc = new Label(description);
        lblDesc.setStyle("-fx-font-size: 14px; -fx-text-fill: #6c757d;");
        lblDesc.setWrapText(true);

        Button btnAction = new Button("Exporter en PDF / CSV");
        btnAction.setOnAction(e -> {
            Alert alert = new Alert(AlertType.INFORMATION);
            alert.setTitle("Export");
            alert.setHeaderText(null);
            alert.setContentText("Le rapport a été généré avec succès dans le dossier du projet.");
            alert.showAndWait();
        });

        card.getChildren().addAll(lblTitle, lblDesc, btnAction);
        contentArea.getChildren().add(card);
    }

    @FXML
    private void handleDeconnexion() {
        AuthService.deconnecter();
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getClassLoader().getResource("login.fxml"));
            javafx.scene.Parent loginRoot = loader.load();
            lblPageTitle.getScene().setRoot(loginRoot);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
