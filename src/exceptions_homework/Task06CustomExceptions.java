package exceptions_homework;

public class Task06CustomExceptions {
    public static void main(String[] args) {
        int[] examples = {-1, 0, 101};

        for (int number : examples) {
            try {
                checkNumber(number);
            } catch (NegativeNumberException | ZeroNumberException | TooLargeNumberException exception) {
                System.out.println(exception.getMessage());
            }
        }
    }

    private static void checkNumber(int number)
            throws NegativeNumberException, ZeroNumberException, TooLargeNumberException {
        if (number < 0) {
            throw new NegativeNumberException("The number is negative.");
        }
        if (number == 0) {
            throw new ZeroNumberException("The number is zero.");
        }
        if (number > 100) {
            throw new TooLargeNumberException("The number is greater than 100.");
        }
    }

    private static class NegativeNumberException extends Exception {
        NegativeNumberException(String message) {
            super(message);
        }
    }

    private static class ZeroNumberException extends Exception {
        ZeroNumberException(String message) {
            super(message);
        }
    }

    private static class TooLargeNumberException extends Exception {
        TooLargeNumberException(String message) {
            super(message);
        }
    }
}
