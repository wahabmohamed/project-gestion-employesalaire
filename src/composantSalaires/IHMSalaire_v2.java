package src.composantSalaires;




import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import src.modules.FicheSalaire;
import src.service.GestionSalaire;
import src.service.InterfaceGestionSalaire;

import java.sql.SQLException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class IHMSalaire_v2 {
    private InterfaceGestionSalaire gestionSalaireInterface;
//    private final Scanner scanner;


    public IHMSalaire_v2() {
//        this.scanner = new Scanner(System.in);
        this.gestionSalaireInterface = new GestionSalaire();


    }

    public void menu() {
        Stage salaireStage = new Stage();
        salaireStage.setTitle("Gestion des Fiches de Salaire");

        // Boutons principaux
        Button btnAjouter = new Button("Ajouter une fiche de salaire");
        Button btnCalculBrut = new Button("Calculer le salaire brut total");
        Button btnCalculNet = new Button("Calculer le salaire net");
        Button btnAfficherFiches = new Button("Afficher toutes les fiches de salaire");

        VBox menuBox = new VBox(10, btnAjouter, btnCalculBrut, btnCalculNet, btnAfficherFiches);
        menuBox.setPadding(new Insets(20));
        Scene mainScene = new Scene(menuBox, 400, 300);

        // Actions des boutons
        btnAjouter.setOnAction(e -> ajouterFicheSalaire());
        btnCalculBrut.setOnAction(e -> calculerSalaireBrutTotal());
        btnCalculNet.setOnAction(e -> calculerSalaireNet());
        btnAfficherFiches.setOnAction(e -> afficherToutesFiches());

        salaireStage.setScene(mainScene);
        salaireStage.show();
    }


    private void ajouterFicheSalaire() {
        Stage ajouterStage = new Stage();
        ajouterStage.setTitle("Ajouter une Fiche de Salaire");

        Label lblNumFiche = new Label("Numéro de Fiche :");
        TextField tfNumFiche = new TextField();

        Label lblNbHeures = new Label("Nombre d'heures :");
        TextField tfNbHeures = new TextField();

        Label lblTauxHoraire = new Label("Taux Horaire :");
        TextField tfTauxHoraire = new TextField();

        Label lblTaxes = new Label("Montant des Taxes :");
        TextField tfTaxes = new TextField();

        Label lblEmployeId = new Label("Matricule de l'Employé :");
        TextField tfEmployeId = new TextField();

        Button btnAjouter = new Button("Ajouter");
        Button btnAnnuler = new Button("Annuler");

        Label lblResult = new Label();

        btnAjouter.setOnAction(e -> {
            try {
                if (tfNumFiche.getText().isEmpty() || tfNbHeures.getText().isEmpty() || tfTauxHoraire.getText().isEmpty() ||
                        tfTaxes.getText().isEmpty() || tfEmployeId.getText().isEmpty()) {
                    lblResult.setText("Erreur : Tous les champs sont obligatoires !");
                    return;
                }

                int numFiche = Integer.parseInt(tfNumFiche.getText());
                int nbHeures = Integer.parseInt(tfNbHeures.getText());
                double tauxHoraire = Double.parseDouble(tfTauxHoraire.getText());
                double taxes = Double.parseDouble(tfTaxes.getText());
                int employeId = Integer.parseInt(tfEmployeId.getText());

                double montantBrut = nbHeures * tauxHoraire;
                double montantNet = montantBrut - taxes;

                FicheSalaire ficheSalaire = new FicheSalaire(numFiche, new Date(), nbHeures, tauxHoraire, montantBrut, taxes, montantNet, employeId);

                // Tente d'ajouter la fiche de salaire
                boolean success = gestionSalaireInterface.ajouterSalaire(ficheSalaire);

                if (success) {
                    lblResult.setText("Fiche ajoutée avec succès.");
                } else {
                    lblResult.setText("Échec de l'ajout. L'employé n'existe pas.");
                }
            } catch (NumberFormatException ex) {
                lblResult.setText("Erreur : Veuillez entrer des données valides !");
            }
        });



        btnAnnuler.setOnAction(e -> ajouterStage.close());

        VBox vbox = new VBox(10, lblNumFiche, tfNumFiche, lblNbHeures, tfNbHeures, lblTauxHoraire, tfTauxHoraire, lblTaxes, tfTaxes, lblEmployeId, tfEmployeId, btnAjouter, lblResult, btnAnnuler);
        vbox.setPadding(new Insets(10));

        Scene scene = new Scene(vbox, 400, 400);
        ajouterStage.setScene(scene);
        ajouterStage.show();
    }



    private void calculerSalaireBrutTotal() {
        double salaireBrutTotal = gestionSalaireInterface.calculerSalaireBrut();

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Salaire Brut Total");
        alert.setHeaderText("Résultat du Calcul");
        alert.setContentText("Le salaire brut total est : " + salaireBrutTotal);
        alert.showAndWait();
    }


    private void calculerSalaireNet() {
        Stage calculNetStage = new Stage();
        calculNetStage.setTitle("Calcul du Salaire Net");

        Label lblSalaireBrut = new Label("Salaire Brut :");
        TextField tfSalaireBrut = new TextField();

        Label lblTaxes = new Label("Taxes :");
        TextField tfTaxes = new TextField();

        Button btnCalculer = new Button("Calculer");
        Button btnAnnuler = new Button("Annuler");

        Label lblResult = new Label();

        btnCalculer.setOnAction(e -> {
            try {
                double salaireBrut = Double.parseDouble(tfSalaireBrut.getText());
                double taxes = Double.parseDouble(tfTaxes.getText());
                double salaireNet = gestionSalaireInterface.calculerSalaireNet(salaireBrut, taxes);

                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Salaire Net Calculé");
                alert.setHeaderText(null);
                alert.setContentText("Salaire Net : " + salaireNet);
                alert.showAndWait();
            } catch (NumberFormatException ex) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Erreur de Saisie");
                alert.setHeaderText(null);
                alert.setContentText("Veuillez entrer des valeurs valides !");
                alert.showAndWait();
            }
        });


        btnAnnuler.setOnAction(e -> calculNetStage.close());

        VBox vbox = new VBox(10, lblSalaireBrut, tfSalaireBrut, lblTaxes, tfTaxes, btnCalculer, lblResult, btnAnnuler);
        vbox.setPadding(new Insets(10));

        Scene scene = new Scene(vbox, 400, 300);
        calculNetStage.setScene(scene);
        calculNetStage.show();
    }


    private void afficherToutesFiches() {
        // Création d'une nouvelle fenêtre
        Stage afficherStage = new Stage();
        afficherStage.setTitle("Toutes les Fiches de Salaire");

        // Création du TableView pour afficher les fiches de salaire
        TableView<FicheSalaire> tableView = new TableView<>();

        // Définition des colonnes du tableau
        TableColumn<FicheSalaire, Integer> colNumFiche = new TableColumn<>("Numéro Fiche");
        colNumFiche.setCellValueFactory(new PropertyValueFactory<>("numFiche"));

        TableColumn<FicheSalaire, Date> colDateFiche = new TableColumn<>("Date Fiche");
        colDateFiche.setCellValueFactory(new PropertyValueFactory<>("dateFiche"));
        colDateFiche.setCellFactory(column -> new TableCell<FicheSalaire, Date>() {
            private final DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");

            @Override
            protected void updateItem(Date item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                } else {
                    setText(dateFormat.format(item));
                }
            }
        });

        TableColumn<FicheSalaire, Integer> colNbHeures = new TableColumn<>("Nombre d'Heures");
        colNbHeures.setCellValueFactory(new PropertyValueFactory<>("nbHeures"));

        TableColumn<FicheSalaire, Double> colTauxHeure = new TableColumn<>("Taux Horaire");
        colTauxHeure.setCellValueFactory(new PropertyValueFactory<>("tauxHeure"));

        TableColumn<FicheSalaire, Double> colMontantBrut = new TableColumn<>("Montant Brut");
        colMontantBrut.setCellValueFactory(new PropertyValueFactory<>("montantBrut"));

        TableColumn<FicheSalaire, Double> colTaxes = new TableColumn<>("Taxes");
        colTaxes.setCellValueFactory(new PropertyValueFactory<>("taxes"));

        TableColumn<FicheSalaire, Double> colMontantNet = new TableColumn<>("Montant Net");
        colMontantNet.setCellValueFactory(new PropertyValueFactory<>("montantNet"));

        TableColumn<FicheSalaire, Integer> colForEmployee = new TableColumn<>("Pour Employé");
        colForEmployee.setCellValueFactory(new PropertyValueFactory<>("for_employee"));

        // Ajouter les colonnes au tableau
        tableView.getColumns().addAll(
                colNumFiche, colDateFiche, colNbHeures, colTauxHeure,
                colMontantBrut, colTaxes, colMontantNet, colForEmployee
        );

        // Ajouter les données au tableau
        ObservableList<FicheSalaire> listeFiches = FXCollections.observableArrayList(
                gestionSalaireInterface.getAllFichesSalaire()
        );
        tableView.setItems(listeFiches);

        // Bouton pour fermer la fenêtre
        Button btnFermer = new Button("Fermer");
        btnFermer.setOnAction(e -> afficherStage.close());

        // Disposition des éléments dans une VBox
        VBox vbox = new VBox(10, tableView, btnFermer);
        vbox.setPadding(new Insets(10));

        // Création de la scène et affichage
        Scene scene = new Scene(vbox, 800, 600);
        afficherStage.setScene(scene);
        afficherStage.show();
    }





}