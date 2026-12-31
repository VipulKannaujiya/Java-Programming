package app;

//Drill 18.2
//Parent Class
class Device{
    String brand;

    Device(String brand){
        this.brand = brand;
        System.out.println("Device Constructor Called : " + brand);
    }
}

//Child Class
class Laptop extends Device{
    String Model;

    Laptop(String brand, String Model){
        super(brand);
        this.Model = Model;
        System.out.println("Laptop Constructor Called : " + Model);
    }
}


//Drill 18.3
//Parent class
class Employee{
    String name;
    double salary;

    Employee(String name, double salary){
        this.name = name;
        this.salary =salary;
    }

    double calculateBonus(){
        return salary * 0.10;
    }
}

//Child class
class Manager extends Employee{
    Manager(String name, double salary){
        super(name, salary);
        System.out.println("Name : " + name);
        System.out.println("Salary : " + salary);
    }

    @Override
    double calculateBonus(){
        return super.calculateBonus() + 5000;
    }

    double calculateBonus(double extraPercent){
        return salary * (extraPercent / 100);
    }
}

//Drill 18.4
//Parent Class
class User{
    String username;

    User(String username){
        this.username = username;
    }

    void login(){
        System.out.println(username + " Logged in");
    }
}

//Child Class 1
class Creator extends User{
    int videos;

    Creator(String username, int videos){
        super(username);
        this.videos = videos;
    }

    void uploadVideo(){
        videos++;
        System.out.println(username + " Uploaded a video.");
        System.out.println("Total : " + videos + "Videos");
    }
}

class Admin extends User{
    Admin(String username){
        super(username);
    }

    void deleteUser(String target){
        System.out.println("Admin : " + username + " deleted user : " + target);
    }
}
class InheritanceMasterLab{
    public static void main(String[] args) {
        Laptop l1 = new Laptop("HP", "15-fd0xxx");
        Manager m1 = new Manager("Vipul", 50000);
        System.out.println("Calculated Bonus : " + m1.calculateBonus());
        System.out.println("Calculated Bonus(Manager) : " + m1.calculateBonus(15));
        Creator c1 = new Creator("Vipul", 440);
        Admin a1 = new Admin("Super Admin");
        c1.login();
        a1.login();
        c1.uploadVideo();
        c1.uploadVideo();
        a1.deleteUser("Vipul");
    }
}