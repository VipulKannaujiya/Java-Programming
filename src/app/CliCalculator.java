package app;

public class CliCalculator {
    public static void main(String[] args) {

        if (args.length != 3) {
            System.out.println("Usage : java -cp bin app.CliCalculator <value> <operator> <value1>");
            return;
        }            
        try {
            double value = Double.parseDouble(args[0]);
            String operator = args[1];
            double value1 = Double.parseDouble(args[2]);

            double result;
            switch (operator) {
                case "+":
                    result = value + value1;
                    break;
                case "-":
                    result = value - value1;
                    break;
                case "x":
                    result = value * value1;
                    break;
                case "X":
                    result = value * value1;
                    break;
                case "*":
                    result = value * value1;
                    break;
                case "/":
                    if (value1 == 0) {
                        System.out.println("Error : Can't Divide By Zero");
                        return;
                    }
                    result = value / value1;
                    break;
                default:
                    System.out.println("Invalid operator! Use +, -, x, or /");
                    return;
            }

            System.out.println("Result: " + value + " " + operator + " " + value1 + " = " + result);
        } catch (NumberFormatException e) {
            System.out.println("Please Enter Numeric values Only.....");
        }
    }
}
