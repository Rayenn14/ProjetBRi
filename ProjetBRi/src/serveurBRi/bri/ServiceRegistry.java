package serveurBRi.bri;

import java.util.*;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.logging.Logger;

public class ServiceRegistry {
    private static final Logger logger = Logger.getLogger(ServiceRegistry.class.getName());
    private static final List<Class<?>> servicesClasses = new ArrayList<>();

    public static synchronized void addService(Class<?> serviceClass) throws Exception {
        if (servicesClasses.contains(serviceClass)) {
            throw new Exception("Service déjà enregistré : " + serviceClass.getName());
        }

        servicesClasses.add(serviceClass);
        logger.info("Service ajouté : " + serviceClass.getName());
    }

    public static synchronized boolean updateService(Class<?> serviceClass) throws Exception {
        for (int i = 0; i < servicesClasses.size(); i++) {
            if (servicesClasses.get(i).getName().equals(serviceClass.getName())) {
                servicesClasses.set(i, serviceClass);
                logger.info("Service mis à jour : " + serviceClass.getName());
                return true;
            }
        }
        addService(serviceClass);
        return false;
    }

    public static synchronized boolean removeService(String className) {
        return servicesClasses.removeIf(c -> c.getName().equals(className));
    }

    public static Class<?> getServiceClass(int numService) throws Exception {
        if (numService < 1 || numService > servicesClasses.size()) {
            throw new Exception("Numéro de service invalide !");
        }
        return servicesClasses.get(numService - 1);
    }
    
    public static synchronized Class<?> getServiceClassByName(String className) {
        for (Class<?> c : servicesClasses) {
            if (c.getName().equals(className)) {
                return c;
            }
        }
        return null;
    }

    public static String toStringue() {
        StringBuilder sb = new StringBuilder("Activités présentes :##");
        int i = 1;
        for (Class<?> c : servicesClasses) {
            try {
                String name = (String) c.getMethod("toStringue").invoke(null);
                sb.append(i++).append(") ").append(name).append("##");
            } catch (Exception e) {
                sb.append(i++).append(") ").append(c.getName()).append("##");
            }
        }
        return sb.toString();
    }

    
}
