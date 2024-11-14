package src.composantSalaires;


import src.database.EmployesList;
import src.database.SalaireList;
import src.modules.Employee;
import src.modules.FicheSalaire;
import src.service.GestionSalaire;
import src.service.InterfaceGestionSalaire;

import java.util.Date;
import java.util.Scanner;

public class IHMSalaire_v2 {
    private InterfaceGestionSalaire gestionSalaireInterface;
    private final Scanner scanner;


    public IHMSalaire_v2 (){
        this.scanner = new Scanner(System.in);
        this.gestionSalaireInterface = new GestionSalaire();


    }

    public void menu() {
        while (true) {
            System.out.println("=== Gestion des Fiches de Salaire ===");
            System.out.println("1. Ajouter une fiche de salaire");
            System.out.println("2. Calculer le salaire brut total");
            System.out.println("3. Calculer le salaire net");
            System.out.println("4. Afficher une fiche de salaire");
            System.out.println("5. Retourner au menu principal");
            System.out.print("Choisissez une option : ");
            int choix = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choix) {
                case 1:
                    ajouterFicheSalaire();
                    break;
                case 2:
                    calculerSalaireBrutTotal();
                    break;
                case 3:
                    calculerSalaireNet();
                    break;
                case 4:
                    afficherFicheSalaire();
                    break;
                case 5:
                    System.out.println("Retour au menu principal.");
                    return; // Exit the salary management menu
                default:
                    System.out.println("Option invalide. Veuillez réessayer.");
                    break;
            }
        }
    }

    private void ajouterFicheSalaire() {
        System.out.print("Donner le numéro de fiche : ");
        int numFiche = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        System.out.print("Donner le nombre d'heures : ");
        int nbHeures = scanner.nextInt();

        System.out.print("Donner le taux horaire : ");
        double tauxHoraire = scanner.nextDouble();

        double montantBrut = nbHeures * tauxHoraire;
        System.out.print("Donner le montant des taxes : ");
        double taxes = scanner.nextDouble();

        double montantNet = montantBrut - taxes;

        // Assuming a placeholder employee for testing purposes
        Employee employe = new Employee(101, "Doe", "John", "123 Elm St");
        FicheSalaire ficheSalaire = new FicheSalaire(numFiche, new Date(), nbHeures, tauxHoraire, montantBrut, taxes, montantNet, employe);
        gestionSalaireInterface.ajouterSalaire(ficheSalaire);
        System.out.println("Fiche de salaire ajoutée avec succès.");
    }

    private void calculerSalaireBrutTotal() {
        double salaireBrutTotal = gestionSalaireInterface.calculerSalaireBrut();
        System.out.println("Le salaire brut total est : " + salaireBrutTotal);
    }

    private void calculerSalaireNet() {
        System.out.print("Donner le salaire brut : ");
        double salaireBrut = scanner.nextDouble();

        System.out.print("Donner le montant des taxes : ");
        double montantTaxes = scanner.nextDouble();

        double salaireNet = gestionSalaireInterface.calculerSalaireNet(salaireBrut, montantTaxes);
        System.out.println("Le salaire net est : " + salaireNet);
    }

    private void afficherFicheSalaire() {

        gestionSalaireInterface.afficherFicheSalaire();
    }
}
