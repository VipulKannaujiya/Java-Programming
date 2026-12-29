import java.util.Scanner;

class Account {
    private String accountNumber;
    private double balance;
    private boolean active; // ✅ Small letter convention

    // Balance Getter & Setter
    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        if (balance >= 0) { // ✅ 0 ko allow kiya
            this.balance = balance;
        } else {
            System.out.println("Error: Balance cannot be negative!");
        }
    }

    // Account Number Getter & Setter
    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        if (accountNumber != null && accountNumber.length() == 10) {
            this.accountNumber = accountNumber;
        } else {
            System.out.println("Error: Account number must be 10 digits long!");
        }
    }

    // Boolean Getter & Setter (Standard convention)
    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    // Business Logic Method
    public void updateAccountStatus() {
        if (accountNumber != null && balance > 0) {
            this.active = true;
            System.out.println("Account is active.");
        } else {
            this.active = false;
            System.out.println("Account is inactive.");
        }
    }
}

public class BankAccount {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Account a1 = new Account();

        System.out.print("Enter Your Account Number : ");
        String accno = input.next();

        System.out.print("Enter Balance : ");
        double bal = input.nextDouble();

        a1.setAccountNumber(accno);
        a1.setBalance(bal);
        a1.updateAccountStatus();

        // Standard Getters ka use
        System.out.println("\n--- Account Summary ---");
        System.out.println("Account No : " + a1.getAccountNumber());
        System.out.println("Balance    : " + a1.getBalance());
        System.out.println("Is Active? : " + a1.isActive());

        input.close();
    }
}