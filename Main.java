import java.util.Scanner;
import java.util.zip.CRC32;

public static void main(String[] args) {

    Scanner s = new Scanner(System.in);
    Account account = new Account("9182009", "bun", 199.210);
    System.out.println("Hi, " + account.getAccountName() + " What would you like to do?" );
    System.out.println("A. Check Balance");
    System.out.println("B. Withdraw");
    System.out.println("C. Deposit");

    String answer = "";
        try {
            answer = s.nextLine().trim().toUpperCase();
        } catch (Exception e) {
            System.out.println("You have entered an invalid character, please try again.");
        }

        switch (answer) {
            case "A":
                account.checkBalance();
                break;
            case "B":
                    System.out.print("Amount to withdraw: ");
                break;
            case "C":
                System.out.print("Enter Amount: ");
                double depositedBalance = Double.parseDouble(s.nextLine());
                account.deposit();
                break;
            case "D":
                System.out.print("You have terminated the process.");
                break;
        }
    }
