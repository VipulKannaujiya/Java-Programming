package app;
public class PrimitivesLab {
    public static void main(String[] args) {
        // Question No. 1
        System.out.println("Max value of Byte = " + Byte.MAX_VALUE);
        System.out.println("Max value of Integer = " + Integer.MAX_VALUE);

        byte b = 127;
        System.out.println("Original b value = " + b);
        b = (byte) + (b + 1);
        System.out.println("After Overflow b value = " + b);

        // Question No. 2
        double ExactBill = 1499.85;
        int bill = (int) ExactBill;
        double orgbill = bill;
        System.out.println("Exact Bill = " + ExactBill);
        System.out.println("bill = " + bill);
        System.out.println("orgbill = " + orgbill);
        System.out.println("First :- " + 5/2);
        System.out.println("First :- " + 5.0/2);

        // Question No. 3
        char rupee = '\u20B9';
        System.out.println("Amount : " + rupee + "500");
    }
}
