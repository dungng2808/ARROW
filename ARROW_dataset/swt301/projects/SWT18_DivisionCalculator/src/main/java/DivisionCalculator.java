public class DivisionCalculator {
    public static int divideAndRound(int dividend, int divisor) {
        if (divisor == 0) {
            throw new IllegalArgumentException("Divisor cannot be zero.");
        }
        int result = dividend / divisor;
        if (result < 0) {
            if (dividend % divisor != 0) {
                result--;
            }
        } else if (result > 0) {
            if (dividend % divisor != 0) {
                result++;
            }
        }
        return result;
    }
}
