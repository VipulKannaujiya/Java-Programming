package app;
import java.util.Arrays;
import java.util.Scanner;
public class ArraysLab {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // Question no. 1
        // int[] earning = {1200, 850, 2100, 1500, 950};
        // int sum = 0;
        // int max = earning[0];
        // for (int i : earning) {
        //     sum += i;
        //     if (max < i) {
        //         max = i;
        //     }
        // }
        // System.out.println("Total Sum Of Earning = " + sum);
        // System.out.println("Maximum Earning is " + max + "Rs.");
        // System.out.println("Original Array :- " + Arrays.toString(earning));
        // Arrays.sort(earning);
        // System.out.println("Sorted Array :- " + Arrays.toString(earning));


        // Drill 13.1
        int[] marks = {72, 88, 65, 94, 81};
        int max = Integer.MIN_VALUE;
        int secondmax = Integer.MIN_VALUE;
        int sum = 0;
        for (int i : marks) {
            sum += i;
            if (max < i) {
                secondmax = max;
                max = i;
            } else if (secondmax < i  && i != max) {
                secondmax = i;
            }
        }
        System.out.println("Maximum Marks is " + max);
        System.out.println("Second Maximum Marks is " + secondmax);
        System.out.println("Total sum of array = " + sum);
        double average = (double)sum / marks.length;
        System.out.println("Average = " + average + "%");

        // Drill 13.2
        int[] views = {120, 450, 120, 890, 120, 300};
        int target = 120;
        int count = 0;
        System.out.print("Found at index : ");
        for(int i = 0; i<views.length; i++){
            if (views[i] == target) {
                System.out.print(i + " ");
                count++;
            }
        }
        System.out.println();
        System.out.println("Total Count : " + count);


        // Drill 13.3
        int[] nums = {10, 20, 30, 40, 50, 60};
        System.out.println("Original Array : " + Arrays.toString(nums));
        int p = 0;
        int q = nums.length - 1;
        while (p < q) {
            int temp = nums[p];
            nums[p] = nums[q];
            nums[q] = temp;
            p++;
            q--;
        }
        System.out.println("Reversed Array : " + Arrays.toString(nums));

        // Drill 13.4
        int[][] channelviews = {
            {1500, 2200}, // DAY 1
            {1800, 2500}, // DAY 2
            {2100, 1900}  // DAY 3      
        };
        int grandTotal = 0;
        for (int i = 0; i < channelviews.length; i++) {
            int dayTotal = 0;
            for (int j = 0; j < channelviews[i].length; j++) {
                dayTotal += channelviews[i][j];
             }
            System.out.println("Day " + (i + 1) + " : " + dayTotal);
            grandTotal += dayTotal;
        }
        System.out.println("Grand Total = " + grandTotal);


        // Drill 13.5
        System.out.println("Enter the size of array : ");
        int ArrSize = input.nextInt(); // 5
        int[] UserArr = new int[ArrSize];
        for(int i=0; i<ArrSize; i++){
            System.out.println("Enter " + (i+1) + " Value : ");
            UserArr[i] = input.nextInt();
        }
        System.out.println("Your Final Array Is - " + Arrays.toString(UserArr));
        int[] backupArr = Arrays.copyOf(UserArr, ArrSize);
        System.out.println("Original(Backuped) Array : " + Arrays.toString(backupArr));
        Arrays.sort(UserArr);
        System.out.println("Sorted Array : " + Arrays.toString(UserArr));
        System.out.println("Both Are Equal?? :- " + Arrays.equals(UserArr, backupArr));
        input.close();
    }
}