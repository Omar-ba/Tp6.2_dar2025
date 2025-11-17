package rmiServer;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import rmiService.BanqueImpl;

public class BanqueServer {
    public static void main(String[] args) {
        try {
            Registry registry = LocateRegistry.createRegistry(1099);
            BanqueImpl service = new BanqueImpl();
            registry.rebind("BANQUE", service);

            System.out.println("Serveur Banque RMI démarré...");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
