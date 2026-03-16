package sio.aquasio;

import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.event.Event;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import sio.aquasio.Modele.AnalysePH;
import sio.aquasio.Modele.PointPrelevement;
import sio.aquasio.Modele.Quartier;

import java.net.URL;
import java.util.ArrayList;
import java.util.ResourceBundle;

public class HelloController {

    @FXML private TableView<Quartier> tvQuartiers;
    @FXML private TableColumn<Quartier, Integer> tcIdQuartier;
    @FXML private TableColumn<Quartier, String> tcNomQuartier;

    @FXML private TableView<PointPrelevement> tvPoints;
    @FXML private TableColumn<PointPrelevement, Integer> tcIdPoint;
    @FXML private TableColumn<PointPrelevement, String> tcEmplacement;

    @FXML private TableView<AnalysePH> tvAnalyses;
    @FXML private TableColumn<AnalysePH, String> tcDate;
    @FXML private TableColumn<AnalysePH, Double> tcPH;

    @FXML private TextField txtMoyenne;
    @FXML private TextField txtEtat;
    @FXML private TextField txtNouveauPH;
    @FXML private DatePicker dpDate;

    private ArrayList<Quartier> lesQuartiers;


    public void initialize(URL url, ResourceBundle rb) {
        lesQuartiers = new ArrayList<>();
        initDatas();
        // Idéalement, appelle une méthode initDatas() ici pour remplir ta liste

        tcIdQuartier.setCellValueFactory(new PropertyValueFactory<>("idQuartier"));
        tcNomQuartier.setCellValueFactory(new PropertyValueFactory<>("nomQuartier"));
        tcIdPoint.setCellValueFactory(new PropertyValueFactory<>("idPoint"));
        tcEmplacement.setCellValueFactory(new PropertyValueFactory<>("emplacement"));
        tcDate.setCellValueFactory(new PropertyValueFactory<>("date"));
        tcPH.setCellValueFactory(new PropertyValueFactory<>("valeurPH"));

        tvQuartiers.setItems(FXCollections.observableArrayList(lesQuartiers));
    }
    public void initDatas() {
        // 1. Création des Quartiers
        Quartier q1 = new Quartier(1, "Centre Historique");
        Quartier q2 = new Quartier(2, "Zone Industrielle");

        // 2. Création des Points de Prélèvement
        PointPrelevement p1 = new PointPrelevement(101, "Fontaine de la Mairie");
        PointPrelevement p2 = new PointPrelevement(102, "Bassin du Parc");
        PointPrelevement p3 = new PointPrelevement(201, "Sortie Usine A");

        // 3. Création des Analyses (Jeu d'essai pour tester les calculs)
        // Point 1 : Eau équilibrée (Moyenne 7.1)
        p1.getLesAnalyses().add(new AnalysePH("2026-03-01", 7.2));
        p1.getLesAnalyses().add(new AnalysePH("2026-03-05", 7.0));

        // Point 3 : Eau Acide (Moyenne 5.5)
        p3.getLesAnalyses().add(new AnalysePH("2026-03-02", 5.0));
        p3.getLesAnalyses().add(new AnalysePH("2026-03-10", 6.0));

        // 4. Lier les points aux quartiers (La Cascade)
        q1.getLesPoints().add(p1);
        q1.getLesPoints().add(p2);
        q2.getLesPoints().add(p3);

        // 5. Ajouter les quartiers à la liste principale
        lesQuartiers.add(q1);
        lesQuartiers.add(q2);
    }

    @FXML
    public void tvQuartiersClicked(Event event) {
        Quartier q = tvQuartiers.getSelectionModel().getSelectedItem();
        if (q != null) {
            tvPoints.setItems(FXCollections.observableArrayList(q.getLesPoints()));
            tvAnalyses.setItems(FXCollections.observableArrayList()); // On vide le dernier tableau
        }
    }

    @FXML
    public void tvPointsClicked(Event event) {
        PointPrelevement p = tvPoints.getSelectionModel().getSelectedItem();
        if (p != null) {
            tvAnalyses.setItems(FXCollections.observableArrayList(p.getLesAnalyses()));

            // Mise à jour des calculs
            txtMoyenne.setText(String.valueOf(p.calculerMoyennePH()));
            txtEtat.setText(p.isEauAcide() ? "EAU ACIDE" : "EAU CONFORME");
        }
    }

    @FXML
    public void btnAjouterClicked(ActionEvent event) {
        PointPrelevement p = tvPoints.getSelectionModel().getSelectedItem();

        // SÉCURITÉ : Est-ce que tout est rempli ?
        if (p == null || txtNouveauPH.getText().isEmpty() || dpDate.getValue() == null) {
            new Alert(Alert.AlertType.WARNING, "Sélectionnez un point et remplissez tout !").showAndWait();
            return;
        }

        try {
            double ph = Double.parseDouble(txtNouveauPH.getText());

            // SÉCURITÉ : Valeur cohérente ?
            if (ph < 0 || ph > 14) {
                new Alert(Alert.AlertType.ERROR, "Le pH doit être entre 0 et 14 !").showAndWait();
                return;
            }

            // AJOUT
            p.getLesAnalyses().add(new AnalysePH(dpDate.getValue().toString(), ph));

            // RAFRAÎCHISSEMENT
            tvAnalyses.setItems(FXCollections.observableArrayList(p.getLesAnalyses()));
            txtMoyenne.setText(String.valueOf(p.calculerMoyennePH()));
            txtEtat.setText(p.isEauAcide() ? "EAU ACIDE" : "EAU CONFORME");
            txtNouveauPH.clear();

        } catch (NumberFormatException e) {
            new Alert(Alert.AlertType.ERROR, "Veuillez saisir un nombre valide !").showAndWait();
        }
    }
}
