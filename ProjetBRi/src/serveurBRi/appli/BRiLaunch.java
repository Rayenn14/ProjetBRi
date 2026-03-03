package serveurBRi.appli;

import serveurBRi.bri.ServeurAma;
import serveurBRi.bri.ServeurProg;
import serveurBRi.bri.ServiceRegistry;
import serveurBRi.bri.ProgrammerRegistry;

public class BRiLaunch {

    private final static int PORT_PROG = 4000;
    private final static int PORT_AMA = 3000;

    public static void main(String[] args) {

        System.out.println("Bienvenue sur la plateforme dynamique BRi !");
        System.out.println(" - Port " + PORT_AMA + " : accès AMATEUR");
        System.out.println(" - Port " + PORT_PROG + " : accès PROGRAMMEUR");
        System.out.println("Attente des connexions...");

        //Création des programmeurs
        ProgrammerRegistry.addProgrammer("bouzidi", "mdp", "ftp://localhost:2121/");
        ProgrammerRegistry.addProgrammer("bahij", "mdp", "ftp://localhost:2123/");
        ProgrammerRegistry.addProgrammer("abdechakour", "mdp", "ftp://localhost:2122/");
      
        new ServeurAma(PORT_AMA).lancer();
        new ServeurProg(PORT_PROG).lancer();
    }
}
