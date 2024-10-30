package src.modules;

public class Employee {
    private int matrucule ;
    private String nom;
    private String prenom;
    private String addresse;


    public Employee(int matrucule, String nom, String prenom, String addresse) {
        this.matrucule = matrucule;
        this.nom = nom;
        this.prenom = prenom;
        this.addresse = addresse;
    }

    public int getMatrucule() {
        return matrucule;
    }

    public void setMatrucule(int matrucule) {
        this.matrucule = matrucule;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getAddresse() {
        return addresse;
    }

    public void setAddresse(String addresse) {
        this.addresse = addresse;
    }

    public String toString() {
        return "Employee{" +
                "matricule=" + matrucule +
                ", nom='" + nom + '\'' +
                ", prenom='" + prenom + '\'' +
                ", adresse='" + addresse + '\'' +
                '}';
    }

}
