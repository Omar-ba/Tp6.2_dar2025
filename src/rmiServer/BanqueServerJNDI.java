package rmiServer;

import javax.naming.InitialContext;
import javax.naming.Context;
import rmiService.BanqueImpl;

public class BanqueServerJNDI {
    public static void main(String[] args) {
        try {
            System.out.println("Démarrage du serveur Banque via JNDI...");

            InitialContext ctx = new InitialContext();

            BanqueImpl service = new BanqueImpl();

            ctx.rebind("BANQUE_JNDI", service);

            System.out.println("Service Banque enregistré avec succès via JNDI !");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
