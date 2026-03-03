package bouzidi;

import java.io.*;
import java.net.*;
import serveurBRi.bri.Service;

public class ServiceNbMot implements Service {

    private final Socket client;

    public ServiceNbMot(Socket socket) {
        client = socket;
    }

    @Override
    public void run() {
        try {
            BufferedReader in = new BufferedReader(new InputStreamReader(client.getInputStream()));
            PrintWriter out = new PrintWriter(client.getOutputStream(), true);

            out.println("Tapez un texte pour compter le nombre de mots :");
            String line = in.readLine();

            if (line != null && !line.trim().isEmpty()) {
                String[] mots = line.trim().split("\\s+");
                out.println("Nombre de mots : " + mots.length);
            } else {
                out.println("Nombre de mots : 0");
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
        return "Compter le nombre de mots dans un texte";
    }
}
