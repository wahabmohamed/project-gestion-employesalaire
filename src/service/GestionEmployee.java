package src.service;

import src.modules.Employee;
import src.database.EmployesList;


public class GestionEmployee implements InterfaceGestionEmployee {
    private EmployesList employeList;

    public GestionEmployee(EmployesList employeList) {
        this.employeList = employeList;
    }
    @Override
    public boolean ajouterEmploye(Employee employe) {
            employeList.add(employe);
            System.out.println("Employé ajouté : " + employe);
            return true;

    }

    @Override
    public boolean supprimerEmploye(int id) {
        boolean isRemoved = employeList.remove(id);
        if (isRemoved) {
            System.out.println("Employé avec ID " + id + " supprimé.");
            return true;
        } else {
            System.out.println("Employé avec ID " + id + " non trouvé.");
            return false;
        }
    }

    @Override
    public boolean chercherEmployee(int id) {
        for (Employee employe : employeList.getEmployeList()) {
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
        for (Employee employe : employeList.getEmployeList()) {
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
        for (Employee employe : employeList.getEmployeList()) {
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
        employeList.display();
    }

}
