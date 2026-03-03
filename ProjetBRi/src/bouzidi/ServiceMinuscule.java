package bouzidi;

import java.io.*;
import java.net.*;
import serveurBRi.bri.Service;

public class ServiceMinuscule implements Service {

    private final Socket client;

    public ServiceMinuscule(Socket socket) {
        client = socket;
    }

    @Override
    public void run() {
        try {
            BufferedReader in = new BufferedReader(new InputStreamReader(client.getInputStream()));
            PrintWriter out = new PrintWriter(client.getOutputStream(), true);

            out.println("Tapez un texte à mettre en minuscules :");
            String line = in.readLine();

            if (line != null) {
                out.println(line.toLowerCase());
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
        return "Mettre un texte en minuscules";
    }
}
