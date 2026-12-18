import java.util.logging.Logger;

public class SimpleCalculator {
    public static int performOperation(int num1, int num2, String operation) {
        Logger logger = Logger.getLogger(SimpleCalculator.class.getName());
        int result = 0;
        if (operation == null) {
            logger.warning("Error: Operation cannot be null.");
            return result;
        }
        switch (operation) {
            case "addition":
                result = num1 + num2;
                logger.info("Performed addition: " + num1 + " + " + num2 + " = " + result);
                return result;
            case "subtraction":
                result = num1 - num2;
                logger.info("Performed subtraction: " + num1 + " - " + num2 + " = " + result);
                return result;
            case "multiplication":
                result = num1 * num2;
                logger.info("Performed multiplication: " + num1 + " * " + num2 + " = " + result);
                return result;
            case "division":
                if (num2 != 0) {
                    result = num1 / num2;
                    logger.info("Performed division: " + num1 + " / " + num2 + " = " + result);
                }
                logger.warning("Error: Division by zero is not allowed.");
                return result;
            default:
                logger.warning("Error: Unsupported operation ");
                return result;
        }
    }
}
