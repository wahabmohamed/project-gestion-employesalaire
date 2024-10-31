package src.modules;

import java.util.Date;

public class FicheSalaire {
    private int numFiche;
    private Date dateFiche;
    private  int nbHeures;
    private double tauxHeure;
    private  double montantBrut;
    private  double taxes;
    private  double montantNet;

    private  Employee for_employee;


    public FicheSalaire(int numFiche, Date dateFiche, int nbHeures, double tauxHeure, double montantBrut, double taxes, double montantNet, Employee for_employee) {
        this.numFiche = numFiche;
        this.dateFiche = dateFiche;
        this.nbHeures = nbHeures;
        this.tauxHeure = tauxHeure;
        this.montantBrut = montantBrut;
        this.taxes = taxes;
        this.montantNet = montantNet;
        this.for_employee = for_employee;
    }

    public int getNumFiche() {
        return numFiche;
    }

    public void setNumFiche(int numFiche) {
        this.numFiche = numFiche;
    }

    public Date getDateFiche() {
        return dateFiche;
    }

    public void setDateFiche(Date dateFiche) {
        this.dateFiche = dateFiche;
    }

    public int getNbHeures() {
        return nbHeures;
    }

    public void setNbHeures(int nbHeures) {
        this.nbHeures = nbHeures;
    }

    public double getTauxHeure() {
        return tauxHeure;
    }

    public void setTauxHeure(double tauxHeure) {
        this.tauxHeure = tauxHeure;
    }

    public double getMontantBrut() {
        return montantBrut;
    }

    public void setMontantBrut(double montantBrut) {
        this.montantBrut = montantBrut;
    }

    public double getTaxes() {
        return taxes;
    }

    public void setTaxes(double taxes) {
        this.taxes = taxes;
    }

    public double getMontantNet() {
        return montantNet;
    }

    public void setMontantNet(double montantNet) {
        this.montantNet = montantNet;
    }

    public Employee getFor_employee() {
        return for_employee;
    }

    public void setFor_employee(Employee for_employee) {
        this.for_employee = for_employee;
    }

    @Override
    public String toString() {
        return "FicheSalaire{" +
                "numFiche=" + numFiche +
                ", dateFiche=" + dateFiche +
                ", nbHeures=" + nbHeures +
                ", tauxHeure=" + tauxHeure +
                ", montantBrut=" + montantBrut +
                ", taxes=" + taxes +
                ", montantNet=" + montantNet +
                ", for_employee=" + for_employee +
                '}';
    }
}
