package client;

import java.io.*;
import java.net.Socket;

public class ClientProg {

    private final static int PORT_PROG = 4000;
    private final static String HOST = "localhost";

    public static void main(String[] args) {
        try (Socket s = new Socket(HOST, PORT_PROG)) {
            BufferedReader sin = new BufferedReader(new InputStreamReader(s.getInputStream()));
            PrintWriter sout = new PrintWriter(s.getOutputStream(), true);
            BufferedReader clavier = new BufferedReader(new InputStreamReader(System.in));

            String line;

            while ((line = sin.readLine()) != null) {
                System.out.println(line);

                // Si le serveur attend une saisie
                if (line.trim().endsWith(":")) {
                    System.out.print("> ");
                    String reponse = clavier.readLine();
                    sout.println(reponse);
                }
            }

        } catch (Exception e) {
            System.err.println("Erreur ClientProg : " + e.getMessage());
        }
    }
}
