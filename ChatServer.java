
import java.io.*;
import java.net.*;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public class ChatServer {

    private static final int PORT = 5000;

    private static final Set<PrintWriter> clients =
            ConcurrentHashMap.newKeySet();

    public static void main(String[] args) {

        System.out.println("Chat server starting...");

        try (ServerSocket server =
                     new ServerSocket(PORT)) {

            System.out.println(
                    "Server running on port " + PORT
            );

            while (true) {
                Socket socket = server.accept();

                System.out.println(
                        "New client connected: "
                        + socket.getInetAddress()
                );

                Thread clientThread =
                        new Thread(() -> handleClient(socket));

                clientThread.start();
            }

        } catch (IOException e) {
            System.out.println(
                    "Server error: " + e.getMessage()
            );
        }
    }

    private static void handleClient(Socket socket) {

        PrintWriter writer = null;

        try (
            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(
                            socket.getInputStream()
                    )
            )
        ) {
            writer = new PrintWriter(
                    socket.getOutputStream(), true
            );

            clients.add(writer);

            writer.println("Welcome! Type /exit to leave.");

            String message;

            while ((message = reader.readLine()) != null) {

                if (message.equalsIgnoreCase("/exit")) {
                    break;
                }

                String broadcastMessage =
                        "Client: " + message;

                System.out.println(broadcastMessage);

                for (PrintWriter client : clients) {
                    client.println(broadcastMessage);
                }
            }

        } catch (IOException e) {
            System.out.println("Client disconnected.");

        } finally {

            if (writer != null) {
                clients.remove(writer);
            }

            try {
                socket.close();
            } catch (IOException e) {
                System.out.println("Socket close error.");
            }
        }
    }
}
