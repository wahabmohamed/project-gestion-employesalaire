package src.service;

import src.database.ConnectionDB;
import src.modules.Employee;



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
        for (Employee employe : connectionDB.getAllEmploye()) {
            if (employe.getMatrucule() == id) {
                employe.setNom(newEmployeData.getNom());
                employe.setPrenom(newEmployeData.getPrenom());
                employe.setAddresse(newEmployeData.getAddresse());
                System.out.println("Employé avec ID " + id + " modifié.");
                return true;
            }
        }
        System.out.println("Employé avec ID " + id + " non trouvé pour modification.");
        return false;
    }

    @Override
    public void afficherEmployes() {
        System.out.println("Liste des employés :");
        connectionDB.display();
    }

}
