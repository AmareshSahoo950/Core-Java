package RootChallengePack.Employee;

public class EmployeeAccessTest {
    public static void main(String[] args) {
        Employee Amar = new Employee("Amar", 23, 25000);
        System.out.println(Amar.getEmployeeDetails());
        Amar.setName("Abhi");
        Amar.setAge(25);
        Amar.setSalary(34000);
        System.out.println(Amar.getEmployeeDetails());

    }
}
