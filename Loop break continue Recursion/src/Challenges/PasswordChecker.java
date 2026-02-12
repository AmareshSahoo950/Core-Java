package Challenges;

public class PasswordChecker {
    public static void main(String[] args) {
        String original = "Bablu@123";
        String password;

        do {
            System.out.print("Enter your password : ");
            password = Utility.userStringInput();
        } while (!password.equals(original));

        System.out.println("User Verified");
    }
}
