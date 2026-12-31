package app;

// Drill 20.1

class ExceptionLab{
    static void checkWithdraw(double balance, double amount){
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount should be greater than 0");
        } else if (amount > balance) {
            throw new IllegalArgumentException("Insufficient Balance!!!");
        } else {
            System.out.println("Withdraw sucessful! Ramaining Balance :  " + (balance - amount));
        }
    }
    public static void main(String[] args) {
        try {
            int div = 100/0;
            System.out.println("Result : " + div);
        } catch (ArithmeticException e) {
            System.out.println("Number can't divided by zero.");
        }

        try {
            //checkWithdraw(500, -100);
            checkWithdraw(500, 200);
        } catch (IllegalArgumentException e) {
            System.out.println("Message : " + e.getMessage());
        } finally{
            System.out.println("Transaction Check Completed....");
        }
    }
}