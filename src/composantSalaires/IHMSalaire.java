package src.composantSalaires;

import src.modules.FicheSalaire;
import src.modules.Employee;
import src.service.GestionSalaire;

import java.util.Date;
import java.util.Scanner;

public class IHMSalaire {
    private final GestionSalaire gestionSalaire;
    private final Scanner scanner;

    public IHMSalaire() {
        this.scanner = new Scanner(System.in);
        this.gestionSalaire = new GestionSalaire();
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

        System.out.print("Donner le matricule de l'employé pour cette fiche de salaire : ");
        int for_employee = scanner.nextInt();



        // Assuming a placeholder employee for testing purposes

        FicheSalaire ficheSalaire = new FicheSalaire(numFiche, new Date(), nbHeures, tauxHoraire, montantBrut, taxes, montantNet, for_employee);
        gestionSalaire.ajouterSalaire(ficheSalaire);
        System.out.println("Fiche de salaire ajoutée avec succès.");
    }

    private void calculerSalaireBrutTotal() {
        double salaireBrutTotal = gestionSalaire.calculerSalaireBrut();
        System.out.println("Le salaire brut total est : " + salaireBrutTotal);
    }

    private void calculerSalaireNet() {
        System.out.print("Donner le salaire brut : ");
        double salaireBrut = scanner.nextDouble();

        System.out.print("Donner le montant des taxes : ");
        double montantTaxes = scanner.nextDouble();

        double salaireNet = gestionSalaire.calculerSalaireNet(salaireBrut, montantTaxes);
        System.out.println("Le salaire net est : " + salaireNet);
    }

    private void afficherFicheSalaire() {

        gestionSalaire.afficherFicheSalaire();
    }
}
