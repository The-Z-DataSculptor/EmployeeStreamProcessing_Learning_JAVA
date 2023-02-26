import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

// Step 1: Create a simple class to represent an Employee
class Employee {
    private String name;
    private int age;
    private String department;
    private double salary;

    // Constructor to set up employee details
    public Employee(String name, int age, String department, double salary) {
        this.name = name;
        this.age = age;
        this.department = department;
        this.salary = salary;
    }

    // Basic getter methods to read the values
    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getDepartment() {
        return department;
    }

    public double getSalary() {
        return salary;
    }
}

public class Main {
    public static void main(String[] args) {
        
        // Step 2: Store the dataset in an ArrayList
        List<Employee> employeeList = new ArrayList<>();
        employeeList.add(new Employee("Alice", 25, "HR", 50000.0));
        employeeList.add(new Employee("Bob", 35, "IT", 75000.0));
        employeeList.add(new Employee("Charlie", 40, "IT", 80000.0));
        employeeList.add(new Employee("Diana", 28, "Marketing", 55000.0));
        employeeList.add(new Employee("Edward", 45, "Finance", 90000.0));

        // Step 3: Define a Function interface to combine Name and Department
        Function<Employee, String> makeLabelFunction = emp -> emp.getName() + " - " + emp.getDepartment();

        // Step 4: Use streams to make a new list of concatenated strings
        List<String> employeeLabels = employeeList.stream()
                .map(makeLabelFunction)
                .collect(Collectors.toList());

        System.out.println("--- Employee Labels (Name - Department) ---");
        for (String label : employeeLabels) {
            System.out.println(label);
        }

        // Step 5: Use built-in stream functions to find the average salary
        double averageSalary = employeeList.stream()
                .mapToDouble(emp -> emp.getSalary())
                .average()
                .orElse(0.0);

        System.out.println("\n--- Average Salary ---");
        System.out.println("Average Salary: $" + averageSalary);

        // Step 6: Filter employees older than 30 and get their labels
        List<String> olderEmployeeLabels = employeeList.stream()
                .filter(emp -> emp.getAge() > 30)
                .map(makeLabelFunction)
                .collect(Collectors.toList());

        System.out.println("\n--- Employees Older Than 30 ---");
        for (String label : olderEmployeeLabels) {
            System.out.println(label);
        }

        // ====================================================================
        // BONUS FEATURES (Additional Helpful Functionalities)
        // ====================================================================

        // Bonus Feature 1: Count total employees in a specific department (IT)
        long itCount = employeeList.stream()
                .filter(emp -> emp.getDepartment().equals("IT"))
                .count();

        System.out.println("\n--- Bonus 1: IT Department Count ---");
        System.out.println("Total IT Staff: " + itCount);

        // Bonus Feature 2: Find the employee with the highest salary
        double highestSalary = employeeList.stream()
                .mapToDouble(emp -> emp.getSalary())
                .max()
                .orElse(0.0);

        System.out.println("\n--- Bonus 2: Highest Salary ---");
        System.out.println("Highest Salary in Company: $" + highestSalary);
    }
}
