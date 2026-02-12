package Challenges;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public class UniqueCharacterOfAString {

    public static void main(String[] args) {
        String str = "I love India";
        System.out.println(characterFetcher(str));
    }

    static int characterFetcher(String str) {
        Set<Character> set = new HashSet<>();
//        for (int i = 0; i < str.length(); i++){
//            set.add(str.charAt(i));
//        }

        //or
        for (char ch : str.toUpperCase().toCharArray()) {
            set.add(ch);
        }

        return set.size();
    }

}
