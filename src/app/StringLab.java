package app;

public class StringLab{
    public static void main(String[] args) {
        // Question no. 1
        String s1 = "Java";
        String s2 = new String("Java");
        System.out.println("s1 == s2 : " + (s1==s2));
        System.out.println("s1.equals(s2) : " + s1.equals(s2));

        // Question no. 2
        String rawInput = " Vipul Chaudhary ";
        String[] parts = rawInput.trim().split(" ");
        System.out.println("Trim : " + rawInput.trim());
        System.out.println("UPPERCASE : " + rawInput.toUpperCase());
        System.out.println("First Name : " + parts[0]);
        System.out.println("Last Name : " + parts[1]);

        // Question no. 3
        String word = "madam";
        StringBuilder sb = new StringBuilder(word);
        sb.reverse();
        String finalsb = sb.toString();
        if (word.equals(finalsb)) {
            System.out.println("Word is Palindrome...........");
        } else{
            System.out.println("Word is not Palindrome.......");
        }
    }
}