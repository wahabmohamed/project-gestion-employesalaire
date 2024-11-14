package src.service;


import src.database.ConnectionDB;
import src.database.SalaireList;
import src.modules.FicheSalaire;

public class GestionSalaire implements InterfaceGestionSalaire {

//    private SalaireList salaireList;
    private ConnectionDB connectionDB;

    public GestionSalaire() {
        this.connectionDB = new ConnectionDB();
    }

    @Override
    public boolean ajouterSalaire(FicheSalaire fs) {
        connectionDB.add_salaire(fs);
        System.out.println("Fiche de salaire ajoutée : " + fs);
        return true;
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
}
