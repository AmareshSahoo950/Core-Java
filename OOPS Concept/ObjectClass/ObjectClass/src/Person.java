import java.util.Objects;

public class Person {

    private String name;
    private int rollNo;

    public Person(String name, int rollNo) {
        this.name = name;
        this.rollNo = rollNo;
    }

    //This is our overridden equals().
//    @Override
//    public boolean equals(Object obj) {
//        if (!(obj instanceof Person)) return false;
//
//        Person per = (Person) obj;
//
//        return per.name.equals(name) && per.rollNo == rollNo;
//    }

    //Generating overridden equals and hashcode methods


    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Person person = (Person) o;
        return rollNo == person.rollNo && Objects.equals(name, person.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, rollNo);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getRollNo() {
        return rollNo;
    }

    public void setRollNo(int rollNo) {
        this.rollNo = rollNo;
    }

    @Override
    public String toString() {
        final StringBuffer sb = new StringBuffer("Person{");
        sb.append("name='").append(name).append('\'');
        sb.append(", rollNo=").append(rollNo);
        sb.append('}');
        return sb.toString();
    }

}
