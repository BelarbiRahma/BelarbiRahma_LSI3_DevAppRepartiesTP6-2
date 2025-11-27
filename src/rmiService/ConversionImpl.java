package rmiService;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public class ConversionImpl extends UnicastRemoteObject implements IConversion {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public ConversionImpl() throws RemoteException {
        super();
    }

    @Override
    public double convertirMontant(double mt) throws RemoteException {
        double taux = 3.4; // Exemple : 1 euro = 3.4 dinars
        return mt * taux;
    }
}
