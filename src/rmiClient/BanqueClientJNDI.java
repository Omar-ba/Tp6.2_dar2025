package rmiClient;

import javax.naming.InitialContext;
import rmiService.IBanque;
import metier.Compte;

public class BanqueClientJNDI {
    public static void main(String[] args) {
        try {
            InitialContext ctx = new InitialContext();

            IBanque banque = (IBanque) ctx.lookup("BANQUE_JNDI");

            System.out.println(banque.creerCompte(new Compte(200, 1500)));
            System.out.println(banque.getInfoCompte(200));

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
