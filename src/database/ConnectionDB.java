package src.database;

import src.modules.Employee;
import src.modules.FicheSalaire;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ConnectionDB {
    private Connection myCnx;
    private String url = "jdbc:mysql://127.0.0.1:3306/gestion_employee";
    private String user = "root";
    private String password = "";

    public ConnectionDB() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            myCnx = DriverManager.getConnection(url, user, password);
            System.out.println("Connection succeeded");
        } catch (Exception e) {
            System.err.println("Connection error: " + e.getMessage());
        }
    }

    public boolean add(Employee employe) {
        String query = "INSERT INTO employee (matrucule, nom, prenom, addresse) VALUES (?, ?, ?, ?)";
        try (PreparedStatement stmt = myCnx.prepareStatement(query)) {
            stmt.setInt(1, employe.getMatrucule());
            stmt.setString(2, employe.getNom());
            stmt.setString(3, employe.getPrenom());
            stmt.setString(4, employe.getAddresse());
            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.err.println("Error adding employee: " + e.getMessage());
            return false;
        }
    }

    public boolean remove(int id) {
        String query = "DELETE FROM employee WHERE matrucule = ?";
        try (PreparedStatement stmt = myCnx.prepareStatement(query)) {
            stmt.setInt(1, id);
            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            System.err.println("Error removing employee: " + e.getMessage());
            return false;
        }
    }

    public List<Employee> getAllEmploye() {
        List<Employee> employeList = new ArrayList<>();
        String query = "SELECT * FROM employee";
        try (Statement stmt = myCnx.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            while (rs.next()) {
                Employee employe = new Employee(
                        rs.getInt("matrucule"),
                        rs.getString("nom"),
                        rs.getString("prenom"),
                        rs.getString("addresse")  // Corrected to match the column name
                );
                employeList.add(employe);
            }
        } catch (SQLException e) {
            System.err.println("Error fetching employees: " + e.getMessage());
        }
        return employeList;
    }

    public void display() {
        List<Employee> employes = getAllEmploye();
        for (Employee employe : employes) {
            System.out.println(employe);
        }
    }

    public boolean updateEmployee(Employee employe, int id) {
        String query = "UPDATE employee SET nom = ?, prenom = ?, addresse = ? WHERE matrucule = ?";
        try (PreparedStatement stmt = myCnx.prepareStatement(query)) {
            stmt.setString(1, employe.getNom());
            stmt.setString(2, employe.getPrenom());
            stmt.setString(3, employe.getAddresse());
            stmt.setInt(4, id);
            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            System.err.println("Error updating employee: " + e.getMessage());
            return false;
        }
    }

    // Method to add a new Fiche Salaire
    public boolean add_salaire(FicheSalaire ficheSalaire) throws SQLException {
        String query = "INSERT INTO salaire (numFiche, dateFiche, nbHeures, tauxHeure, montantBrut, taxes, montantNet, for_employee) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement stmt = myCnx.prepareStatement(query)) {
            stmt.setInt(1, ficheSalaire.getNumFiche());
            stmt.setDate(2, new java.sql.Date(ficheSalaire.getDateFiche().getTime()));
            stmt.setInt(3, ficheSalaire.getNbHeures());
            stmt.setDouble(4, ficheSalaire.getTauxHeure());
            stmt.setDouble(5, ficheSalaire.getMontantBrut());
            stmt.setDouble(6, ficheSalaire.getTaxes());
            stmt.setDouble(7, ficheSalaire.getMontantNet());
            stmt.setInt(8, ficheSalaire.getFor_employee());

            // Si l'insertion échoue, la SQLException sera levée ici
            int rowsAffected = stmt.executeUpdate();

            if (rowsAffected == 0) {
                throw new SQLException("Échec de l'ajout de la fiche de salaire.");
            }
            return true;
        } catch (SQLException e) {
            System.err.println("Error adding fiche salaire: " + e.getMessage());
            throw e;  // Relance l'exception pour que l'appelant puisse la gérer
        }
    }


    // Method to retrieve all Fiche Salaire records
    public List<FicheSalaire> getAllSalaire() {
        List<FicheSalaire> salaireList = new ArrayList<>();
        String query = "SELECT * FROM salaire";
        try (Statement stmt = myCnx.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            while (rs.next()) {
                FicheSalaire ficheSalaire = new FicheSalaire(
                        rs.getInt("numFiche"),
                        rs.getDate("dateFiche"),
                        rs.getInt("nbHeures"),
                        rs.getDouble("tauxHeure"),
                        rs.getDouble("montantBrut"),
                        rs.getDouble("taxes"),
                        rs.getDouble("montantNet"),
                        rs.getInt("for_employee")
                );
                salaireList.add(ficheSalaire);
            }
        } catch (SQLException e) {
            System.err.println("Error fetching fiches salaire: " + e.getMessage());
        }
        return salaireList;
    }

    // Method to display all Fiche Salaire records
    public void display_salaire() {
        List<FicheSalaire> fichesSalaire = getAllSalaire();
        for (FicheSalaire ficheSalaire : fichesSalaire) {
            System.out.println(ficheSalaire);
        }
    }




}
