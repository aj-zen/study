import java.util.Scanner;
public class Account {
    private String accountNumber;
    private String accountName;
    private double balance;

    Scanner s = new Scanner(System.in);

    public Account(String accountNumber, String accountName, double balance) {
        this.accountNumber = accountNumber;
        this.accountName = accountName;
        this.balance = balance;
    }

    String getAccountNumber() {
        return accountNumber;
    }

    String getAccountName() {
        return accountName;
    }
    
    double getBalance() {
        return balance;
    }

    void setBalance(double balance) {
        this.balance = balance;
    }

    public void checkBalance() {
        System.out.print(balance + "pesos");
    }

    public void deposit() {
        System.out.print("How much would you like to deposit: ");
        double depositedBalance = s.nextDouble();
        getBalance();
        balance = balance + depositedBalance;
        System.out.println("You now have:");
        checkBalance();
    }

    public void withdraw() {
        System.out.println("How much would you like to withdraw: ");
        try {
            double withdrawedBalance = s.nextDouble();
        } catch (java.lang.Exception e) {
            System.out.println("You cannot exceed your balance.");
        }
    }
}
