package app;

/**
 * Provides basic mathematical operations.
 * <p>
 * Example Usage : {@code Math m = new Math(); m.multiply(10, 5);}
 * </p>
 * 
 * @author Vipul kannaujiya
 * @version 2.0
 * @since 2026-12-07
 */

public class Math{


/**
 * Constructs a new Math instance.
 */
public Math() {
}

/**
 * 
 * Multiplies two non-negative integers.
 * @param a first non-negative integer
 * @param b second non-negative integer
 * @return multiplication of a and b.
 * @throws IllegalArgumentException if a or b is negative.
 */

public int multiply(int a, int b){
    if (a < 0 || b < 0) {
        throw new IllegalArgumentException("Values can't be negative");
    }
    return a * b;
}
}