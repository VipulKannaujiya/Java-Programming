package app;

import java.util.Scanner;

class Wallet{
    private String name;
    private double balance;

    Wallet(String name, double balance){
        this.name = name;
        setAddMoney(balance);
    }
    public void setAddMoney(double amount){
         if (amount <= 0) {
            throw new IllegalArgumentException("Please Enter Valid Amount.");
        } else {
            this.balance += amount;
        }
    }
    public String getName() {
        return name;
    }
    public double getBalance() {
        return balance;
    }

    public void mobileRecharge(double ramount){
        if (ramount <= 0) {
            throw new IllegalArgumentException("Recharge Amount Can't Negative");
        } else if (ramount > balance) {
            throw new IllegalArgumentException("Insufficient Amount in your Wallet.");
        } else {
            System.out.println(ramount + "Rs. Recharge Successful.");
            balance -= ramount;
            System.out.println("Your Remaining Balance : " + balance);
        }
    }
}

class RechargeApp{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Wallet u1 = new Wallet("Vipul", 5000);
        System.out.println("User Name : " + u1.getName());
        System.out.println("Balance : " + u1.getBalance());

        System.out.println("What do you want : \n1. Add Money in your Wallet. \n2. Recharge Now. \n>> Enter your choice : ");
        int choice = input.nextInt();
        try {
            switch (choice) {
                case 1:
                    System.out.println("Enter Amount : ");
                    double amount = input.nextDouble();
                    u1.setAddMoney(amount);
                    System.out.println("Updated Balance : " + u1.getBalance());
                    break;
                case 2:
                    System.out.println("Enter Recharge Amount : ");
                    double regAmount = input.nextDouble();
                    u1.mobileRecharge(regAmount);
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Message : " + e.getMessage());
        } finally {
            System.out.println("Recharge App Successfully Executed.");
        }
        input.close();
    }
}