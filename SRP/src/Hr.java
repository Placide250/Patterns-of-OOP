public class Hr {
    public double calculatePayroll(Employee employee) {
        return employee.salary * (1 + Employee.BONUS_PERCENTAGE);
    }

    public void generateReport(EmployeeManager myEmployeeManager) {
        System.out.println("Generating employee report...");

        double salaryTotal = 0;
        for (Employee employee : myEmployeeManager.getEmployees()) {
            System.out.println(
                    "Name: " + employee.name + ", ID: " + employee.id + ", Salary: " + calculatePayroll(employee));
            salaryTotal += calculatePayroll(employee);
        }

        System.out.println("Total salary: " + salaryTotal);
        System.out.println("Report generated.");
    }
}
