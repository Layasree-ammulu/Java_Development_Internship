import java.io.*;
import java.net.*;

/**
 * ChatClient - connects to server, sends username, and then allows sending/receiving messages.
 */
public class ChatClient {

    private String serverHost;
    private int serverPort;
    private Socket socket;
    private PrintWriter out;
    private BufferedReader in;
    private BufferedReader console;

    public ChatClient(String host, int port) {
        this.serverHost = host;
        this.serverPort = port;
    }

    public void start() {
        try {
            socket = new Socket(serverHost, serverPort);
            out = new PrintWriter(socket.getOutputStream(), true);
            in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            console = new BufferedReader(new InputStreamReader(System.in));

            // Expecting server to ask for username
            String serverLine = in.readLine();
            if ("ENTER_USERNAME".equals(serverLine)) {
                System.out.print("Enter username: ");
                String username = console.readLine();
                out.println(username);
            } else {
                System.out.println("Unexpected server response: " + serverLine);
                closeEverything();
                return;
            }

            // Read next server response (WELCOME or USERNAME_TAKEN)
            serverLine = in.readLine();
            if (serverLine != null && serverLine.startsWith("WELCOME ")) {
                System.out.println("Connected as " + serverLine.substring(8));
            } else if ("USERNAME_TAKEN".equals(serverLine)) {
                System.out.println("Username already taken. Exiting.");
                closeEverything();
                return;
            } else {
                System.out.println("Server: " + serverLine);
            }

            // Start a thread to read messages from server
            Thread readerThread = new Thread(this::readFromServer);
            readerThread.start();

            // Main thread: read user input and send to server
            System.out.println("Type messages and press Enter to send. Type /exit to quit.");
            String userInput;
            while ((userInput = console.readLine()) != null) {
                out.println(userInput);
                if (userInput.equalsIgnoreCase("/exit")) {
                    break;
                }
            }

            // Wait for reader thread to finish and then cleanup
            readerThread.join();
            closeEverything();

        } catch (IOException | InterruptedException e) {
            System.err.println("Client error: " + e.getMessage());
            closeEverything();
        }
    }

    private void readFromServer() {
        try {
            String line;
            while ((line = in.readLine()) != null) {
                if ("BYE".equals(line)) {
                    // server acknowledged exit
                    break;
                }
                System.out.println(line);
            }
        } catch (IOException ignored) {
        }
    }

    private void closeEverything() {
        try {
            if (console != null) console.close();
            if (out != null) out.close();
            if (in != null) in.close();
            if (socket != null && !socket.isClosed()) socket.close();
        } catch (IOException ignored) {}
        System.out.println("Disconnected.");
    }

    public static void main(String[] args) {
        String host = "localhost";
        int port = 12345;

        if (args.length >= 1) host = args[0];
        if (args.length >= 2) port = Integer.parseInt(args[1]);

        ChatClient client = new ChatClient(host, port);
        client.start();
    }
}
