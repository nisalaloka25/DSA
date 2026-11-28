/*
 * Concept: Recursive calculation of rabbit pair growth over n months (Fibonacci recurrence).
 * Recurrence: F(n) = F(n-1) + F(n-2) with Base Cases: F(1) = 1, F(2) = 1
 * Time Complexity: O(2^n) exponential tree recursion
 * Space Complexity: O(n) call stack depth
 */

public class RabbitProblem {

    // Recursive calculation of rabbit pairs after n months
    public static long countRabbitPairs(int n) {
        if (n <= 0) {
            throw new IllegalArgumentException("Months must be positive.");
        }
        // Base Cases: F(1) = 1, F(2) = 1
        if (n == 1 || n == 2) {
            return 1;
        }
        // Recursive Case
        return countRabbitPairs(n - 1) + countRabbitPairs(n - 2);
    }

    public static void main(String[] args) {
        int months = 12; // 1 year -> F(12) = 144
        System.out.println("Rabbit pairs after " + months + " months: " + countRabbitPairs(months));
    }
}
