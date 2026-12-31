package app;
import java.util.Arrays;
import java.util.Scanner;
public class MethodsDrillLab{
    // Drill 15.2
    static int findMax(int[] arr){
        int max = arr[0];
        for(int i=0; i<arr.length; i++){
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        return max;
    }

    static double calculateAverage(int[] arr){
        double sum = 0;
        for(int i=0; i<arr.length; i++){
            sum += arr[i];
        }
        double avg = sum / arr.length;
        return avg;
    }


    // Drill 15.3
    static void formatInfo(String name){
        System.out.println("Your Name is : " + name);
    }
    static void formatInfo(String name, int age){
        System.out.println("Name : " + name);
        System.out.println("Age : " + age);
    }
    static void formatInfo(String name, int age, String city){
        System.out.println("Name : " + name);
        System.out.println("Age : " + age);
        System.out.println("City : " + city);
    }

    
    // Drill 15.4
    static int sumUpTo(int n){
        if (n <= 1) {
            return n;
        } else{
            return n + sumUpTo(n-1);
        }
    }


    // Drill 15.5
    static void countVowels(String text) {
        int vowelCount = 0;
        char[] vowels = {'a', 'e', 'i', 'o', 'u'};
        StringBuilder foundVowels = new StringBuilder();
        String cleanText = text.toLowerCase().trim();

        for (int i = 0; i < cleanText.length(); i++) {
            char ch = cleanText.charAt(i);
            for (int j = 0; j < vowels.length; j++) {
                if (ch == vowels[j]) {
                    vowelCount++;
                    foundVowels.append(ch).append(" ");
                }
            }
        }
        System.out.println("Total Vowels : " + vowelCount);
        System.out.println("Vowels in your text : " + foundVowels.toString().trim());
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Drill 15.2
        int[] scores = {75, 88, 92, 64, 81};
        int ResultMax = findMax(scores);
        System.out.println("Maximum Number Of Array : " + ResultMax);
        double ResultAvg = calculateAverage(scores);
        System.out.println("Average Of Your Array : " + ResultAvg);

        // Drill 15.3
        System.out.println("Enter Your Name : ");
        String name = input.next();
        formatInfo(name);

        System.out.println("Enter Your Name & Age : ");
        String name2 = input.next();
        int age = input.nextInt();
        formatInfo(name2, age);

        System.out.println("Enter Your Name, Age & City : ");
        String name3 = input.next();
        int age2 = input.nextInt();
        String city = input.next();
        formatInfo(name3, age2, city);

        // Drill 15.4
        System.out.println("Enter Any Number : ");
        int num = input.nextInt();
        int naturalSum = sumUpTo(num);
        System.out.println("Natural Sum Of " + num + " : " + naturalSum);

        // Drill 15.5
        System.out.println("Enter Any Text to find out Vowels : ");
        String text = input.nextLine();
        countVowels(text);

        input.close();
    }
}