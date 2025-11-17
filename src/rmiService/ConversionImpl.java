package rmiService;

import java.rmi.server.UnicastRemoteObject;
import java.rmi.RemoteException;

public class ConversionImpl extends UnicastRemoteObject implements IConversion {

    // constructeur obligatoire
    public ConversionImpl() throws RemoteException {
        super();
    }

    @Override
    public double convertirMontant(double mt) throws RemoteException {
        double taux = 3.4; // Exemple : 1 euro = 3.4 dinars
        return mt * taux;
    }
}
