package app;
import java.util.Scanner;


public class MethodsLab{
    // Simple Method
    static boolean isEven(int num){
            if(num % 2 == 0){
                return true;
            } else{
                return false;
            }
        }
    
    // Method Overloading
    static double area(double radius){
        return (3.14 * (radius * radius));
    }
    static double area(double width, double length){
        return (width * length);
    }

    // Recursion
    static int factorial(int n){
        if (n <= 1) {
            return 1;
        } else{
            return n * factorial(n - 1);
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // Simple Method
        System.out.println("Enter Value To check your is Even or Odd : ");
        int n = input.nextInt();
        boolean result = isEven(n);
        System.out.println("Result\n 1. True - Even \n 2. False - Odd \n Your Result : " + result);

        // Method Overloading
        System.out.println("Enter the Radius of Circle : ");
        double radius = input.nextDouble();
        double AreaOfCircle = area(radius);
        System.out.println("Area of Circle : " + AreaOfCircle);
        //-----------------------------------------------
        System.out.println("Enter the width of rectangle : ");
        double width = input.nextDouble();
        System.out.println("Enter the length of rectangle : ");
        double length = input.nextDouble();
        double AreaOfRectangle = area(width, length);
        System.out.println("Area Of Rectangle : " + AreaOfRectangle);

        // Recursion
        System.out.println("Enter the number to know factorial : ");
        int num = input.nextInt();
        int factorial = factorial(num);
        System.out.println("Factorial Of " + num + " is " + factorial);
        input.close();
    }
}