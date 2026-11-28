import java.util.Scanner;
import java.util.Random;

public class RandomPasswordGenerator {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        System.out.print("Enter desired password length: ");
        int length = sc.nextInt();
        sc.nextLine(); // clear buffer

        // Options for password components
        System.out.print("Include lowercase letters? (y/n): ");
        boolean includeLower = sc.next().equalsIgnoreCase("y");

        System.out.print("Include uppercase letters? (y/n): ");
        boolean includeUpper = sc.next().equalsIgnoreCase("y");

        System.out.print("Include numbers? (y/n): ");
        boolean includeNumbers = sc.next().equalsIgnoreCase("y");

        System.out.print("Include special characters? (y/n): ");
        boolean includeSpecial = sc.next().equalsIgnoreCase("y");

        // Character pools
        String lower = "abcdefghijklmnopqrstuvwxyz";
        String upper = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String numbers = "0123456789";
        String special = "!@#$%^&*()-_=+<>?/";

        // Build character set based on user choices
        StringBuilder charSet = new StringBuilder();

        if (includeLower) charSet.append(lower);
        if (includeUpper) charSet.append(upper);
        if (includeNumbers) charSet.append(numbers);
        if (includeSpecial) charSet.append(special);

        // If no option selected
        if (charSet.length() == 0) {
            System.out.println("No character types selected! Cannot generate password.");
            return;
        }

        // Generate password
        StringBuilder password = new StringBuilder();

        for (int i = 0; i < length; i++) {
            int index = random.nextInt(charSet.length());
            password.append(charSet.charAt(index));
        }

        System.out.println("Generated Password: " + password.toString());

        sc.close();
    }
}
