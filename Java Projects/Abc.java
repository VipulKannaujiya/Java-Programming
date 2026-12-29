class Abc
{
public static void main(String[] args)
{
    try
    { int rem = 10/ 5; // ArithmeticException (Division by Zero)
        System.out.println("Division: " + rem);
    }
    catch (ArithmeticException e)
    {
        System.out.println("Error: Cannot divide by zero!");
    }
    try
    {
        int num = Integer.parseInt("abc"); // NumberFormatException (Invalid input);
        System.out.println("Number: " + num);
    }
    catch (NumberFormatException e)
    {
        System.out.println("Error: Invalid input, cannot convert text to number!");
    }
}
}