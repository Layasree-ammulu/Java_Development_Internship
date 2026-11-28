import java.io.*;
import java.net.*;
import java.util.concurrent.*;
import java.util.*;

/**
 * ChatServer - accepts multiple clients and broadcasts messages to all.
 */
public class ChatServer {

    private static final int PORT = 12345;
    // Map username -> PrintWriter to send messages
    private static final ConcurrentHashMap<String, PrintWriter> clients = new ConcurrentHashMap<>();

    public static void main(String[] args) {
        System.out.println("Chat server starting on port " + PORT + " ...");
        ExecutorService pool = Executors.newCachedThreadPool();

        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            while (true) {
                Socket clientSocket = serverSocket.accept();
                pool.execute(new ClientHandler(clientSocket));
            }
        } catch (IOException e) {
            System.err.println("Server exception: " + e.getMessage());
            pool.shutdown();
        }
    }

    // Broadcast to all connected clients
    public static void broadcast(String message) {
        for (PrintWriter writer : clients.values()) {
            writer.println(message);
        }
    }

    // Remove a client from the map
    public static void removeClient(String username) {
        clients.remove(username);
        broadcast("[Server] " + username + " has left the chat.");
    }

    // Client handler inner class
    private static class ClientHandler implements Runnable {
        private Socket socket;
        private String username;
        private PrintWriter out;
        private BufferedReader in;

        ClientHandler(Socket socket) {
            this.socket = socket;
        }

        @Override
        public void run() {
            try {
                in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                out = new PrintWriter(socket.getOutputStream(), true);

                // Ask for a username
                out.println("ENTER_USERNAME");
                username = in.readLine();

                if (username == null || username.trim().isEmpty()) {
                    out.println("Invalid username. Connection closing.");
                    closeEverything();
                    return;
                }

                username = username.trim();

                // If username already exists, inform and close
                if (clients.putIfAbsent(username, out) != null) {
                    out.println("USERNAME_TAKEN");
                    closeEverything();
                    return;
                }

                out.println("WELCOME " + username);
                broadcast("[Server] " + username + " has joined the chat.");

                String clientMsg;
                while ((clientMsg = in.readLine()) != null) {
                    clientMsg = clientMsg.trim();
                    if (clientMsg.equalsIgnoreCase("/exit")) {
                        // Graceful disconnect
                        out.println("BYE");
                        break;
                    }
                    // Broadcast: username: message
                    broadcast(username + ": " + clientMsg);
                }

            } catch (IOException e) {
                // connection may be broken; fallthrough to cleanup
            } finally {
                closeEverything();
            }
        }

        private void closeEverything() {
            try {
                if (username != null && clients.containsKey(username)) {
                    removeClient(username);
                }
                if (out != null) out.close();
                if (in != null) in.close();
                if (socket != null && !socket.isClosed()) socket.close();
            } catch (IOException ignored) {}
        }
    }
}
