
import java.io.*;
import java.net.*;
import java.util.Scanner;

public class ChatClient {

    public static void main(String[] args) {

        try (
            Socket socket = new Socket("localhost", 5000);

            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(
                            socket.getInputStream()
                    )
            );

            PrintWriter writer = new PrintWriter(
                    socket.getOutputStream(), true
            );

            Scanner sc = new Scanner(System.in)
        ) {

            System.out.println("Connected to chat server!");

            // Thread for receiving messages.
            Thread receiver = new Thread(() -> {

                try {
                    String message;

                    while ((message = reader.readLine()) != null) {
                        System.out.println("\n" + message);
                    }

                } catch (IOException e) {
                    System.out.println("Connection closed.");
                }
            });

            receiver.setDaemon(true);
            receiver.start();

            // Main thread sends messages.
            while (true) {

                String message = sc.nextLine();

                writer.println(message);

                if (message.equalsIgnoreCase("/exit")) {
                    break;
                }
            }

        } catch (IOException e) {
            System.out.println(
                    "Connection error: " + e.getMessage()
            );
        }
    }
}
