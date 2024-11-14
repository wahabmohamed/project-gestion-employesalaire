package src;

import src.composantEmployees.IHMEmployes;
import src.composantEmployees.IHMEmplotees_v2;

import src.composantSalaires.IHMSalaire;
import src.composantSalaires.IHMSalaire_v2;
import src.database.ConnectionDB;


import java.util.Scanner;

public class Main {
    public static void main(String[] args) {



//        IHMEmployes ihmEmployes = new IHMEmployes();
        IHMEmplotees_v2 ihmEmployes_v2=new IHMEmplotees_v2();

//        IHMSalaire ihmSalaire = new IHMSalaire();
        IHMSalaire_v2 ihmSalaireV2=new IHMSalaire_v2();

        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("=== Menu Principal ===");
            System.out.println("1. Gestion des Employés");
            System.out.println("2. Gestion des Fiches de Salaire");
            System.out.println("3. Quitter");
            System.out.print("Choisissez une option : ");
            int choix = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choix) {
                case 1:
                    ihmEmployes_v2.menu();
                    break;
                case 2:
                    ihmSalaireV2.menu();
                    break;
                case 3:
                    System.out.println("Merci d'avoir utilisé le programme. Au revoir !");
                    scanner.close();
                    return; // Exit the program
                default:
                    System.out.println("Option invalide. Veuillez réessayer.");
                    break;
            }
        }
    }
}
