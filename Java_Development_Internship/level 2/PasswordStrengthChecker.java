import java.util.Scanner;

public class PasswordStrengthChecker {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your password: ");
        String password = sc.nextLine();

        checkPasswordStrength(password);
    }

    public static void checkPasswordStrength(String password) {

        boolean hasUpper = false, hasLower = false;
        boolean hasDigit = false, hasSpecial = false;

        // Check each character
        for (char ch : password.toCharArray()) {
            if (Character.isUpperCase(ch)) hasUpper = true;
            else if (Character.isLowerCase(ch)) hasLower = true;
            else if (Character.isDigit(ch)) hasDigit = true;
            else hasSpecial = true;
        }

        System.out.println("\n--- Password Analysis ---");

        System.out.println("Minimum Length (8): " + (password.length() >= 8 ? "OK" : "Too Short"));
        System.out.println("Contains Uppercase Letter: " + (hasUpper ? "OK" : "Missing"));
        System.out.println("Contains Lowercase Letter: " + (hasLower ? "OK" : "Missing"));
        System.out.println("Contains Number: " + (hasDigit ? "OK" : "Missing"));
        System.out.println("Contains Special Character: " + (hasSpecial ? "OK" : "Missing"));

        // Determine strength
        int score = 0;
        if (password.length() >= 8) score++;
        if (hasUpper) score++;
        if (hasLower) score++;
        if (hasDigit) score++;
        if (hasSpecial) score++;

        System.out.println("\nPassword Strength: ");

        if (score == 5)
            System.out.println("Strong Password");
        else if (score >= 3)
            System.out.println("Medium Password");
        else
            System.out.println("Weak Password");
    }
}
