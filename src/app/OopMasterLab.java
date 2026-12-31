package app;

// Drill 16.2
class Book{
    String title;
    String author;
    double price;
    Book(String title){
        this.title = title;
        this.author = "Unknown";
        this.price = 0.0;
    }
    Book(String title, String author, double price){
        this.title = title;
        this.author = author;
        this.price = price;
    }

    void showDetails(){
        System.out.println("Title of Book : " + this.title);
        System.out.println("Book Author : " + this.author);
        System.out.println("Price of Book : " + this.price);
    }

}

// Drill 16.3
class BankAccount{
    String holderName;
    double balance;

    BankAccount(){
        this.holderName = "Unknown";
        this.balance = 0.0;
    }
    BankAccount(String holderName, double balance){
        this.holderName = holderName;
        this.balance = balance;
    }

    void deposite(double amount){
        this.balance += amount;
        System.out.println("Your Current Balance : " + this.balance + "Rs.");
    }
    void withdraw(double amount){
        if (amount <= balance) {
            this.balance -= amount;
            System.out.println("Withdraw Successfull....");
            System.out.println("Your Current Balance : " + balance + "Rs.");

        } else{
            System.out.println("Insufficient Balance!!");
        }
    }
}
class OopMasterLab{
    public static void main(String[] args) {
        // Drill 16.2
        Book b1 = new Book("Time Management");
        Book b2 = new Book("Psychology Of Money", "Vipul Chaudhary", 299);
        b1.showDetails();
        b2.showDetails();

        // Drill 16.3
        BankAccount a1 = new BankAccount();
        BankAccount a2 = new BankAccount("Vipul Kannaujiya", 500);
        a2.deposite(200);
        a2.withdraw(700);
        a2.withdraw(100);

        // Drill 16.4
        Student[] students = {
            new Student("Vipul Kannaujia", 95),
            new Student("Aman", 38),
            new Student("Aditya", 92)
        };

        Student topper = students[0];
        for(int i=0; i<students.length; i++){
            students[i].display();

            if (students[i].marks > topper.marks) {
                topper = students[i];
            }
        }
        System.out.println("Topper Name : " + topper.name + " with " + topper.marks + " marks ");
    }
}