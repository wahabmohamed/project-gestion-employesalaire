package src.composantEmployees;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import src.database.EmployesList;
import src.modules.Employee;
import src.service.GestionEmployee;
import src.service.InterfaceGestionEmployee;

import java.util.List;
import java.util.Scanner;

public class IHMEmplotees_v2 {
    private  InterfaceGestionEmployee gestionEmployeeInterface;
//    private final Scanner scanner;

    public IHMEmplotees_v2() {
//        this.scanner = new Scanner(System.in);
        this.gestionEmployeeInterface = new GestionEmployee();
    }

    public void menu() {
//        while (true) {
//            System.out.println("=== Gestion des Employés ===");
//            System.out.println("1. Ajouter un employé");
//            System.out.println("2. Supprimer un employé");
//            System.out.println("3. Chercher un employé par ID");
//            System.out.println("4. Chercher un employé par nom");
//            System.out.println("5. Modifier un employé");
//            System.out.println("6. Afficher tous les employés");
//            System.out.println("7. Retourner au menu principal");
//            System.out.print("Choisissez une option : ");
//            int choix = scanner.nextInt();
//            scanner.nextLine(); // Consume newline
//
//            switch (choix) {
//                case 1:
//                    ajouterEmploye();
//                    break;
//                case 2:
//                    supprimerEmploye();
//                    break;
//                case 3:
//                    chercherEmployeParID();
//                    break;
//                case 4:
//                    chercherEmployeParNom();
//                    break;
//                case 5:
//                    modifierEmploye();
//                    break;
//                case 6:
//                    gestionEmployeeInterface.afficherEmployes();
//                    break;
//                case 7:
//                    System.out.println("Retour au menu principal.");
//                    return; // Exit the employee management menu
//                default:
//                    System.out.println("Option invalide. Veuillez réessayer.");
//                    break;
//            }
//        } }
        // Create a new stage for the Employee Management window
        Stage employeeStage = new Stage();
        employeeStage.setTitle("Gestion des Employés");

        // Create buttons for each employee management option
        Button btnAjouter = new Button("Ajouter un employé");
        Button btnSupprimer = new Button("Supprimer un employé");
        Button btnChercherID = new Button("Chercher un employé par ID");
        Button btnChercherNom = new Button("Chercher un employé par nom");
        Button btnModifier = new Button("Modifier un employé");
        Button btnAfficherTous = new Button("Afficher tous les employés");
        Button btnRetour = new Button("Retour");

        // Set button actions
        btnAjouter.setOnAction(e -> ajouterEmploye());
        btnSupprimer.setOnAction(e -> supprimerEmploye());
        btnChercherID.setOnAction(e -> chercherEmployeParID());
        btnChercherNom.setOnAction(e -> chercherEmployeParNom());
        btnModifier.setOnAction(e -> modifierEmploye());
        btnAfficherTous.setOnAction(e -> afficherTousEmployes());
        btnRetour.setOnAction(e -> employeeStage.close()); // Close the stage

        // Arrange buttons in a VBox layout
        VBox vbox = new VBox(10); // 10px spacing
        vbox.getChildren().addAll(btnAjouter, btnSupprimer, btnChercherID, btnChercherNom, btnModifier, btnAfficherTous, btnRetour);

        // Create and set the scene
        Scene scene = new Scene(vbox, 400, 300); // Width: 400px, Height: 300px
        employeeStage.setScene(scene);
        employeeStage.show();
    }

//        private void ajouterEmploye() {
//            System.out.print("Donner le matricule : ");
//            int matricule = scanner.nextInt();
//            scanner.nextLine();
//
//            System.out.print("Donner le prénom : ");
//            String prenom = scanner.nextLine();
//
//            System.out.print("Donner le nom : ");
//            String nom = scanner.nextLine();
//
//            System.out.print("Donner l'adresse : ");
//            String adresse = scanner.nextLine();
//
//            Employee employe = new Employee(matricule, nom, prenom, adresse);
//            gestionEmployeeInterface.ajouterEmploye(employe);
//            System.out.println("Employé ajouté avec succès.");
//        }

