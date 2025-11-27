package rmiClient;

import rmiService.IConversion;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class ConversionClient {

    public static void main(String[] args) {
        try {
            // Connexion au registre
            Registry registry = LocateRegistry.getRegistry("localhost", 1099);

            // Obtenir la référence distante
            IConversion stub = (IConversion) registry.lookup("conversionService");

            // Appel méthode distante
            double result = stub.convertirMontant(500);

            System.out.println("500 EUR = " + result + " DT");
        } catch (Exception e) {
            System.out.println("Erreur client : " + e.getMessage());
            e.printStackTrace();
        }
    }
}
