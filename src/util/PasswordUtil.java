package util;

public class PasswordUtil {

    public static String hashPassword(String password) {
        return Integer.toString(password.hashCode());
    }

    public static boolean isStrongPassword(String password) {

        if (password.length() < 8) return false;

        boolean upper=false, lower=false, digit=false, special=false;

        for(char c : password.toCharArray()) {
            if(Character.isUpperCase(c)) upper=true;
            else if(Character.isLowerCase(c)) lower=true;
            else if(Character.isDigit(c)) digit=true;
            else special=true;
        }

        return upper && lower && digit && special;
    }
}
