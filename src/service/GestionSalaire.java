package src.service;


import src.database.SalaireList;
import src.modules.FicheSalaire;

public class GestionSalaire implements InterfaceGestionSalaire {
    private SalaireList salaireList;

    public GestionSalaire() {
        salaireList=new SalaireList();
    }

    @Override
    public boolean ajouterSalaire(FicheSalaire fs) {
        salaireList.add(fs);
        System.out.println("Fiche de salaire ajoutée : " + fs);
        return true;
    }
    @Override
    public double calculerSalaireBrut() {
        double salaireBrutTotal = 0;
        for (FicheSalaire fiche : salaireList.getSalaireList()) {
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
        salaireList.display();

    }
}
