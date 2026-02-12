public class Course {

    static int maxCapacity = 100;
    String courseName;
    int enrollments;
    String[] enrolledStudents;


    Course(String courseName) {
        this.courseName = courseName;
        this.enrollments = 0;
        this.enrolledStudents = new String[maxCapacity];
    }

    static void setMaxCapacity(int maxCapacity) {
        Course.maxCapacity = maxCapacity;
    }

    void enrollStudent(String studentName) {
        enrolledStudents[enrollments++] = studentName;
        System.out.println(studentName + ", you have successfully enrolled for the " + this.courseName + " course");
    }

    void unenrollStudent(String studentName) {
        String[] temp = new String[enrollments];
        int j = 0;
        for (int i = 0; i < enrollments; i++) {
            if (enrolledStudents[i] != studentName) {
                temp[j++] = studentName;
            }
        }
        enrollments--;
        System.out.println("\n" + studentName + ", You have successfully unenrolled from  the " + courseName + " course");
    }

    public static void main(String[] args) {
        Course java = new Course("Java");
        java.enrollStudent("Amaresh");
        java.enrollStudent("Samar");
        java.enrollStudent("Abhinav");

        Course python = new Course("Python");
        python.enrollStudent("Vikash");
        python.enrollStudent("Amar");
        python.enrollStudent("Amitesh");

        java.unenrollStudent("Samar");
        python.unenrollStudent("Amar");
        python.unenrollStudent("vikash");

//        Course go = new Course("Go");
//        go = null;
//        System.gc();
    }

//    @Override
//     protected void finalize() {
//        System.out.println("Finalize is called");
//    }
}