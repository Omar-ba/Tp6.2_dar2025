package rmiClient;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import rmiService.IBanque;
import metier.Compte;

public class BanqueClient {
    public static void main(String[] args) {
        try {
            Registry registry = LocateRegistry.getRegistry("localhost", 1099);
            IBanque stub = (IBanque) registry.lookup("BANQUE");

            System.out.println(stub.creerCompte(new Compte(101, 1500)));
            System.out.println(stub.getInfoCompte(101));

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
