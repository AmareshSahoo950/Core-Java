package Challenges;

public class ElementOccurrence {
    public static void main(String[] args) {
        int arr[] = Utility.userArrayInput();
        System.out.print("Enter an Element to Search : ");
        int targetElement = Utility.userNumInput();

        int count = 0;
        for (int num : arr) {
            if (num == targetElement) {
                count++;
            }
        }
        System.out.println("The total number of Occurrences of "+targetElement+" is : "+ count);

    }
}
