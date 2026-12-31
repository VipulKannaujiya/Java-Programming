package app;

public class AppRunner {
    public static void main(String[] args) {
        System.out.println("javac package compilation test successful!");
        System.out.println("==========================================");
        Greeter g = new Greeter();
        String message = g.getGreeting("Vipul");
        System.out.println(message);
    }
}