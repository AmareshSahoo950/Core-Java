public class Order_Of_Operation {
    public static void main(String[] args) {
        System.out.println(9+5-4+5-7); //Same order, the flow is from left to right.
        System.out.println(9/(3/3 + 2)); // First bracket gets priority then division.
        System.out.println(9/(3/3+(2-4)));//First inner bracket then outer bracket then division;
    }
}
