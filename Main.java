import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

class Employee {
    private String name;
    private int age;
    private String department;
    private double salary;

    public Employee(String name, int age, String department, double salary) {
        this.name = name;
        this.age = age;
        this.department = department;
        this.salary = salary;
    }

    public String getName() { return name; }
    public int getAge() { return age; }
    public String getDepartment() { return department; }
    public double getSalary() { return salary; }
}

public class Main {
    public static void main(String[] args) {
        List<Employee> employeeList = new ArrayList<>();
        employeeList.add(new Employee("Alice", 25, "HR", 50000.0));
        employeeList.add(new Employee("Bob", 35, "IT", 75000.0));
        employeeList.add(new Employee("Charlie", 40, "IT", 80000.0));
        employeeList.add(new Employee("Diana", 28, "Marketing", 55000.0));
        employeeList.add(new Employee("Edward", 45, "Finance", 90000.0));

        Function<Employee, String> makeLabelFunction = emp -> emp.getName() + " - " + emp.getDepartment();

        List<String> employeeLabels = employeeList.stream()
                .map(makeLabelFunction)
                .collect(Collectors.toList());

        System.out.println("--- Employee Labels (Name - Department) ---");
        for (String label : employeeLabels) {
            System.out.println(label);
        }

        double averageSalary = employeeList.stream()
                .mapToDouble(emp -> emp.getSalary())
                .average()
                .orElse(0.0);

        System.out.println("\n--- Average Salary ---");
        System.out.println("Average Salary: $" + averageSalary);

        List<String> olderEmployeeLabels = employeeList.stream()
                .filter(emp -> emp.getAge() > 30)
                .map(makeLabelFunction)
                .collect(Collectors.toList());

        System.out.println("\n--- Employees Older Than 30 ---");
        for (String label : olderEmployeeLabels) {
            System.out.println(label);
        }
    }
}
