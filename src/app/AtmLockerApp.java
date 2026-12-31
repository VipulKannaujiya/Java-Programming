package app;
import java.util.Scanner;
class AtmAccount{
    private int PIN;
    private double balance;

    AtmAccount(int PIN, double balance){
        setPIN(PIN);
        setBalance(balance);
    }

    // Setter
    public void setPIN(int pin){
        if (pin >= 1000 && pin <= 9999) {
            this.PIN = pin;
        } else {
            throw new IllegalArgumentException("Enter 4 digit PIN.");
        }
    }
    public void setBalance(double amount){
        if (amount > 0) {
            this.balance += amount;
        } else {
            throw new IllegalArgumentException("Amount Can't Be Negative.");
        }
    }

    public void withdraw(double amount, int pin){
        if (pin == PIN) {
            if (amount <= balance) {
                balance -= amount;
                System.out.println("Withdraw Successful, Remaining Balance : " + balance);
            } else {
                throw new IllegalArgumentException("Insufficient Balance in Your Account!!");
            }
        } else {
            throw new IllegalArgumentException("Wrong Pin, Please Try Again.");
        }
    }
}

class AtmLockerApp{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Set Your Atm PIN : ");
        int pin = input.nextInt();
        System.out.println("Enter Some Amount in your ATM Account : ");
        double balance = input.nextDouble();
        System.out.println("Enter Amount to Withdraw Money : ");
        double withdrawAmount = input.nextDouble();
        System.out.println("Enter Your ATM PIN : ");
        int userPin = input.nextInt();
        try {
            AtmAccount user1 = new AtmAccount(pin, balance);
            user1.withdraw(withdrawAmount, userPin);
        } catch (IllegalArgumentException e) {
            System.out.println("Message : " + e.getMessage());
        }
        input.close();
    }
}