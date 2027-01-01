package app;

interface Payable{
    void withdraw(double amount);
}

abstract class Account implements Payable{
    private String holderName;
    private double balance;

    Account(String holderName, double balance){
        this.holderName = holderName;
        this.balance = balance;
        }
    protected void setBalance(double balance) {
        this.balance = balance;
    }
    public double getBalance() {
        return balance;
    }
    public void deposit(double amount){
        if (amount > 0) {
            System.out.println("Account Holder Name : " + holderName);
            System.out.println("✅deposit Successful....");
            System.out.println("Current Balance : " + (balance + amount));
            this.balance += amount;
        } else {
            throw new IllegalArgumentException("Please Enter Valid Amount.");
        }
    }

    abstract void showAccountType();
}

class CreatorAccount extends Account{
    private int totalVideos;

    CreatorAccount(int totalVideos, String holderName, double balance){
        super(holderName, balance);
        this.totalVideos = totalVideos;
    }

    @Override
    public void withdraw(double amount){
        if (amount > 0 && amount < getBalance()) {
            System.out.println("✅ Withdraw Successful....");
            System.out.println("Remaining Balance : " + (getBalance() - amount));
            setBalance(getBalance() - amount);
        } else {
            throw new IllegalArgumentException("Please Enter Valid Amount.");
        }
    }

    @Override
    public void showAccountType(){
        System.out.println("Creator Account | Videos : " + totalVideos);
    }
}

class ProfileSystemApp{
    public static void main(String[] args) {
        CreatorAccount vipul = new CreatorAccount(444, "Vipul Kannaujiya", 5000);

        try {
            vipul.deposit(500);
            vipul.withdraw(2000);
            vipul.showAccountType();
            
        } catch (IllegalArgumentException e) {
            System.out.println("Message : " + e.getMessage());
        } finally {
            System.out.println("Transaction Check Completed...");
        }
    }
}