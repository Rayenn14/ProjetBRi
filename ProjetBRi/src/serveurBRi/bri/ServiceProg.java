package serveurBRi.bri;

import java.io.*;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.net.MalformedURLException;
import java.net.Socket;
import java.net.URL;
import java.net.URLClassLoader;

import serveurBRi.bri.exceptions.BRiException;
import serveurBRi.bri.exceptions.FtpNotFoundException;
import serveurBRi.bri.exceptions.InvalidServiceException;
import serveurBRi.bri.exceptions.UnauthorizedServiceException;

public class ServiceProg implements Runnable {
    private final Socket client;

    public ServiceProg(Socket client) {
        this.client = client;
    }

    @Override
    public void run() {
        try (
            BufferedReader in = new BufferedReader(new InputStreamReader(client.getInputStream()));
            PrintWriter out = new PrintWriter(client.getOutputStream(), true)
        ) {
            
            out.println("Bienvenue dans le service programmeur BRiLaunch ! Entrez votre login :");
            String login = in.readLine();

            out.println("Mot de passe :");
            String mdp = in.readLine();

            if (!ProgrammerRegistry.authenticate(login, mdp)) {
                out.println("Authentification échouée !");
                return;
            }

            out.println(" Authentifié avec succès !");
            boolean running = true;

            while (running) {
                out.println();
                out.println("MENU PROGRAMMEUR");
                out.println("1) Ajouter un service");
                out.println("2) Mettre à jour un service");
                out.println("3) Modifier l’adresse FTP");
                out.println("4) Désinstaller un service");
                out.println("5) Quitter");
                out.println("Votre choix :");
                out.flush();


                String choix = in.readLine();
                switch (choix) {
                case "1":
                    addService(login, out, in);
                    break;
                case "2":
                    updateService(login, out, in);
                    break;
                case "3":
                    updateFTP(login, out, in);
                    break;
                case "4":
                    removeService(login, out, in);
                    break;
                case "5":
                    out.println("Déconnexion...");
                    running = false;
                    break;
                default:
                    out.println("Choix invalide !");
            }
            }

        } catch (Exception e) {
            System.err.println("Erreur Programmeur : " + e.getMessage());
            e.printStackTrace();
        } finally {
            try {
                client.close();
            } catch (IOException ignored) {}
        }
    }

    /**
     * Ajoute un service à la plateforme BRi depuis le FTP du programmeur
     */
    private void addService(String login, PrintWriter out, BufferedReader in) {
        try {
            out.println("Nom complet de la classe à charger:");
            String className = in.readLine();

            Class<? extends Service> serviceClass = loadAndValidateService(login, className, false);
            ServiceRegistry.addService(serviceClass);

            out.println("Service chargé et enregistré : " + className);
        } catch (BRiException e) {
            out.println(e.getMessage());
        } catch (Exception e) {
            out.println(e.getMessage());
            e.printStackTrace();
        }
    }
    
    private void updateService(String login, PrintWriter out, BufferedReader in) {
        try {
            out.println("Nom complet de la classe à mettre à jour :");
            String className = in.readLine();

            Class<? extends Service> serviceClass = loadAndValidateService(login, className, true);
            boolean updated = ServiceRegistry.updateService(serviceClass);

            if (updated)
                out.println("Service mis à jour avec succès : " + className);
            else
                out.println("Service ajouté (aucune version précédente trouvée) : " + className);

        } catch (BRiException e) {
            out.println(e.getMessage());
        } catch (Exception e) {
            out.println(e.getMessage());
            e.printStackTrace();
        }
    }
    
    
    private Class<? extends Service> loadAndValidateService(String login, String className, boolean isUpdate) throws BRiException {
        try {
            String ftpUrl = ProgrammerRegistry.getFtp(login);
            if (ftpUrl == null) throw new FtpNotFoundException("Aucun serveur FTP trouvé pour " + login);

            URL[] classUrl = { new URL(ftpUrl) };
            URLClassLoader urlcl = new URLClassLoader(classUrl);
            Class<?> loadedClass = urlcl.loadClass(className);

            // Vérif package == login (seulement pour l'update)
            if (isUpdate && !loadedClass.getPackage().getName().equals(login)) {
                throw new UnauthorizedServiceException("Le package du service doit correspondre à votre login (" + login + ")");
            }

            VerifBRi(loadedClass);
            return (Class<? extends Service>) loadedClass;

        } catch (MalformedURLException e) {
            throw new InvalidServiceException("URL FTP invalide !");
        } catch (ClassNotFoundException e) {
            throw new InvalidServiceException("Classe introuvable sur le serveur FTP !");
        } catch (IOException e) {
            throw new FtpNotFoundException("Erreur de connexion au serveur FTP !");
        }
    }
    
