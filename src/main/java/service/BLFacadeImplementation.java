package service;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.SortedSet;
import java.util.TreeSet;

import javax.jws.WebMethod;
import javax.jws.WebService;
import javax.persistence.TypedQuery;

import dataAccess.DataAccess;
import domain.ConcreteFlight;
import domain.ConcreteFlightContainer;
import domain.Flight;

@WebService(endpointInterface = "service.BLFacadeInterface")
public class BLFacadeImplementation implements BLFacadeInterface {
	ArrayList<Flight> flightsDB;
	List<ConcreteFlight> listConcreteFlights = new LinkedList<ConcreteFlight>();

	public BLFacadeImplementation() {

	    DataAccess dbManager = new DataAccess();
	    dbManager.open();

	    TypedQuery<Flight> query = dbManager.getEntityManager().createQuery("SELECT f FROM Flight f", Flight.class);
	    
	    flightsDB = new ArrayList<>(query.getResultList());
	    
	    System.out.println("Vuelos cargados de BD: " + flightsDB.size());
	    
	    for(Flight f : flightsDB) {
	    	listConcreteFlights.addAll(f.getConcreteFlights());
	    }
	    

	    dbManager.close();

	}

	@WebMethod
	public List<String> getAllDepartingCities() {

		if (flightsDB.isEmpty())
			return new ArrayList<String>();
		// A set is used to avoid duplicates
		SortedSet<String> setDepartingCities = new TreeSet<String>();
		Iterator<Flight> i = flightsDB.iterator();
		while (i.hasNext())
			setDepartingCities.add(i.next().getDepartingCity());
		return new ArrayList<String>(setDepartingCities);
	}

	@WebMethod
	public List<String> getArrivalCitiesFrom(String departingCity) {

		List<String> arrivalCities = new ArrayList<String>();
		Iterator<Flight> i = flightsDB.iterator();
		Flight f;
		while (i.hasNext()) {
			f = i.next();
			if (f.getDepartingCity().compareTo(departingCity) == 0)
				arrivalCities.add(f.getArrivingCity());
		}
		Collections.sort(arrivalCities);
		return arrivalCities;
	}

	@WebMethod
	public Collection<ConcreteFlight> getConcreteFlights(String departingCity, String arrivingCity, Date date) {
		ArrayList<ConcreteFlight> res = new ArrayList<ConcreteFlight>();
		for (Flight a : flightsDB) {
			if ((a.getArrivingCity().equals(arrivingCity)) && (a.getDepartingCity().equals(departingCity)))
				for (ConcreteFlight c : a.getConcreteFlights())
					if (c.getDate().equals(date))
						res.add(c);

		}
		return res;
	}

	@WebMethod
	public static Date newDate(int year, int month, int day) {

		Calendar calendar = Calendar.getInstance();
		calendar.set(year, month, day, 0, 0, 0);
		calendar.set(Calendar.MILLISECOND, 0);

		return calendar.getTime();
	}
	
	@WebMethod
	public List<ConcreteFlightContainer> getContainerConcreteFlights(String departingCity, String arrivingCity, Date date){
		ArrayList<ConcreteFlightContainer> res = new ArrayList<ConcreteFlightContainer>();
	    
		for (Flight a : flightsDB) {
			if ((a.getArrivingCity().equals(arrivingCity)) && (a.getDepartingCity().equals(departingCity))) {
				for (ConcreteFlight c : a.getConcreteFlights()) {
					if (sameDay(c.getDate(), date))
						res.add(new ConcreteFlightContainer(c));
				}
			}
		}
		return res;
	}
	
	@WebMethod
	public void register(ConcreteFlight selected){
		DataAccess da=new DataAccess();
		da.open();
		da.register(selected);
		da.close();
		
		for (ConcreteFlight cf : listConcreteFlights) {
	        if (cf.getConcreteFlightCode().equals(selected.getConcreteFlightCode())) {
	            cf.setBusinessNumber(selected.getBussinesNumber());
	            cf.setFirstNumber(selected.getFirstNumber());
	            cf.setTouristNumber(selected.getTouristNumber());
	            break;
	        }
	    }
	}
	
	private boolean sameDay(Date d1, Date d2) {
	    Calendar c1 = Calendar.getInstance();
	    Calendar c2 = Calendar.getInstance();
	    c1.setTime(d1);
	    c2.setTime(d2);
	    return c1.get(Calendar.YEAR)  == c2.get(Calendar.YEAR)  &&
	           c1.get(Calendar.MONTH) == c2.get(Calendar.MONTH) &&
	           c1.get(Calendar.DAY_OF_MONTH) == c2.get(Calendar.DAY_OF_MONTH);
	}
}
