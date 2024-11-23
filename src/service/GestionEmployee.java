package src.service;

import src.database.ConnectionDB;
import src.modules.Employee;

import java.util.ArrayList;
import java.util.List;


public class GestionEmployee implements InterfaceGestionEmployee {
//      private EmployesList employeList;
    private ConnectionDB connectionDB;

    public GestionEmployee() {
        this.connectionDB = new ConnectionDB();
    }
    @Override
    public boolean ajouterEmploye(Employee employe) {
        boolean success = connectionDB.add(employe);
        if (success) {
            System.out.println("Employé ajouté : " + employe);
        }
        return success;
    }

    @Override
    public boolean supprimerEmploye(int id) {
        boolean isRemoved = connectionDB.remove(id);
        if (isRemoved) {
            System.out.println("Employé avec ID " + id + " supprimé.");
        } else {
            System.out.println("Employé avec ID " + id + " non trouvé.");
        }
        return isRemoved;
    }

    @Override
    public boolean chercherEmployee(int id) {
        for (Employee employe : connectionDB.getAllEmploye()) {
            if (employe.getMatrucule() == id) {
                System.out.println("Employé trouvé : " + employe);
                return true;
            }
        }
        System.out.println("Aucun employé avec l'ID " + id + " trouvé.");
        return false;
    }

    @Override
    public boolean chercherEmployee(String nom) {
        for (Employee employe : connectionDB.getAllEmploye()) {
            if (employe.getNom().equalsIgnoreCase(nom)) {
                System.out.println("Employé trouvé : " + employe);
                return true;
            }
        }
        System.out.println("Aucun employé avec le nom " + nom + " trouvé.");
        return false;
    }


    @Override
    public boolean modifierEmployee(Employee newEmployeData, int id) {
        // Mise à jour directement via ConnectionDB
        boolean success = connectionDB.updateEmployee(newEmployeData, id);
        if (success) {
            System.out.println("Employé avec ID " + id + " modifié dans la base de données.");
        } else {
            System.out.println("Échec de la modification pour l'ID " + id + ".");
        }
        return success;
    }

    @Override
    public void afficherEmployes() {
        System.out.println("Liste des employés :");
        connectionDB.display();
    }

    @Override
    public String getEmployesAsString() {
        List<Employee> employees = connectionDB.getAllEmploye();
        StringBuilder sb = new StringBuilder();

        if (((List<?>) employees).isEmpty()) {
            return "Aucun employé trouvé.";
        }

        sb.append("Liste des employés :\n");
        for (Employee emp : employees) {
            sb.append(String.format("Matricule: %d, Nom: %s, Prénom: %s, Adresse: %s\n",
                    emp.getMatrucule(), emp.getNom(), emp.getPrenom(), emp.getAddresse()));
        }

        return sb.toString();
    }
    @Override
    public Employee chercherEmployeeById(int id) {
        for (Employee employe : connectionDB.getAllEmploye()) {
            if (employe.getMatrucule() == id) {
                System.out.println("Employé trouvé : " + employe);
                return employe;
            }
        }
        System.out.println("Aucun employé avec l'ID " + id + " trouvé.");
        return null;
    }

    @Override
    public List<Employee> chercherEmployeesByNom(String nomChercher) {
        List<Employee> employesTrouves = new ArrayList<>();

        for (Employee employe : connectionDB.getAllEmploye()) {
            if (employe.getNom().equalsIgnoreCase(nomChercher)) {
                employesTrouves.add(employe);
            }
        }

        if (employesTrouves.isEmpty()) {
            System.out.println("Aucun employé trouvé avec le nom " + nomChercher + ".");
        } else {
            System.out.println(employesTrouves.size() + " employé(s) trouvé(s) avec le nom " + nomChercher + ".");
        }

        return employesTrouves;
    }

    @Override
    public List<Employee> getAllEmployees() {
        return connectionDB.getAllEmploye();
    }


}