    private void updateFTP(String login, PrintWriter out, BufferedReader in) {
        try {
            out.println("Nouvelle URL FTP (ex: ftp://localhost:2121/):");
            String newUrl = in.readLine();

            if (newUrl == null || !newUrl.startsWith("ftp://")) {
                out.println("URL invalide. Elle doit commencer par ftp://");
                return;
            }

            boolean updated = ProgrammerRegistry.updateFtp(login, newUrl);
            if (updated)
                out.println("URL FTP mise à jour avec succès : " + newUrl);
            else
                out.println("Impossible de mettre à jour : compte introuvable");

        } catch (IOException e) {
            out.println("Erreur lors de la mise à jour du FTP : " + e.getMessage());
        }
    }
    
    private void removeService(String login, PrintWriter out, BufferedReader in) {
        try {
            out.println("Nom complet de la classe à désinstaller :");
            String className = in.readLine();

            Class<?> serviceClass = ServiceRegistry.getServiceClassByName(className);
            if (serviceClass == null) {
                out.println("Aucun service correspondant à " + className + " n’a été trouvé.");
                return;
            }

            String owner = serviceClass.getPackage().getName();
            if (!owner.equals(login)) {
                out.println("Impossible de désinstaller ce service : vous n'êtes pas le propriétaire (" + owner + ").");
                return;
            }

            boolean removed = ServiceRegistry.removeService(className);
            if (removed) {
                out.println("Service " + className + " désinstallé avec succès !");
            } else {
                out.println("Erreur lors de la désinstallation.");
            }

        } catch (IOException e) {
            out.println("Erreur lors de la désinstallation : " + e.getMessage());
        }
    }
    
    private void VerifBRi(Class<?> cls) throws InvalidServiceException {
    	
        if (!Service.class.isAssignableFrom(cls))
            throw new InvalidServiceException("La classe n'implémente pas l'interface Service");
        if (Modifier.isAbstract(cls.getModifiers()))
            throw new InvalidServiceException("La classe est abstraite");
        if (!Modifier.isPublic(cls.getModifiers()))
            throw new InvalidServiceException("La classe n'est pas publique");

        try {
            Constructor<?> c = cls.getConstructor(Socket.class);
            if (!Modifier.isPublic(c.getModifiers()))
                throw new InvalidServiceException("Le constructeur (Socket) n'est pas public");
        } catch (NoSuchMethodException e) {
            throw new InvalidServiceException("Aucun constructeur public (Socket) trouvé");
        }

        boolean hasPrivateFinalSocket = false;
        for (Field f : cls.getDeclaredFields()) {
            if (f.getType().equals(Socket.class)
                    && Modifier.isPrivate(f.getModifiers())
                    && Modifier.isFinal(f.getModifiers())) {
                hasPrivateFinalSocket = true;
                break;
            }
        }
        if (!hasPrivateFinalSocket)
            throw new InvalidServiceException("Attribut Socket private final manquant");

        try {
            Method toStringue = cls.getDeclaredMethod("toStringue");
            if (!Modifier.isStatic(toStringue.getModifiers())
                    || !Modifier.isPublic(toStringue.getModifiers())
                    || !toStringue.getReturnType().equals(String.class))
                throw new InvalidServiceException("La méthode toStringue() doit être public static String");
        } catch (NoSuchMethodException e) {
            throw new InvalidServiceException("Aucune méthode toStringue() trouvée");
        }
    }
    

    public void start() {
        new Thread(this).start();
    }
}