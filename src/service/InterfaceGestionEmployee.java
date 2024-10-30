package src.service;

import src.modules.Employee;

public interface InterfaceGestionEmployee {
    boolean ajouterEmploye(Employee employe);
    boolean supprimerEmploye(int id);
    boolean chercherEmployee(int id);
    boolean chercherEmployee(String nom);
    boolean modifierEmployee(Employee e ,int id);
    void afficherEmployes();




}
