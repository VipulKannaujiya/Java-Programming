package app;
interface PaymentRule{
    public void pay(String paymentID, int amount);
}

class UpiPayment implements PaymentRule{
    protected String upiID;

    UpiPayment(String upiID){
        setUPIID(upiID);
    }

    public void setUPIID(String upiID) {
        this.upiID = upiID;
    }
    
    @Override
    public void pay(String upiid, int amount){
        if (upiID.equalsIgnoreCase(upiid)) {
            if (amount <= 0) {
                throw new IllegalArgumentException("YOU CAN'T WITHDRAW NEGATIVE/ZERO AMOUNT.");
            } else {
                System.out.println(amount + " Rs. Paid Successfully✅");
                System.out.println("UPI ID : " + upiid);
            }
        } else {
            throw new IllegalArgumentException("NOT MATCHED..❌");
        }
    }
}

class CreditCardPayment implements PaymentRule{
    protected String Card_Number;

    CreditCardPayment(String Card_Number){
        setCARDNUMBER(Card_Number);
    }

    public void setCARDNUMBER(String card_Number) {
        if (String.valueOf(card_Number).length() == 12) {
            this.Card_Number = card_Number;
        } else {
            throw new IllegalArgumentException("CARD NUMBER SHOULD BE 12 DIGIT.");
        }
    }

    @Override
    public void pay(String card_number, int amount){
        if (Card_Number.equalsIgnoreCase(card_number)) {
            if (amount <= 0) {
                throw new IllegalArgumentException("YOU CAN'T WITHDRAW NEGATIVE/ZERO AMOUNT.");
            } else {
                System.out.println(amount + " Rs. Paid Successfully!✅");
                System.out.println("CARD NUMBER : " + card_number);
            }
        } else {
            throw new IllegalArgumentException("CARD NUMBER NOT MATCHED..❌");
        }
    }
}

class PaymentApp{
    public static void main(String[] args) {
        UpiPayment p1 = new UpiPayment("123456789@ptx");
        CreditCardPayment p2 = new CreditCardPayment("123456789843");

        try {
            System.out.println("UPI PAYMENT.......");
            p1.pay("123456789@ptx", 200);
            p1.pay("9876554321@ptx", 500);
        } catch (IllegalArgumentException e) {
            System.out.println("Message : " + e.getMessage());
        }
        try {
            System.out.println("CARD PAYMENT......");
            p2.pay("123456789843", 500);
            p2.pay("987634568745", 250);
        } catch (IllegalArgumentException e) {
            System.out.println("Message : " + e.getMessage());
        }
    }
}