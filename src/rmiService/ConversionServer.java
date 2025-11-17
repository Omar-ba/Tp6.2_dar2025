package rmiService;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import rmiService.ConversionImpl;

public class ConversionServer {

    public static void main(String[] args) {
        try {
            // 1. Activation de l’annuaire RMI
            Registry registry = LocateRegistry.createRegistry(1099);
            System.out.println("RMI Registry démarré sur le port 1099");

            // 2. Création de l'objet distant
            ConversionImpl service = new ConversionImpl();

            // 3. Publication de l'objet dans l'annuaire
            registry.rebind("CONVERSION", service);

            System.out.println("Service de conversion enregistré !");
        } catch (Exception e) {
            System.out.println("Erreur serveur : " + e.getMessage());
            e.printStackTrace();
        }
    }
}
