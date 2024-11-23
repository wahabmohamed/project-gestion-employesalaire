package src.service;

import src.modules.FicheSalaire;


public interface InterfaceGestionSalaire {


    boolean ajouterSalaire(FicheSalaire fs);
    double calculerSalaireBrut( );

    double calculerSalaireNet(double salaireBrut, double taxes);



    void afficherFicheSalaire();

    java.util.List<FicheSalaire> getAllFichesSalaire();

}
