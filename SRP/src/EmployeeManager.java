import java.util.List;
import java.util.ArrayList;



public class EmployeeManager {

    private List<Employee> employees = new ArrayList<>();

    public void addEmployee(Employee employee) {
        employees.add(employee);
        System.out.println("Employee with ID " + employee.id + " added to the database.");
    }

    public void removeEmployee(int id) {
        boolean removed = employees.removeIf(employee -> employee.id == id);
        if (removed) {
            System.out.println("Employee with ID " + id + " removed from the database.");
        } else {
            System.out.println("Employee with ID " + id + " not found in the database.");
        }
    }

    
    public List<Employee> getEmployees() {
        return employees;
    }


}
