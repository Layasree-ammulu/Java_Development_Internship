import java.util.Scanner;

public class TemperatureConverter {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter temperature value: ");
        double value = sc.nextDouble();

        System.out.print("Enter unit (C for Celsius, F for Fahrenheit): ");
        char unit = sc.next().charAt(0);

        double converted;

        if (unit == 'C' || unit == 'c') {
            // Convert Celsius to Fahrenheit
            converted = (value * 9/5) + 32;
            System.out.println("Temperature in Fahrenheit: " + converted + " °F");
        }
        else if (unit == 'F' || unit == 'f') {
            // Convert Fahrenheit to Celsius
            converted = (value - 32) * 5/9;
            System.out.println("Temperature in Celsius: " + converted + " °C");
        }
        else {
            System.out.println("Invalid unit! Please enter C or F.");
        }

        sc.close();
    }
}
