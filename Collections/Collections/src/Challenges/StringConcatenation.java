package Challenges;

class StringConcatenation {

    public static void main(String[] args) {
        concatenateStrings("I", "am", "doing", "code", "the", "right", "way", ". ");
    }

    static void concatenateStrings(String... words){
        StringBuilder sentence = new StringBuilder();
        for (String word : words) {
        sentence.append(word).append(" ");
        }
        System.out.println(sentence.toString());
    }
}
