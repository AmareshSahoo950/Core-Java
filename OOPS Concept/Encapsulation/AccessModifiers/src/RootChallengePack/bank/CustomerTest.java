package RootChallengePack.bank;

public class CustomerTest {
    public static void main(String[] args) {
        BankAccount boi = new BankAccount(5503101104455l, "Rocky Bhai");

        boi.deposit(50000);
        boi.withdraw(2000);
        boi.deposit(-300);
        boi.withdraw(0);
        boi.withdraw(-5);
    }

}
