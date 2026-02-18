package util;

public class ValidationUtil {
    public static boolean isValidDeposit(double amount) {
        return amount >= 500;
    }

    public static boolean isValidPin(int pin) {
        return pin >= 1000 && pin <= 9999;
    }

    public static boolean isValidAadhaar(String aadhaar) {
    return aadhaar.matches("\\d{12}");
    }

    public static boolean isValidPan(String pan) {
    return pan.matches("[A-Z]{5}[0-9]{4}[A-Z]{1}");
    }

    public static boolean isValidMobile(String mobile) {
    return mobile.matches("\\d{10}");
    }

    public static boolean isStrongPassword(String password) {
    return password.length() >= 8;
    }




}