    private void ajouterEmploye() {
        // Create a new stage for the "Ajouter Employé" window
        Stage ajouterStage = new Stage();
        ajouterStage.setTitle("Ajouter un Employé");

        // Create input fields and labels
        Label lblMatricule = new Label("Matricule:");
        TextField tfMatricule = new TextField();

        Label lblPrenom = new Label("Prénom:");
        TextField tfPrenom = new TextField();

        Label lblNom = new Label("Nom:");
        TextField tfNom = new TextField();

        Label lblAdresse = new Label("Adresse:");
        TextField tfAdresse = new TextField();

        // Message label for success or error feedback
        Label lblMessage = new Label();
        lblMessage.setStyle("-fx-font-size: 12px;");

        // Create buttons
        Button btnAjouter = new Button("Ajouter");
        Button btnAnnuler = new Button("Annuler");

        // Set button actions
        btnAjouter.setOnAction(e -> {
            try {
                int matricule = Integer.parseInt(tfMatricule.getText());
                String prenom = tfPrenom.getText().trim();
                String nom = tfNom.getText().trim();
                String adresse = tfAdresse.getText().trim();

                if (prenom.isEmpty() || nom.isEmpty() || adresse.isEmpty()) {
                    lblMessage.setText("Tous les champs sont requis !");
                    lblMessage.setTextFill(javafx.scene.paint.Color.RED);
                    return;
                }

                Employee employe = new Employee(matricule, nom, prenom, adresse);
                boolean success = gestionEmployeeInterface.ajouterEmploye(employe);

                if (success) {
                    lblMessage.setText("Employé ajouté avec succès !");
                    lblMessage.setTextFill(javafx.scene.paint.Color.GREEN);

                    // Clear input fields after success
                    tfMatricule.clear();
                    tfPrenom.clear();
                    tfNom.clear();
                    tfAdresse.clear();
                } else {
                    lblMessage.setText("Échec de l'ajout de l'employé.");
                    lblMessage.setTextFill(javafx.scene.paint.Color.RED);
                }
            } catch (NumberFormatException ex) {
                lblMessage.setText("Matricule invalide !");
                lblMessage.setTextFill(javafx.scene.paint.Color.RED);
            }
        });

        btnAnnuler.setOnAction(e -> ajouterStage.close());

        // Arrange components in a VBox layout
        VBox vbox = new VBox(10, lblMatricule, tfMatricule, lblPrenom, tfPrenom, lblNom, tfNom, lblAdresse, tfAdresse, btnAjouter, btnAnnuler, lblMessage);
        vbox.setPadding(new Insets(10));

        // Create and set the scene
        Scene scene = new Scene(vbox, 400, 400);
        ajouterStage.setScene(scene);
        ajouterStage.show();
    }



    private void supprimerEmploye() {
        // Créer une nouvelle fenêtre pour "Supprimer un Employé"
        Stage supprimerStage = new Stage();
        supprimerStage.setTitle("Supprimer un Employé");

        // Créer des champs d'entrée et des labels
        Label lblId = new Label("ID de l'Employé:");
        TextField tfId = new TextField();
        Label lblMessage = new Label(); // Pour afficher les messages de succès/erreur
        lblMessage.setStyle("-fx-font-size: 12px;");

        // Boutons d'action
        Button btnSupprimer = new Button("Supprimer");
        Button btnAnnuler = new Button("Annuler");

        // Action pour le bouton "Supprimer"
        btnSupprimer.setOnAction(e -> {
            try {
                int idSupprimer = Integer.parseInt(tfId.getText().trim());

                // Supprimer l'employé en utilisant la méthode de gestion
                boolean success = gestionEmployeeInterface.supprimerEmploye(idSupprimer);

                // Afficher un message en fonction du résultat
                if (success) {
                    lblMessage.setText("Employé supprimé avec succès !");
                    lblMessage.setTextFill(javafx.scene.paint.Color.GREEN);

                    // Effacer le champ ID après suppression réussie
                    tfId.clear();
                } else {
                    lblMessage.setText("Employé non trouvé !");
                    lblMessage.setTextFill(javafx.scene.paint.Color.RED);
                }
            } catch (NumberFormatException ex) {
                lblMessage.setText("ID invalide !");
                lblMessage.setTextFill(javafx.scene.paint.Color.RED);
            }
        });

        // Action pour le bouton "Annuler"
        btnAnnuler.setOnAction(e -> supprimerStage.close());

        // Organiser les composants dans une VBox
        VBox vbox = new VBox(10, lblId, tfId, btnSupprimer, btnAnnuler, lblMessage);
        vbox.setPadding(new Insets(10));

        // Créer et afficher la scène
        Scene scene = new Scene(vbox, 300, 200);
        supprimerStage.setScene(scene);
        supprimerStage.show();
    }



