package serveurBRi.bri;

import java.util.HashMap;
import java.util.Map;

public class ProgrammerRegistry {

    // Stocke les identifiants et les URL FTP de chaque programmeur
    private static final Map<String, String> accounts = new HashMap<>();
    private static final Map<String, String> ftps = new HashMap<>();
    

    /**
     * Enregistre un nouveau programmeur (login, mot de passe, URL FTP)
     */
    public static void addProgrammer(String login, String mdp, String ftpUrl) {
        accounts.put(login, mdp);
        ftps.put(login, ftpUrl);
    }

    /**
     * Vérifie les identifiants d’un programmeur
     */
    public static boolean authenticate(String login, String mdp) {
        return accounts.containsKey(login) && accounts.get(login).equals(mdp);
    }

    /**
     * Retourne l’URL FTP associée à un programmeur
     */
    public static String getFtp(String login) {
        return ftps.get(login);
    }

    public static boolean updateFtp(String login, String newFtpUrl) {
        if (ftps.containsKey(login)) {
            ftps.put(login, newFtpUrl);
            System.out.println("FTP mis à jour pour " + login + " : " + newFtpUrl);
            return true;
        }
        return false;
    }

}
