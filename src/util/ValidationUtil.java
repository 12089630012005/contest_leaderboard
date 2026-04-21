package util;

public class ValidationUtil {

    public static void validatePositive(int value, String field) {
        if (value <= 0)
            throw new RuntimeException("INVALID INPUT: " + field + " must be > 0");
    }

    public static void validateNotEmpty(String value, String field) {
        if (value == null || value.trim().isEmpty())
            throw new RuntimeException("INVALID INPUT: " + field + " cannot be empty");
    }
}
