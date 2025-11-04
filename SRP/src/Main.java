public class Main {
    public static void main(String[] args) {
        EmployeeManager manager = new EmployeeManager();
        Hr myHR = new Hr();

        Employee employee = new Employee("John Doe", 1, 5000.00);
        Employee employee2 = new Employee("Jane Smith", 2, 7000.00);
        manager.addEmployee(employee);
        manager.addEmployee(employee2);
        myHR.generateReport(manager);
        //System.out.println(myHR.calculatePayroll(employee2));


    }
}
