import java.io.*;
import java.util.Scanner;

public class FileEncryptDecrypt {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("==== File Encryption / Decryption ====");
        System.out.println("1. Encrypt a File");
        System.out.println("2. Decrypt a File");
        System.out.print("Choose an option (1/2): ");
        int choice = sc.nextInt();
        sc.nextLine(); // consume leftover newline

        System.out.print("Enter input file path: ");
        String inputPath = sc.nextLine();

        System.out.print("Enter output file path: ");
        String outputPath = sc.nextLine();

        System.out.print("Enter shift key (e.g., 3): ");
        int key = sc.nextInt();

        if (choice == 1) {
            processFile(inputPath, outputPath, key, true);
            System.out.println("\nFile successfully ENCRYPTED!");
        } else if (choice == 2) {
            processFile(inputPath, outputPath, key, false);
            System.out.println("\nFile successfully DECRYPTED!");
        } else {
            System.out.println("Invalid choice!");
        }
    }

    // Function to process file
    public static void processFile(String inputPath, String outputPath, int key, boolean encrypt) {
        try {
            BufferedReader reader = new BufferedReader(new FileReader(inputPath));
            BufferedWriter writer = new BufferedWriter(new FileWriter(outputPath));

            int c;
            while ((c = reader.read()) != -1) {
                if (encrypt)
                    writer.write(c + key); // encryption by shifting ASCII value
                else
                    writer.write(c - key); // decryption
            }

            reader.close();
            writer.close();

        } catch (IOException e) {
            System.out.println("Error processing file: " + e.getMessage());
        }
    }
}
