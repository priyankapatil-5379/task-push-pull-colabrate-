package loop;

public class Employee {
	    private int empId;
	    private String empName;
	    private double salary;
	    int age;

	    Employee(int empId, String empName, double salary) {
	        this.empId = empId;
	        this.empName = empName;
	        this.salary = salary;
	    }

	    static void displayEmployees(Employee[] employees) {
	    	System.out.println("Employee Details");
	        for (int i = 0; i < employees.length; i++) {
	            System.out.println(
	                employees[i].empId + " " +
	                employees[i].empName + " " +
	                employees[i].salary);
	        }
	    }

	    static void findHighEarners(Employee[] employees) {
	    	System.out.println("Employee Salary >=500000");
	        for (Employee e : employees) {
	            if (e.salary >= 50000) {
	                System.out.println(e.empId + " " + e.empName + " " + e.salary);
	            }
	        }
	    }

	    static void calculateTotalSalary(Employee[] employees) {
	        double total = 0;
	        int i = 0;
	        while (i < employees.length) {
	            total += employees[i].salary;
	            i++;
	        }
	        
	        System.out.println("Total Salary od all Employees: " + total);
	    }

	    static void searchEmployee(Employee[] employees, int id) {
	        int i = 0;
	        boolean found = false;

	        do {
	            if (employees[i].empId == id) {
	                System.out.println("Found: " +
	                    employees[i].empId + " " +
	                    employees[i].empName + " " +
	                    employees[i].salary);
	                found = true;
	                break;
	            }
	            i++;
	        } while (i < employees.length);

	        if (!found) {
	            System.out.println("Employee not found");
	        }
	    }
}
