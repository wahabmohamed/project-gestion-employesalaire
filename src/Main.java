package src;

import src.database.EmployesList;
import src.service.GestionEmployee;
import src.service.GestionSalaire;
import src.modules.Employee;
import src.modules.FicheSalaire;

import java.util.Date;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        GestionSalaire gestionSalaire = new GestionSalaire();
        EmployesList employesList = new EmployesList();

        // Pass the shared EmployesList to GestionEmployee
        GestionEmployee gestionEmployee = new GestionEmployee(employesList);


        while (true) {
            System.out.println("=== Menu Principal ===");
            // Menu principal
            System.out.println("=== Menu Principal ===");
            System.out.println("1. Gestion des Employés");
            System.out.println("2. Gestion des Fiches de Salaire");
            System.out.println("3. Quitter");
            System.out.print("Choisissez une option : ");
            int choixPrincipal = scanner.nextInt();
            scanner.nextLine(); // Consommer le retour à la ligne

            switch (choixPrincipal) {
                case 1:
                    // Gestion des employés
                    while (true) {
                        System.out.println("=== Gestion des Employés ===");
                        System.out.println("1. Ajouter un employé");
                        System.out.println("2. Supprimer un employé");
                        System.out.println("3. Chercher un employé par ID");
                        System.out.println("4. Chercher un employé par nom");
                        System.out.println("5. Modifier un employé");
                        System.out.println("6. Afficher tous les employés");
                        System.out.println("7. Retourner au menu principal");
                        System.out.print("Choisissez une option : ");
                        int choix = scanner.nextInt();
                        scanner.nextLine(); // Consommer le retour à la ligne

                        switch (choix) {
                            case 1:
                                // Ajouter un employé
                                System.out.print("Donner le matricule : ");
                                int matricule = scanner.nextInt();
                                scanner.nextLine();

                                System.out.print("Donner le prénom : ");
                                String prenom = scanner.nextLine();

                                System.out.print("Donner le nom : ");
                                String nom = scanner.nextLine();

                                System.out.print("Donner l'adresse : ");
                                String adresse = scanner.nextLine();

                                Employee employe = new Employee(matricule, nom, prenom, adresse);
                                gestionEmployee.ajouterEmploye(employe);
                                System.out.println("Employé ajouté avec succès.");
                                break;

                            case 2:
                                // Supprimer un employé
                                System.out.print("Donner l'ID de l'employé à supprimer : ");
                                int idSupprimer = scanner.nextInt();
                                if (gestionEmployee.supprimerEmploye(idSupprimer)) {
                                    System.out.println("Employé supprimé avec succès.");
                                } else {
                                    System.out.println("Employé non trouvé.");
                                }
                                break;

                            case 3:
                                // Chercher un employé par ID
                                System.out.print("Donner l'ID de l'employé à chercher : ");
                                int idChercher = scanner.nextInt();
                                if (gestionEmployee.chercherEmployee(idChercher)) {
                                    System.out.println("Employé trouvé.");
                                } else {
                                    System.out.println("Employé non trouvé.");
                                }
                                break;

                            case 4:
                                // Chercher un employé par nom
                                System.out.print("Donner le nom de l'employé à chercher : ");
                                String nomChercher = scanner.nextLine();
                                if (gestionEmployee.chercherEmployee(nomChercher)) {
                                    System.out.println("Employé trouvé.");
                                } else {
                                    System.out.println("Employé non trouvé.");
                                }
                                break;

                            case 5:
                                // Modifier un employé
                                System.out.print("Donner l'ID de l'employé à modifier : ");
                                int idModifier = scanner.nextInt();
                                scanner.nextLine(); // Consommer le retour à la ligne

                                System.out.print("Donner le nouveau prénom : ");
                                String nouveauPrenom = scanner.nextLine();

                                System.out.print("Donner le nouveau nom : ");
                                String nouveauNom = scanner.nextLine();

                                System.out.print("Donner la nouvelle adresse : ");
                                String nouvelleAdresse = scanner.nextLine();

                                Employee employeModifie = new Employee(idModifier, nouveauNom, nouveauPrenom, nouvelleAdresse);
                                if (gestionEmployee.modifierEmployee(employeModifie, idModifier)) {
                                    System.out.println("Employé modifié avec succès.");
                                } else {
                                    System.out.println("Modification échouée.");
                                }
                                break;

                            case 6:
                                // Afficher tous les employés
                                gestionEmployee.afficherEmployes();
                                break;

                            case 7:
                                // Retourner au menu principal
                                break;

                            default:
                                System.out.println("Option invalide.");
                                break;
                        }

                        // Sortir de la boucle des employés si l'option 7 est choisie
                        if (choix == 7) break;
                    }
                    break;

                case 2:
                    // Gestion des fiches de salaire
                    while (true) {
                        System.out.println("=== Gestion des Fiches de Salaire ===");
                        System.out.println("1. Ajouter une fiche de salaire");
                        System.out.println("2. Calculer le salaire brut total");
                        System.out.println("3. Calculer le salaire net");
                        System.out.println("4. Afficher une fiche de salaire");
                        System.out.println("5. Retourner au menu principal");
                        System.out.print("Choisissez une option : ");
                        int choixSalaire = scanner.nextInt();
                        scanner.nextLine(); // Consommer le retour à la ligne

                        switch (choixSalaire) {
                            case 1:
                                // Ajouter une fiche de salaire
                                System.out.print("Donner le numéro de fiche : ");
                                int numFiche = scanner.nextInt();
                                scanner.nextLine(); // Consommer le retour à la ligne

                                System.out.print("Donner le nombre d'heures : ");
                                int nbHeures = scanner.nextInt();

                                System.out.print("Donner le taux horaire : ");
                                double tauxHoraire = scanner.nextDouble();

                                double montantBrut = nbHeures * tauxHoraire;
                                System.out.print("Donner le montant des taxes : ");
                                double taxes = scanner.nextDouble();

                                double montantNet = montantBrut - taxes;

                                // Créer la fiche de salaire avec un employé fictif pour le test
                                FicheSalaire ficheSalaire = new FicheSalaire(numFiche, new Date(), nbHeures, tauxHoraire, montantBrut, taxes, montantNet, new Employee(101, "Doe", "John", "123 Elm St"));
                                gestionSalaire.ajouterSalaire(ficheSalaire);
                                System.out.println("Fiche de salaire ajoutée avec succès.");
                                break;

                            case 2:
                                // Calculer le salaire brut total
                                double salaireBrutTotal = gestionSalaire.calculerSalaireBrut();
                                System.out.println("Le salaire brut total est : " + salaireBrutTotal);
                                break;

                            case 3:
                                // Calculer le salaire net
                                System.out.print("Donner le salaire brut : ");
                                double salaireBrut = scanner.nextDouble();

                                System.out.print("Donner le montant des taxes : ");
                                double montantTaxes = scanner.nextDouble();

                                double salaireNet = gestionSalaire.calculerSalaireNet(salaireBrut, montantTaxes);
                                System.out.println("Le salaire net est : " + salaireNet);
                                break;

                            case 4:
                                // Afficher une fiche de salaire
                                System.out.print("Donner le numéro de fiche à afficher : ");
                                int numFicheAfficher = scanner.nextInt();
                                gestionSalaire.afficherFicheSalaire(new FicheSalaire(numFicheAfficher, new Date(), 160, 20.0, 3200.0, 400.0, 2800.0, new Employee(101, "Doe", "John", "123 Elm St")));
                                break;

                            case 5:
                                // Retourner au menu principal
                                break;

                            default:
                                System.out.println("Option invalide.");
                                break;
                        }

                        // Sortir de la boucle des fiches de salaire si l'option 5 est choisie
                        if (choixSalaire == 5) break;
                    }
                    break;

                case 3:
                    // Quitter le programme
                    System.out.println("Merci d'avoir utilisé le programme. Au revoir !");
                    scanner.close();
                    return; // Sortir du programme

                default:
                    System.out.println("Option invalide.");
                    break;
            }
        }
    }
}
