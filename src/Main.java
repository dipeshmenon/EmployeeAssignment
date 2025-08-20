import java.util.*;
import java.util.stream.Collectors;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        List<Employee> employees = Arrays.asList(
                new Employee(1, "Dipesh", "GET", 60000),
                new Employee(2, "Menon", "HR", 45000),
                new Employee(3, "Deepika", "Finance", 70000),
                new Employee(4, "Uday", "IT", 40000),
                new Employee(5, "Bindu", "Sales", 80000)
        );


        List<Employee> aboveFifty = employees.stream()
                .filter(e -> e.getSalary() > 50000)
                .collect(Collectors.toList());
        System.out.println("Employees who have a salsry above 50k: " + aboveFifty);


        List<String> uppercase = employees.stream()
                .map(e -> e.getName().toUpperCase())
                .collect(Collectors.toList());
        System.out.println("Employees names in uppercase: " + uppercase);

        Map<String, List<Employee>> dept = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment));
        System.out.println("Employees by department: " + dept);


        List<Employee> descSalary = employees.stream()
                .sorted(Comparator.comparingDouble(Employee::getSalary).reversed())
                .collect(Collectors.toList());
        System.out.println("Employees sorted with descending salary: " + descSalary);


        double average = employees.stream()
                .collect(Collectors.averagingDouble(Employee::getSalary));
        System.out.println("Average salary of employees: " + average);



        BonusCalculator bonusCalculator = salary -> salary * 1.10;

        System.out.println("Bonus salaries: ");
        employees.forEach(e -> {
            double updatedSalary = bonusCalculator.calculate(e.getSalary());
            System.out.println(e.getName() + " - updated salary: " + updatedSalary);
        });
    }
}
