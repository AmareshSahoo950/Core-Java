package Challenges;

import java.util.Scanner;

public class StringConcatenation {

    public static void main(String[] args) {
//Way 1
        Scanner input = new Scanner(System.in);
        System.out.print("Enter first words  : ");
        String word = input.next();
        System.out.print("Enter second words  : ");
        word+=" " + input.next();

        System.out.printf("The word is %S.", word);
        System.out.println();


//Way 2
        String firstName = "Amaresh";
        String lastName = "Sahoo";

        String fullName = firstName.concat(" ").concat(lastName).toUpperCase();
        String fullName2 = firstName.concat(" "+lastName).toUpperCase();
        System.out.println(fullName);
        System.out.println(fullName2);



    }
}
