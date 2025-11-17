package rmiService;

import java.rmi.server.UnicastRemoteObject;
import java.rmi.RemoteException;
import java.util.HashMap;
import java.util.Map;
import metier.Compte;

public class BanqueImpl extends UnicastRemoteObject implements IBanque {

    private Map<Integer, Compte> comptes = new HashMap<>();

    public BanqueImpl() throws RemoteException {
        super();
    }

    
    public String creerCompte(Compte c) throws RemoteException {
        if (comptes.containsKey(c.getCode()))
            return "Compte existe déjà !";

        comptes.put(c.getCode(), c);
        return "Compte créé avec succès !";
    }

    public String getInfoCompte(int code) throws RemoteException {
        if (!comptes.containsKey(code))
            return "Compte introuvable !";

        return comptes.get(code).toString();
    }
}