    private void chercherEmployeParID() {
        Stage chercherStage = new Stage();
        chercherStage.setTitle("Chercher un Employé par ID");

        Label lblId = new Label("ID de l'Employé:");
        TextField tfId = new TextField();

        Button btnChercher = new Button("Chercher");
        Button btnAnnuler = new Button("Annuler");

        Label lblMessage = new Label();
        lblMessage.setStyle("-fx-font-size: 12px;");

        // Tableau pour afficher les résultats
        TableView<Employee> table = new TableView<>();

        TableColumn<Employee, Integer> colMatricule = new TableColumn<>("Matricule");
        colMatricule.setCellValueFactory(new PropertyValueFactory<>("matrucule"));

        TableColumn<Employee, String> colNom = new TableColumn<>("Nom");
        colNom.setCellValueFactory(new PropertyValueFactory<>("nom"));

        TableColumn<Employee, String> colPrenom = new TableColumn<>("Prénom");
        colPrenom.setCellValueFactory(new PropertyValueFactory<>("prenom"));

        TableColumn<Employee, String> colAdresse = new TableColumn<>("Adresse");
        colAdresse.setCellValueFactory(new PropertyValueFactory<>("addresse"));

        table.getColumns().addAll(colMatricule, colNom, colPrenom, colAdresse);

        btnChercher.setOnAction(e -> {
            try {
                int idChercher = Integer.parseInt(tfId.getText().trim());
                Employee employeTrouve = gestionEmployeeInterface.chercherEmployeeById(idChercher); // Nouvelle méthode

                if (employeTrouve != null) {
                    table.getItems().clear(); // Effacer les résultats précédents
                    table.getItems().add(employeTrouve); // Ajouter l'employé trouvé au tableau
                    lblMessage.setText("Employé trouvé !");
                    lblMessage.setTextFill(javafx.scene.paint.Color.GREEN);
                } else {
                    lblMessage.setText("Aucun employé trouvé avec cet ID.");
                    lblMessage.setTextFill(javafx.scene.paint.Color.RED);
                    table.getItems().clear(); // Vider le tableau
                }
            } catch (NumberFormatException ex) {
                lblMessage.setText("ID invalide !");
                lblMessage.setTextFill(javafx.scene.paint.Color.RED);
            }
        });

        btnAnnuler.setOnAction(e -> chercherStage.close());

        VBox vbox = new VBox(10, lblId, tfId, btnChercher, lblMessage, table, btnAnnuler);
        vbox.setPadding(new Insets(10));
        Scene scene = new Scene(vbox, 600, 400);
        chercherStage.setScene(scene);
        chercherStage.show();
    }



    private void chercherEmployeParNom() {
        Stage chercherNomStage = new Stage();
        chercherNomStage.setTitle("Chercher un Employé par Nom");

        Label lblNom = new Label("Nom de l'Employé :");
        TextField tfNom = new TextField();
        Label lblMessage = new Label();
        lblMessage.setStyle("-fx-font-size: 12px;");

        Button btnChercher = new Button("Chercher");
        Button btnAnnuler = new Button("Annuler");

        // Tableau pour afficher les résultats
        TableView<Employee> table = new TableView<>();

        TableColumn<Employee, Integer> colMatricule = new TableColumn<>("Matricule");
        colMatricule.setCellValueFactory(new PropertyValueFactory<>("matrucule"));

        TableColumn<Employee, String> colNom = new TableColumn<>("Nom");
        colNom.setCellValueFactory(new PropertyValueFactory<>("nom"));

        TableColumn<Employee, String> colPrenom = new TableColumn<>("Prénom");
        colPrenom.setCellValueFactory(new PropertyValueFactory<>("prenom"));

        TableColumn<Employee, String> colAdresse = new TableColumn<>("Adresse");
        colAdresse.setCellValueFactory(new PropertyValueFactory<>("addresse"));

        table.getColumns().addAll(colMatricule, colNom, colPrenom, colAdresse);

        btnChercher.setOnAction(e -> {
            String nomChercher = tfNom.getText().trim();
            List<Employee> employesTrouves = gestionEmployeeInterface.chercherEmployeesByNom(nomChercher); // Nouvelle méthode

            if (!employesTrouves.isEmpty()) {
                table.getItems().clear(); // Effacer les résultats précédents
                table.getItems().addAll(employesTrouves); // Ajouter tous les employés trouvés
                lblMessage.setText(employesTrouves.size() + " employé(s) trouvé(s).");
                lblMessage.setTextFill(javafx.scene.paint.Color.GREEN);
            } else {
                lblMessage.setText("Aucun employé trouvé avec ce nom.");
                lblMessage.setTextFill(javafx.scene.paint.Color.RED);
                table.getItems().clear(); // Vider le tableau
            }
        });

        btnAnnuler.setOnAction(e -> chercherNomStage.close());

        VBox vbox = new VBox(10, lblNom, tfNom, btnChercher, lblMessage, table, btnAnnuler);
        vbox.setPadding(new Insets(10));
        Scene scene = new Scene(vbox, 600, 400);
        chercherNomStage.setScene(scene);
        chercherNomStage.show();
    }


