package src.service;

import src.modules.Employee;

import java.util.List;

public interface InterfaceGestionEmployee {
    boolean ajouterEmploye(Employee employe);
    boolean supprimerEmploye(int id);
    boolean chercherEmployee(int id);
    boolean chercherEmployee(String nom);
    boolean modifierEmployee(Employee e ,int id);
    void afficherEmployes();
    String getEmployesAsString();


    Employee chercherEmployeeById(int idChercher);

    List<Employee> chercherEmployeesByNom(String nomChercher);

    List<Employee> getAllEmployees();
}
