package app;
import java.util.Scanner;
class Vehicle{
    String brand;
    private double Bikerent = 250.0;
    private double CarRent = 650.0;
    int days;

    Vehicle(String brand, int days){
        this.brand = brand;
        setDays(days);
    }

    // Setter
    public void setDays(int days){
        if (days <= 0) {
            throw new IllegalArgumentException("Days Can't Be Negative Or Zero.");
        } else {
            this.days = days;
        }
    }
    // Getter
    public String getBrand() {
        return brand;
    }
    public int getDays() {
        return days;
    }
    public double getBikerent() {
        return Bikerent;
    }
    public double getCarRent() {
        return CarRent;
    }

}

class Bike extends Vehicle{
    int engineCC = 100;
    boolean hasHelmet;
    Bike(String brand, int days, boolean hasHelmet){
        super(brand, days);
        this.hasHelmet = hasHelmet;
    }
    
    // Total Rent of Bike
    public void Bikerent(boolean hasHelmet){
        if (hasHelmet) {
            System.out.println("Bike Brand : " + getBrand());
            System.out.println("Bike Rent : Rs. 250/Day");
            System.out.println("Helmet Charge : Rs. 50");
            System.out.println("Engine CC : " + engineCC + "cc");
            System.out.println("Total Rent : " + ((getBikerent() * getDays()) + 50) + "Rs.");
        } else {
            throw new IllegalArgumentException("Sorry, We Can't Provide Bike Without Helmet.");
        }
    }
}

class Car extends Vehicle{
    int seat;
    boolean hasAc;

    Car(int seat, String brand, int days, boolean hasAc){
        super(brand, days);
        this.seat = seat;
        this.hasAc = hasAc;
    }

    // Total Rent of Car
    public void CarRent(int seat, boolean hasAc){
        if (hasAc) {
            System.out.println("Car Brand : " + getBrand());
            System.out.println("Car Rent : Rs. 650/Day");
            System.out.println("AC Charge : Rs. 150");
            System.out.println("No. of Seat : " + seat);
            System.out.println("Total Rent : " + ((getCarRent() * getDays()) + 150) + "Rs.");
        } else {
            System.out.println("Car Brand : " + getBrand());
            System.out.println("Car Rent : Rs. 650/Day");
            System.out.println("AC Charge : Rs. 0");
            System.out.println("No. of Seat : " + seat);
            System.out.println("Total Rent : " + (getCarRent() * getDays()) + "Rs.");
        }
    }
}

class VehicleRentalApp{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String bikeBrand = "Unknown";
        String carBrand = "Unknown";
        boolean helmet = false;
        boolean AC = false;
        int carSeat = 0;
        int rentDays = 0;
        System.out.println("Which Vehicle you want to rent(Bike/Car) : ");
        String VehicleType = input.next();
        if (VehicleType.equalsIgnoreCase("Bike")) {
            System.out.println("Enter Brand Of Bike(Splendor/Pulsar/Bullet) : ");
            bikeBrand = input.next();
            System.out.println("Do you want to take helmet for sefty(true/false) : ");
            helmet = input.nextBoolean();
            System.out.println("How Many Days to Take Bike :");
            rentDays = input.nextInt();
            try {
                Bike b1 = new Bike(bikeBrand, rentDays, helmet);
                b1.Bikerent(helmet);
            } catch (Exception e) {
                System.out.println("Failure Reason : " + e.getMessage());
            }
        } else if (VehicleType.equalsIgnoreCase("Car")) {
            System.out.println("Enter Brand Of Car(Rolls Royes/BMW/Mercedies) : ");
            carBrand = input.next();
            System.out.println("Do you want to take AC car(true/false) : ");
            AC = input.nextBoolean();
            System.out.println("How Many Seater Car for Rent : ");
            carSeat = input.nextInt();
            System.out.println("How Many Days to Take Car :");
            rentDays = input.nextInt();
            try {
                Car c1 = new Car(carSeat, carBrand, rentDays, AC);
                c1.CarRent(carSeat, AC);
            } catch (Exception e) {
                System.out.println("Failure Reason : " + e.getMessage());
            }
        } else {
            System.out.println("Please Try Again. (Bike/Car)....");
        }
        
        input.close();
    }
}