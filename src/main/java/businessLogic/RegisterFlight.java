package businessLogic;

import dataAccess.DataAccess;
import domain.ConcreteFlight;

public class RegisterFlight {
	public void register(ConcreteFlight selected){
		DataAccess da=new DataAccess();
		da.open();
		da.register(selected);
		da.close();
	}
}
