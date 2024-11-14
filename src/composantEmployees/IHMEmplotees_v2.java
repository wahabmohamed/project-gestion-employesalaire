package src.composantEmployees;

import src.database.EmployesList;
import src.modules.Employee;
import src.service.GestionEmployee;
import src.service.InterfaceGestionEmployee;

import java.util.Scanner;

public class IHMEmplotees_v2 {
    private  InterfaceGestionEmployee gestionEmployeeInterface;
    private final Scanner scanner;

    public IHMEmplotees_v2() {
        this.scanner = new Scanner(System.in);
        this.gestionEmployeeInterface = new GestionEmployee(new EmployesList());
    }

    public void menu() {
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
            scanner.nextLine(); // Consume newline

            switch (choix) {
                case 1:
                    ajouterEmploye();
                    break;
                case 2:
                    supprimerEmploye();
                    break;
                case 3:
                    chercherEmployeParID();
                    break;
                case 4:
                    chercherEmployeParNom();
                    break;
                case 5:
                    modifierEmploye();
                    break;
                case 6:
                    gestionEmployeeInterface.afficherEmployes();
                    break;
                case 7:
                    System.out.println("Retour au menu principal.");
                    return; // Exit the employee management menu
                default:
                    System.out.println("Option invalide. Veuillez réessayer.");
                    break;
            }
        } }


        private void ajouterEmploye() {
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
            gestionEmployeeInterface.ajouterEmploye(employe);
            System.out.println("Employé ajouté avec succès.");
        }

        private void supprimerEmploye() {
            System.out.print("Donner l'ID de l'employé à supprimer : ");
            int idSupprimer = scanner.nextInt();
            scanner.nextLine();
            if (gestionEmployeeInterface.supprimerEmploye(idSupprimer)) {
                System.out.println("Employé supprimé avec succès.");
            } else {
                System.out.println("Employé non trouvé.");
            }
        }

        private void chercherEmployeParID() {
            System.out.print("Donner l'ID de l'employé à chercher : ");
            int idChercher = scanner.nextInt();
            scanner.nextLine();
            if (gestionEmployeeInterface.chercherEmployee(idChercher)) {
                System.out.println("Employé trouvé.");
            } else {
                System.out.println("Employé non trouvé.");
            }
        }

        private void chercherEmployeParNom() {
            System.out.print("Donner le nom de l'employé à chercher : ");
            String nomChercher = scanner.nextLine();
            if (gestionEmployeeInterface.chercherEmployee(nomChercher)) {
                System.out.println("Employé trouvé.");
            } else {
                System.out.println("Employé non trouvé.");
            }
        }

        private void modifierEmploye() {
            System.out.print("Donner l'ID de l'employé à modifier : ");
            int idModifier = scanner.nextInt();
            scanner.nextLine();

            System.out.print("Donner le nouveau prénom : ");
            String nouveauPrenom = scanner.nextLine();

            System.out.print("Donner le nouveau nom : ");
            String nouveauNom = scanner.nextLine();

            System.out.print("Donner la nouvelle adresse : ");
            String nouvelleAdresse = scanner.nextLine();

            Employee employeModifie = new Employee(idModifier, nouveauNom, nouveauPrenom, nouvelleAdresse);
            if (gestionEmployeeInterface.modifierEmployee(employeModifie, idModifier)) {
                System.out.println("Employé modifié avec succès.");
            } else {
                System.out.println("Modification échouée.");
            }
        }





}
