import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ConnectException;
import java.net.Socket;
import java.util.Scanner;

public class Client {

    private static final int PORT = 5000;

    public static void main(String[] args) {
        // Adresse du serveur : 127.0.0.1 par défaut, sinon l'IP passée en argument
        String adresse = (args.length > 0) ? args[0] : "127.0.0.1";

        System.out.println("Connexion au serveur " + adresse + ":" + PORT + "...");

        // try-with-resources : le socket et les flux sont fermés automatiquement à la fin
        try (Socket socket = new Socket(adresse, PORT);
             BufferedReader entree = new BufferedReader(
                     new InputStreamReader(socket.getInputStream()));
             PrintWriter sortie = new PrintWriter(socket.getOutputStream(), true); // autoflush activé
             Scanner clavier = new Scanner(System.in)) {

            System.out.println("Connecté ! Tapez vos messages (\"bye\" pour quitter).");

            while (true) {
                System.out.print("Vous : ");
                if (!clavier.hasNextLine()) {
                    
                    sortie.println("bye");
                    System.out.println(entree.readLine());
                    break;
                }
                String message = clavier.nextLine();

            
                sortie.println(message);


                String reponse = entree.readLine();
                if (reponse == null) {
                    System.out.println("Le serveur a fermé la connexion.");
                    break;
                }
                System.out.println(reponse);

                // Commande d'arrêt : le serveur a répondu "Au revoir !", on ferme
                if (message.trim().equalsIgnoreCase("bye")) {
                    break;
                }
            }

            System.out.println("Déconnecté.");

        } catch (ConnectException e) {
            System.out.println("Erreur : impossible de se connecter (Connection refused).");
            System.out.println("Vérifiez que le serveur est lancé en premier, l'adresse IP et le port " + PORT + ".");
        } catch (IOException e) {
            System.out.println("Erreur de communication avec le serveur : " + e.getMessage());
        }
    }
}
