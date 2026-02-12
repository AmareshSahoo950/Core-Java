package RootChallengePack.bank;

class BankAccount {
    private long accountNumber;
    private String accountHolderName;
    private double balance;

    public BankAccount(long accountNumber, String accountHolderName) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid input.");
        } else {
            balance += amount;
            System.out.println("Balance Added Successfully.");
            System.out.printf("Your account balance is : %f %n", balance);
        }
    }

    void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid Input.");
        } else if (balance >= amount) {
            balance -= amount;
            System.out.printf("Your account balance is : %f%n", balance);
        } else {
            System.out.println("Insufficient balance.");
        }
    }
}
