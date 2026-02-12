package Challenges;

public class ArrayToString {
    public static void main(String[] args) {
        String[] arr = new String[]{
           "This", "is", "the", "best", "and", "most", "detailed", "course", "in", "java", "available", "on", "the", "internet."
        };
        StringBuilder sb = new StringBuilder();

        for (String str : arr){
            sb.append(str).append(" ");
        }

        System.out.println(sb);
    }
}
