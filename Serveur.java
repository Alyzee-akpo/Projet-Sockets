import java.io.*;
import java.net.*;

public class Serveur {
    public static void main(String[] args) {
        int port = 5000; // port d'écoute du serveur

        try (ServerSocket serveur = new ServerSocket(port)) {
            System.out.println("Serveur démarré sur le port " + port);

            while (true) {
                // Bloque jusqu'à ce qu'un client se connecte
                Socket client = serveur.accept();
                System.out.println("Client connecté : " + client.getInetAddress());

                // Un thread par client pour en gérer plusieurs en même temps
                new Thread(() -> gererClient(client)).start();
            }
        } catch (IOException e) {
            System.err.println("Erreur serveur : " + e.getMessage());
        }
    }

    private static void gererClient(Socket client) {
        try (
            BufferedReader in = new BufferedReader(new InputStreamReader(client.getInputStream()));
            PrintWriter out = new PrintWriter(client.getOutputStream(), true)
        ) {
            String message;
            while ((message = in.readLine()) != null) {
                System.out.println("Reçu : " + message);
                if (message.equalsIgnoreCase("bye")) {
                    out.println("Au revoir !");
                    break;
                }
                out.println("Serveur : " + message); // renvoie le message (écho)
            }
        } catch (IOException e) {
            System.err.println("Erreur client : " + e.getMessage());
        } finally {
            try { client.close(); } catch (IOException ignored) {}
            System.out.println("Client déconnecté");
        }
    }
}
