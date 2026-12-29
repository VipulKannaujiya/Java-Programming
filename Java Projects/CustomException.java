import java.util.Scanner;
import java.lang.Exception;
class MyException extends Exception{
    MyException(String message){
        super(message);
    }
}
public class CustomException{
    public static void main(String[] args) {
        // creating a custom exception class
        Scanner input = new Scanner(System.in);
        System.out.print("Enter Number One: ");
        int num1 = input.nextInt();
        System.out.print("Enter Number Two: ");
        int num2 = input.nextInt();
        int div;
        try{
            if(num2 == 0 ){
                throw new MyException(" Second number cannot be zero.");
            }
            div = num1 / num2;
            System.out.println("Division: " + div);
        }
        catch(MyException e){
            System.out.println("Caught the exception");
            System.out.println("Error: " + e.getMessage());
        }
        System.out.println("Program Finished Normally.");
    }
}
