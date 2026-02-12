package Challenges;

public class Student {
        String name;
        int age;
        String rollNumber;
        String house;

    public Student(String name, int age, String house, String rollNumber) {
        this.name = name;
        this.age = age;
       this. house = house;
        this.rollNumber = rollNumber;
    }

    Student(){

        }

    @Override
    public String toString() {
        return "Student Details{name=" + name
                +", age=" + age
                +", Roll Number ="+ rollNumber
                +", House="+house
                +"}";
    }

    public static void main(String[] args) {
        Student Amaresh = new Student("Amaresh", 20, "20CSC009", "Shivaji");
        System.out.println(Amaresh);
    }

}
