package src;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import src.composantEmployees.IHMEmplotees_v2;
import src.composantSalaires.IHMSalaire_v2;
import javafx.scene.control.Button;



import java.util.Scanner;

public class Main extends Application {
    public static void main(String[] args){



//        IHMEmployes ihmEmployes = new IHMEmployes();
//        IHMEmplotees_v2 ihmEmployes_v2=new IHMEmplotees_v2();

//        IHMSalaire ihmSalaire = new IHMSalaire();
//        IHMSalaire_v2 ihmSalaireV2=new IHMSalaire_v2();
//        Scanner scanner = new Scanner(System.in);
//        while (true) {
//            System.out.println("=== Menu Principal ===");
//            System.out.println("1. Gestion des Employés");
//            System.out.println("2. Gestion des Fiches de Salaire");
//            System.out.println("3. Quitter");
//            System.out.print("Choisissez une option : ");
//            int choix = scanner.nextInt();
//            scanner.nextLine(); // Consume newline
//
//            switch (choix) {
//                case 1:
//                    ihmEmployes_v2.menu();
//                    break;
//                case 2:
//                    ihmSalaireV2.menu();
//                    break;
//                case 3:
//                    System.out.println("Merci d'avoir utilisé le programme. Au revoir !");
//                    scanner.close();
//                    return; // Exit the program
//                default:
//                    System.out.println("Option invalide. Veuillez réessayer.");
//                    break;
//            }
//        }


        // Launch the JavaFX application
        launch(args);
    }

    @Override
    public void start(Stage primaryStage)  {
        // Initialize your modules
        IHMEmplotees_v2 ihmEmployes_v2 = new IHMEmplotees_v2();
        IHMSalaire_v2 ihmSalaire_V2 = new IHMSalaire_v2();

        // Create buttons for the menu
        Button btnGestionEmployes = new Button("Gestion des Employés");
        Button btnGestionSalaires = new Button("Gestion des Fiches de Salaire");
        Button btnQuitter = new Button("Quitter");

        // Set button actions
        btnGestionEmployes.setOnAction(e ->  {
            primaryStage.close(); // Close the main menu
            ihmEmployes_v2.menu(); // Open the employee management window
        });
        btnGestionSalaires.setOnAction(e ->  {
            primaryStage.close();
            ihmSalaire_V2.menu(); // Similar implementation for salary management
        });
        btnQuitter.setOnAction(e -> {
            System.out.println("Merci d'avoir utilisé le programme. Au revoir !");
            primaryStage.close();
        });

        // Arrange buttons in a VBox layout
        VBox vbox = new VBox(10); // 10px spacing between buttons
        vbox.getChildren().addAll(btnGestionEmployes, btnGestionSalaires, btnQuitter);



// Create a scene and set it on the stage
        Scene scene = new Scene(vbox, 300, 200); // Width: 300px, Height: 200px
        primaryStage.setTitle("Menu Principal");
        primaryStage.setScene(scene);
        primaryStage.show();

    }
}
