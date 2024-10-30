package src.service;


import src.database.SalaireList;
import src.modules.FicheSalaire;

public class GestionSalaire implements IterfaceGestionSalaire {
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
    public void afficherFicheSalaire(FicheSalaire ficheSalaire) {
        System.out.println("Fiche de salaire : ");
        System.out.println("Numéro Fiche : " + ficheSalaire.getNumFiche());
        System.out.println("Date Fiche : " + ficheSalaire.getDateFiche());
        System.out.println("Nombre d'heures : " + ficheSalaire.getNbHeures());
        System.out.println("Taux horaire : " + ficheSalaire.getTauxHeure());
        System.out.println("Montant Brut : " + ficheSalaire.getMontantBrut());
        System.out.println("Taxes : " + ficheSalaire.getTaxes());
        System.out.println("Montant Net : " + ficheSalaire.getMontantNet());
        System.out.println("Employé : " + ficheSalaire.getFor_employee().getNom());
    }
}
