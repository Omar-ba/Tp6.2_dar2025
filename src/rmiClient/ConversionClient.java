package rmiClient;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

import rmiService.IConversion;

public class ConversionClient {

    public static void main(String[] args) {
        try {
            // 1. Connexion au Registry
            Registry registry = LocateRegistry.getRegistry("localhost", 1099);

            // 2. Récupération de l'objet distant
            IConversion stub = (IConversion) registry.lookup("CONVERSION");

            // 3. Invocation distante
            double resultat = stub.convertirMontant(500);

            System.out.println("500 euros = " + resultat + " dinars");
        } catch (Exception e) {
            System.out.println("Erreur client : " + e.getMessage());
            e.printStackTrace();
        }
    }
}
