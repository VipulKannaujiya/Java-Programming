package app;

public class LiteralsLab{
    public static void main(String[] args) {
        // Question 1
        int decVal = 42;
        int binVal = 0b101010;
        int octVal = 052;
        int hexVal = 0x2A;

        System.out.println("Decimal Value : " + decVal);
        System.out.println("Binary Value : " + binVal);
        System.out.println("Octal Value : " + octVal);
        System.out.println("Hexa-Decimal Value : " + hexVal);

        //Question 2
        long Bank_Balance = 100_000_000L;
        System.out.println("My Future Bank Balance : " + Bank_Balance);


        float GST_Rate = 18.5f;
        double tax = Bank_Balance * (GST_Rate / 100);
        System.out.println("Total Tax On Bank Balance : " + tax);

        //Question 3
        System.out.println("Path: \"C:\\Java\\JDK-24\"\n \tStatus: Verified");
    }
}