package bouzidi;

import java.io.*;
import java.net.*;
import serveurBRi.bri.Service;

public class ServicePalindrome implements Service {

    private final Socket client;

    public ServicePalindrome(Socket socket) {
        client = socket;
    }

    @Override
    public void run() {
        try {
            BufferedReader in = new BufferedReader(new InputStreamReader(client.getInputStream()));
            PrintWriter out = new PrintWriter(client.getOutputStream(), true);

            out.println("Tapez un texte pour vérifier s'il est palindrome :");
            String line = in.readLine();

            if (line != null) {
                String cleaned = line.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
                String reversed = new StringBuilder(cleaned).reverse().toString();
                if (cleaned.equals(reversed)) {
                    out.println("C'est un palindrome !");
                } else {
                    out.println("Ce n'est pas un palindrome !");
                }
            }

            client.close();
        } catch (IOException e) {
            // Fin du service
        }
    }

    protected void finalize() throws Throwable {
        client.close();
    }

    public static String toStringue() {
        return "Vérifier si un texte est palindrome";
    }
}
