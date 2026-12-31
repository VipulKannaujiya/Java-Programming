package app;
import java.util.*;
abstract class CourseDetails{
    private String title;
    private int price;

    CourseDetails(String title, int price){
        this.title = title;
        setPrice(price);
    }

    // Setter
    public void setPrice(int price) {
        if (price <= 0) {
            throw new IllegalArgumentException("Price Can't Be Zero Or Negative.");
        } else {
            this.price = price;
        }
    }

    public int getPrice() {
        return price;
    }
    public String getTitle() {
        return title;
    }

    abstract void startCourse() throws InterruptedException;
}

class VideoCourse extends CourseDetails{

    VideoCourse(String title, int price){
        super(title, price);
    }

    @Override
    void startCourse() throws InterruptedException{
        System.out.print(getTitle() + " is loading...");
        Thread.sleep(2000);
        System.out.print("\nWait a few minute...");
        Thread.sleep(3000);
        System.out.print("\n" + getTitle() + " Is Playing...");
        Thread.sleep(5000);
        System.out.print("\nVideo Course is Completed Successfully!!");
    }
}

class LiveCourse extends CourseDetails{

    LiveCourse(String title, int price){
        super(title, price);
    }

    @Override
    void startCourse() throws InterruptedException{
        System.out.print(getTitle() + " is loading...");
        Thread.sleep(1000);
        System.out.print("\nWait a few minute...");
        Thread.sleep(3000);
        System.out.print("\n" + getTitle() + " is Live on Zoom");
        Thread.sleep(10000);
        System.out.print("\nLive Course is Completed Successfully!!");
    }
}

class CourseApp{
    public static void main(String[] args) throws InterruptedException {
        Scanner input = new Scanner(System.in);
        System.out.print("Which Course Do You Want To Learn : \n 1. Video Course. \n 2. Live Course. \n >>> Enter Here : ");
        int choice = input.nextInt();
        String CourseName;
        int CoursePrice;
        if (choice == 1) {
            System.out.println("Enter Your Video Course Name : ");
            CourseName = input.next();
            System.out.println("Enter Video Course Price : ");
            CoursePrice = input.nextInt();

            try {
            VideoCourse v1 = new VideoCourse(CourseName, CoursePrice);
            v1.startCourse();
            } catch (IllegalArgumentException e) {
                System.out.println("Message : " + e.getMessage());
            }
        } else if (choice == 2) {
            System.out.println("Enter Your Live Course Name : ");
            CourseName = input.next();
            System.out.println("Enter Live Course Price : ");
            CoursePrice = input.nextInt();
            try {
            LiveCourse l1 = new LiveCourse(CourseName, CoursePrice);
            l1.startCourse();
            } catch (IllegalArgumentException e) {
                System.out.println("Message : " + e.getMessage());
            }
        } else {
            System.out.println("Please Try Again.");
        }
        input.close();
    }
}