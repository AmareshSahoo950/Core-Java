package Challenges.EmployeeSalarySorting;

import java.lang.invoke.CallSite;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class SortingSalary {

    public static void main(String[] args) {

        List<Employee> employeeList = Arrays.asList(
                new Employee("Amaresh", 200000),
                new Employee("Abhinash", 230000),
                new Employee("Amar", 650000),
                new Employee("Ramesh", 1100000),
                new Employee("Abhi", 15000),
                new Employee("Suhani", 500000),
                new Employee("Ritesh", 50000)
        );

        employeeList.stream()
                .sorted((emp1, emp2) -> emp1.getSalary() - emp2.getSalary())
                .forEach(System.out::println);

        //Using compare method
        System.out.println("\nUsing Compare method ");
        employeeList.stream()
                .sorted((emp1, emp2) -> Integer.compare(emp1.getSalary(), emp2.getSalary()))
                .forEach(System.out::println);

        //using comparator:: comparingInt()
        System.out.println("\nUsing Comparator.comparingInt method ");
        employeeList.stream()
                .sorted(Comparator.comparingInt(Employee::getSalary))
                .forEach(System.out::println);

    }
}
