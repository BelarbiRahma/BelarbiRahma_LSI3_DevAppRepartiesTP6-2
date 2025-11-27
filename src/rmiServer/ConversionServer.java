package rmiServer;

import rmiService.ConversionImpl;
import rmiService.IConversion;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class ConversionServer {

    public static void main(String[] args) {
        try {
            // 1. Activer le RMI Registry
            Registry registry = LocateRegistry.createRegistry(1099);
            System.out.println("RMI Registry démarré sur le port 1099.");

            // 2. Créer l'objet distant
            IConversion obj = new ConversionImpl();

            // 3. Publier l’objet dans le registre
            registry.rebind("conversionService", obj);

            System.out.println("Service de conversion enregistré !");
        } catch (Exception e) {
            System.out.println("Erreur serveur : " + e.getMessage());
            e.printStackTrace();
        }
    }
}
