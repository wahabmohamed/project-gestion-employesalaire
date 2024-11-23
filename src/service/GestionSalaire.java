package src.service;


import src.database.ConnectionDB;
import src.database.SalaireList;
import src.modules.FicheSalaire;

import java.sql.SQLException;

public class GestionSalaire implements InterfaceGestionSalaire {

//    private SalaireList salaireList;
    private ConnectionDB connectionDB;

    public GestionSalaire() {
        this.connectionDB = new ConnectionDB();
    }


    @Override
    public boolean ajouterSalaire(FicheSalaire fs) {
        try {
            connectionDB.add_salaire(fs);  // Appelle la méthode qui lance l'exception
            System.out.println("Fiche de salaire ajoutée : " + fs);
            return true;
        } catch (SQLException e) {
            // Gère l'exception si un problème se produit lors de l'ajout du salaire
            System.err.println("Erreur lors de l'ajout de la fiche salaire : " + e.getMessage());
            return false;
        }
    }

    @Override
    public double calculerSalaireBrut() {
        double salaireBrutTotal = 0;
        for (FicheSalaire fiche : connectionDB.getAllSalaire()) {
            salaireBrutTotal += fiche.getNbHeures() * fiche.getTauxHeure();
        }
        return salaireBrutTotal;
    }

    @Override
    public double calculerSalaireNet(double salaireBrut, double taxes) {
        return salaireBrut - taxes;
    }

    @Override
    public void afficherFicheSalaire() {
        System.out.println("Liste des salaires :");
        connectionDB.display_salaire();

    }
    @Override
    public java.util.List<FicheSalaire> getAllFichesSalaire() {
        return connectionDB.getAllSalaire();
    }
}
