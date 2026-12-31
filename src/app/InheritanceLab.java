package app;

class Account{
    String holderName;
    double balance;

    Account(String holderName, double balance){
        this.holderName = holderName;
        setDeposite(balance);
    }

    //setter with validation
    void setDeposite(double balance){
        if (balance > 0) {
            this.balance += balance;
        } else{
            System.out.println("Invalid Amount, Please Enter Valid Amount(eg : 500Rs.)");
        }
    }
    // getter
    void showInfo(){
        System.out.println("Holder Name : " + holderName);
        System.out.println("Current Balance : " + balance);
    }
}


class SavingsAccount extends Account{
    double interestRate;

    SavingsAccount(String holderName, double balance, double interestRate){
        super(holderName, balance);
        this.interestRate = interestRate;
    }

    void addInterest(){
        balance += balance * (interestRate / 100);
    }

    @Override
    void showInfo(){
        super.showInfo();
        System.out.println("Interest Rate : " + interestRate);
    }
}

class InheritanceLab{
    public static void main(String[] args) {
        SavingsAccount acc1 = new SavingsAccount("Vipul", 10000000, 5);
        acc1.setDeposite(500);
        acc1.setDeposite(-500);
        acc1.showInfo();
        acc1.addInterest();
        acc1.showInfo();
    }
}