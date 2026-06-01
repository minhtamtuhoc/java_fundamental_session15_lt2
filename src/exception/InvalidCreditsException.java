package exception;

public class InvalidCreditsException extends Exception {

    public InvalidCreditsException(String message) {
        super(message);
    }

    public static void validate(int credits) throws InvalidCreditsException {
        if (credits < 0 || credits > 10) {
            throw new InvalidCreditsException("Credits không hợp lệ (0 - 10)");
        }
    }
}
