
import java.io.*;
import java.net.*;

public class ChatClient {
    private static String host = "127.0.0.1"; // Ganti dengan IP server jika berbeda
    private static int port = 5000;

    public static void main(String[] args) {
        try (Socket socket = new Socket(host, port)) {
            System.out.println("Terhubung ke server chat...");
            BufferedReader consoleReader = new BufferedReader(new InputStreamReader(System.in));
            BufferedReader serverReader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter writer = new PrintWriter(socket.getOutputStream(), true);

            // Thread untuk menerima pesan dari server
            new Thread(() -> {
                String response;
                try {
                    while ((response = serverReader.readLine()) != null) {
                        System.out.println(response);
                    }
                } catch (IOException e) {
                    System.out.println("Koneksi terputus dari server.");
                }
            }).start();

            // Kirim pesan ke server
            String message;
            while ((message = consoleReader.readLine()) != null) {
                writer.println(message);
                if (message.equalsIgnoreCase("exit")) {
                    break;
                }
            }
        } catch (IOException e) {
            System.out.println("Gagal terhubung ke server: " + e.getMessage());
        }
    }
}
