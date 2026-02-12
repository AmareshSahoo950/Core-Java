package Challenges;

public class PalindromeUsingRecursion {
    public static void main(String[] args) {
        System.out.print("Palindrome using recursion : ");
        String word = (Utility.userStringInput()).trim();
        boolean result = false;

        String n = "Madam";
        String str = n.substring(1, n.length() - 1);
        System.out.println(str);

        result = palindromeChecker(word, 0);
//        result = isPalindrome(word);

        System.out.println((result) ? "Its a palindrome String" : "Its not a palindrome String");

    }

    public static boolean palindromeChecker(String word, int position) {
        if (position == word.length() / 2) {
            return true;
        }

        if (word.charAt(position) == word.charAt(word.length() - position - 1)) {
            return palindromeChecker(word, position + 1);
        }
        return false;
    }


    //or sir logic
//-----------------------------------------------------------------------------------
    public static boolean isPalindrome(String word) {
        if (word.length() <= 1) {
            return true;
        }

        if (word.charAt(0) != word.charAt(word.length() - 1)) {
            return false;
        }

        String newWord = word.substring(1, word.length() - 1);
        return isPalindrome(newWord);
    }
//----------------------------------------------------------------------------------
}
