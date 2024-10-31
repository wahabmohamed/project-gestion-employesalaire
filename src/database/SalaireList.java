package src.database;

import src.modules.Employee;
import src.modules.FicheSalaire;
import src.database.EmployesList;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class SalaireList {
    private List<FicheSalaire> salaireList;

    public SalaireList() {


        salaireList = new ArrayList<>();
        EmployesList employesList = new EmployesList();
        List<Employee> employeList = employesList.getEmployeList();


        salaireList.add(new FicheSalaire(1001, new Date(), 160, 20.0, 3200.0, 400.0, 2800.0, employeList.get(0))); // John Doe
        salaireList.add(new FicheSalaire(1002, new Date(), 170, 22.5, 3825.0, 450.0, 3375.0, employeList.get(1))); // Jane Smith
        salaireList.add(new FicheSalaire(1003, new Date(), 150, 18.0, 2700.0, 300.0, 2400.0, employeList.get(2))); // Mike Brown
    }

    // Méthode pour ajouter une nouvelle FicheSalaire
    public void add(FicheSalaire ficheSalaire) {
        salaireList.add(ficheSalaire);
    }

    // Méthode pour supprimer une FicheSalaire par numFiche
    public boolean remove(int numFiche) {
        for (FicheSalaire fiche : salaireList) {
            if (fiche.getNumFiche() == numFiche) {
                salaireList.remove(fiche);
                return true;
            }
        }
        return false;
    }

    // Méthode pour afficher toutes les fiches de salaire
    public void display() {
        for (FicheSalaire fiche : salaireList) {
            System.out.println(fiche);
        }
    }

    public List<FicheSalaire> getSalaireList() {
        return salaireList;
    }


}
