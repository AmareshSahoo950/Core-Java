public class String_Builder {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder();

       int money = 1000000000;

        sb.append("Hello ").append("Amaresh ").append("To this ");
        sb.append("new World ").append("Your current balance is ").append(money);

        System.out.println(sb);

    }
}
