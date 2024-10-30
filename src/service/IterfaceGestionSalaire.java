package src.service;

import src.modules.FicheSalaire;


public interface IterfaceGestionSalaire {


    boolean ajouterSalaire(FicheSalaire fs);
    double calculerSalaireBrut( );

    double calculerSalaireNet(double salaireBrut, double taxes);


    void afficherFicheSalaire(FicheSalaire ficheSalaire);




}
