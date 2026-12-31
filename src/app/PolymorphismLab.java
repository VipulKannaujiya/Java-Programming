package app;

abstract class Payment{
    double amount;

    Payment(double amount){
        this.amount = amount;
    }

    abstract void processPayment();

    void printReceipt(){
        System.out.println("Payment Receipt For Rs. " + amount);
    }
}

class UpiPayment extends Payment{

    UpiPayment(double amount){
        super(amount);
    }
    @Override
    public void processPayment(){
        System.out.println("Paid Rs. " + amount + " via UPI (Instant).");
    }
}

class CardPayment extends Payment{

    CardPayment(double amount){
        super(amount);
    }
    @Override
    public void  processPayment(){
        System.out.println("Paid Rs. " + amount + " via Credit/Debit Card.");
    }
}

class PolymorphismLab{
    public static void main(String[] args) {
        Payment[] payments = {
            new UpiPayment(500),
            new CardPayment(1500)
        };

        for(int i=0; i<payments.length; i++){
            payments[i].processPayment();
            payments[i].printReceipt();
        }
    }
}