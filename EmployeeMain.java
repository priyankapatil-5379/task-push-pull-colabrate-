package loop;

public class EmployeeMain {
    public static void main(String[] args) {

        Employee[] employees = {
            new Employee(101, "Amit", 45000),
            new Employee(102, "Priya", 60000),
            new Employee(103, "Rahul", 52000),
            new Employee(104, "Neha", 30000)
        };

        Employee.displayEmployees(employees);
        Employee.findHighEarners(employees);
        Employee.calculateTotalSalary(employees);
        Employee.searchEmployee(employees, 103);
    }
}
