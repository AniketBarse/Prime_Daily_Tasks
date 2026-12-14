package taskprime;

public class Employee1 {
	
	int empId;
    String empName;
    double salary;

    // Constructor
    Employee1(int id, String name, double sal) {
        empId = id;
        empName = name;
        salary = sal;
    }

    // Method to display employee details
    void display() {
        System.out.println("Employee1 ID: " + empId);
        System.out.println("Employee1 Name: " + empName);
        System.out.println("Employee1 Salary: " + salary);
    }

    public static void main(String[] args) {

        // Creating object
        Employee1 e1 = new Employee1(101, "Aniket", 50000.0);

        // Calling method
        e1.display();
    }


}
