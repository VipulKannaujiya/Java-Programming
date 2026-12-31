package app;

class UserAccount{
    private String username;
    private int age;
    private double balance;

    public UserAccount(String username, int age, double balance){
        this.username = username;
        setAge(age);
        setBalance(balance);
    }

    //Getter
    public String getUsername(){
        return this.username;
    }
    public int getAge(){
        return this.age;
    }
    public double getBalance(){
        return this.balance;
    }

    //Setter with validation
    public void setAge(int age){
        if (age >= 13 && age <= 120) {
            this.age = age;
        } else {
            System.out.println("Invalid Age....");
        }
    }
    public void setBalance(double balance){
        if (balance >= 0) {
            this.balance = balance;
        } else {
            System.out.println("Invalid Balance!");
        }
    }
}

class EncapsulationLab {
    public static void main(String[] args) {
        UserAccount u1 = new UserAccount("Vipul", 20, 1000000000);
        UserAccount u2 = new UserAccount("Vikash", 74, -280);
        UserAccount u3 = new UserAccount("Rahul", 863, 5000);
        System.out.println("User : " + u1.getUsername());
        System.out.println("Age : " + u1.getAge());
        System.out.println("Current Balance : " + u1.getBalance());

        System.out.println("User : " + u2.getUsername());
        System.out.println("Age : " + u2.getAge());
        System.out.println("Current Balance : " + u2.getBalance());

        System.out.println("User : " + u3.getUsername());
        System.out.println("Age : " + u3.getAge());
        System.out.println("Current Balance : " + u3.getBalance());
    }
}