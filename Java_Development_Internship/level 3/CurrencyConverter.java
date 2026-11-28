import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import org.json.JSONObject;
import java.util.Scanner;

public class CurrencyConverter {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Currency Converter ===");

        System.out.print("Enter base currency (e.g., USD): ");
        String base = sc.next().toUpperCase();

        System.out.print("Enter target currency (e.g., INR): ");
        String target = sc.next().toUpperCase();

        System.out.print("Enter amount: ");
        double amount = sc.nextDouble();

        try {
            double rate = getExchangeRate(base, target);
            double converted = amount * rate;

            System.out.println("\nCurrent Rate: 1 " + base + " = " + rate + " " + target);
            System.out.println("Converted Amount: " + converted + " " + target);

        } catch (Exception e) {
            System.out.println("Error fetching exchange rate: " + e.getMessage());
        }

        sc.close();
    }

    public static double getExchangeRate(String base, String target) throws Exception {

        String apiUrl = "https://api.exchangerate.host/latest?base=" + base + "&symbols=" + target;

        URL url = new URL("https://open.er-api.com/v6/latest/" + base);

        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("GET");

        BufferedReader reader = new BufferedReader(
                new InputStreamReader(conn.getInputStream()));

        String line;
        StringBuilder response = new StringBuilder();

        while ((line = reader.readLine()) != null) {
            response.append(line);
        }

        reader.close();

        // Parse JSON
        JSONObject obj = new JSONObject(response.toString());
        JSONObject rates = obj.getJSONObject("rates");

        return rates.getDouble(target);
    }
}
