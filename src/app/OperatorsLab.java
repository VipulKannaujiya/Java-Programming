package app;

public class OperatorsLab{
    public static void main(String[] args) {
        // Question no. 1
        int TotalSecond = 3675;
        int hours = TotalSecond / 3600;
        int minutes = TotalSecond % 3600;
        minutes /= 60;
        int remainingseconds = (TotalSecond % 3600) % 60;
        System.out.println(hours + " Hour, " + minutes + " Minute, " + remainingseconds + " Second");

        // Question no. 2
        int a = 10;
        int b = a++ + ++a;
        System.out.println("a = " + a + "b = " + b);

        // Question no. 3
        int age = 20;
        boolean hadID = true;
        String Final_Permit = (age >= 20 && hadID) ? "Entry Allowed" : "Entry Denied";
        System.out.println("Final Permission Of Club : " + Final_Permit);
    }
}