    private void modifierEmploye() {
        Stage modifierStage = new Stage();
        modifierStage.setTitle("Modifier un Employé");

        Label lblId = new Label("ID de l'Employé:");
        TextField tfId = new TextField();

        Label lblPrenom = new Label("Nouveau Prénom:");
        TextField tfPrenom = new TextField();

        Label lblNom = new Label("Nouveau Nom:");
        TextField tfNom = new TextField();

        Label lblAdresse = new Label("Nouvelle Adresse:");
        TextField tfAdresse = new TextField();

        Label lblResult = new Label();

        Button btnModifier = new Button("Modifier");
        Button btnAnnuler = new Button("Annuler");

        btnModifier.setOnAction(e -> {
            try {
                if (tfId.getText().isEmpty() || tfNom.getText().isEmpty() || tfPrenom.getText().isEmpty() || tfAdresse.getText().isEmpty()) {
                    lblResult.setText("Tous les champs sont requis !");
                    return;
                }

                int idModifier = Integer.parseInt(tfId.getText());
                String nouveauPrenom = tfPrenom.getText();
                String nouveauNom = tfNom.getText();
                String nouvelleAdresse = tfAdresse.getText();

                Employee employeModifie = new Employee(idModifier, nouveauNom, nouveauPrenom, nouvelleAdresse);
                boolean success = gestionEmployeeInterface.modifierEmployee(employeModifie, idModifier);
                lblResult.setText(success ? "Employé modifié avec succès." : "Modification échouée.");
            } catch (NumberFormatException ex) {
                lblResult.setText("ID invalide !");
            }
        });


        btnAnnuler.setOnAction(e -> modifierStage.close());

        VBox vbox = new VBox(10, lblId, tfId, lblPrenom, tfPrenom, lblNom, tfNom, lblAdresse, tfAdresse, btnModifier, lblResult, btnAnnuler);
        vbox.setPadding(new Insets(10));
        Scene scene = new Scene(vbox, 400, 400);
        modifierStage.setScene(scene);
        modifierStage.show();
    }


    private void afficherTousEmployes() {
        // Créer une nouvelle fenêtre
        Stage afficherStage = new Stage();
        afficherStage.setTitle("Liste des Employés");

        // Création d'un TableView
        TableView<Employee> table = new TableView<>();

        // Définir les colonnes du tableau
        TableColumn<Employee, Integer> colMatricule = new TableColumn<>("Matricule");
        colMatricule.setCellValueFactory(new PropertyValueFactory<>("matrucule"));

        TableColumn<Employee, String> colNom = new TableColumn<>("Nom");
        colNom.setCellValueFactory(new PropertyValueFactory<>("nom"));

        TableColumn<Employee, String> colPrenom = new TableColumn<>("Prénom");
        colPrenom.setCellValueFactory(new PropertyValueFactory<>("prenom"));

        TableColumn<Employee, String> colAdresse = new TableColumn<>("Adresse");
        colAdresse.setCellValueFactory(new PropertyValueFactory<>("addresse"));

        // Ajouter les colonnes au tableau
        table.getColumns().addAll(colMatricule, colNom, colPrenom, colAdresse);

        // Ajouter les données au tableau
        List<Employee> employes = gestionEmployeeInterface.getAllEmployees(); // Nouvelle méthode pour obtenir tous les employés
        table.getItems().addAll(employes);

        // Bouton pour fermer la fenêtre
        Button btnFermer = new Button("Fermer");
        btnFermer.setOnAction(e -> afficherStage.close());

        // Organisation des éléments dans une VBox
        VBox vbox = new VBox(10, table, btnFermer);
        vbox.setPadding(new Insets(10));

        // Création de la scène
        Scene scene = new Scene(vbox, 600, 400);
        afficherStage.setScene(scene);
        afficherStage.show();
    }







}
