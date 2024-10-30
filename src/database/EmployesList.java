package src.database;
import src.modules.Employee;

import java.util.ArrayList;
import java.util.List;


public class EmployesList {
    private List<Employee> employeList;

    public EmployesList() {
        employeList = new ArrayList<>();
        employeList.add(new Employee(101, "Doe", "John", "123 Elm St"));
        employeList.add(new Employee(102, "Smith", "Jane", "456 Oak St"));
        employeList.add(new Employee(103, "Brown", "Mike", "789 Pine St"));
    }



    public void add(Employee employe) {
        employeList.add(employe);
    }


    public boolean remove(int id) {
        for (Employee employe : employeList) {
            if (employe.getMatrucule() == id) {
                employeList.remove(employe);
                return true;
            }
        }
        return false;
    }


    public void display() {
        for (Employee employe : employeList) {
            System.out.println(employe);
        }
    }

    public List<Employee> getEmployeList() {
        return employeList;
    }


}
