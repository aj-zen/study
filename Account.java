public class Account {
    private String accountNumber;
    private String accountName;
    private double balance;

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
        System.out.print(balance);
    }
}
