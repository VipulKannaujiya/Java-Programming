package app;
import java.util.Scanner;
public class ControlFlowLab {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // Question no. 1
            System.out.println("Enter Month Number(Between 1-12) : ");
            int month = input.nextInt();

            String Weather = switch(month){
                case 12, 1, 2 -> "Winter";
                case 3, 4, 5, 6 -> "Summer";
                case 7, 8, 9 -> "Monsoon";
                case 10, 11 -> "Autumn";
                default -> "Invalid Month";
            };
            System.out.println("Your Selected Month Weather is " + Weather);

        // Question no. 2
            for(int i = 1; i <=20; i++){
                if (i == 16) {
                    break;
                } else if (i % 3 == 0) {
                    continue;
                }
                System.out.print(i + " ");
            }
        // Question no. 3
            System.out.println("Enter Any Number of digit(eg: 98765) : ");
            int num = input.nextInt();
            int count = 0;
            while (num > 0 || num == 0) {
                num /= 10;
                count++;
            }
            System.out.println("Total Digits = " + count);
            input.close();
    }
}