package Challenges;

import java.util.Comparator;
import java.util.PriorityQueue;

class StudentPriorityQueue {

    public static void main(String[] args) {
        PriorityQueue<Student> studentQueue = new PriorityQueue<>(new Comparator<Student>() {
            @Override
            public int compare(Student o1, Student o2) {
                return o1.getGrade() - o2.getGrade();
            }
        });

        studentQueue.offer(new Student("Amaresh", 'A'));
        studentQueue.offer(new Student("Amar", 'B'));
        studentQueue.offer(new Student("Manoj", 'C'));
        studentQueue.offer(new Student("Shyam", 'B'));
        studentQueue.offer(new Student("Mohan", 'C'));

        //Checking the values by printing it directly.
        System.out.printf("Queue is : %s\n", studentQueue);

        //To fetch updated value use poll()
        System.out.println("Queue is :");
        System.out.printf(" %s\n", studentQueue.poll());
        System.out.printf(" %s\n", studentQueue.poll());
        System.out.printf(" %s\n", studentQueue.poll());
        System.out.printf(" %s\n", studentQueue.poll());
        System.out.printf(" %s\n", studentQueue.poll());
    }


    private static class Student {
        private final String name;
        private final char grade;

        public Student(String name, char grade) {
            this.name = name;
            this.grade = grade;
        }

        public String getName() {
            return name;
        }

        public char getGrade() {
            return grade;
        }

        @Override
        public String toString() {
            return getName() + " : " + getGrade();
        }
    }

}
