package dataAccess;

import java.io.File;

import java.net.NoRouteToHostException;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.ResourceBundle;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.persistence.TypedQuery;

import domain.ConcreteFlight;
import domain.Flight;
import service.BLFacadeImplementation;


/**
 * It implements the data access to the objectDb database
 */
public class DataAccess  {
	private  EntityManager  db;
	private  EntityManagerFactory emf;
	private boolean initialize=false;
	String fileName="users.temp";

	
	//only execute to create the DataBase with initialize=true;
    public static void main(String args[]) {
    	new DataAccess();
    }
    
    
     public DataAccess()  {
		if (initialize) {
			

			File fileToDelete= new File(fileName);
			if(fileToDelete.delete()){
				File fileToDeleteTemp= new File(fileName+"$");
				fileToDeleteTemp.delete();

				  System.out.println("File deleted");
				} else {
				  System.out.println("Operation failed");
				}
		}
		open();
		if  (initialize)initializeDB();
		
		System.out.println("DataAccess created => isDatabaseLocal: ");

		close();

	}
     
    /*
    public boolean existInDB(String concreteFlighCode, Date date, int businessNumber, int firstNumber, int touristNumber, String time, Flight flight) {
    	TypedQuery<ConcreteFlight> query = db.createQuery("SELECT f FROM ConcreteFlight f WHERE f.concreteFlightCode=?1 AND f.date=?2 AND f.businessNumber=?3 AND f.firstNumber=?4 AND f.touristNumber=?5 AND f.time=?6 AND f.flight=?7",ConcreteFlight.class);
		query.setParameter(1, concreteFlighCode);
		query.setParameter(2, date);
		query.setParameter(3, businessNumber);
		query.setParameter(4, firstNumber);
		query.setParameter(5, touristNumber);
		query.setParameter(6, time);
		query.setParameter(7, flight);

		List<ConcreteFlight> booked = query.getResultList(); 
		return !booked.isEmpty();
    	
    }
    */
    
    public DataAccess(EntityManager db) {
    	this.db=db;
    }

	public void initializeDB(){
		
		db.getTransaction().begin();
		
		try {
		   
		    //Create users 
			Flight f1 = new Flight("F1","Donostia","Bilbo");
			f1.addConcreteFlight("CF1-1",BLFacadeImplementation.newDate(2026,1,23),0,2,3,"12:00");
			f1.addConcreteFlight("CF1-2",BLFacadeImplementation.newDate(2026,1,23),3,0,3,"12:30");
			f1.addConcreteFlight("CF1-3",BLFacadeImplementation.newDate(2026,1,23),1,2,2,"13:00");
			f1.addConcreteFlight("CF1-4",BLFacadeImplementation.newDate(2026,1,23),3,3,0,"14:00");
			f1.addConcreteFlight("CF1-5",BLFacadeImplementation.newDate(2026,1,23),3,3,0,"15:00");
			f1.addConcreteFlight("CF1-6",BLFacadeImplementation.newDate(2026,1,23),3,3,0,"16:00");
			f1.addConcreteFlight("CF1-7",BLFacadeImplementation.newDate(2026,1,23),3,3,0,"17:00");
			
			Flight f2 = new Flight("F2","Donostia","Madrid");
			f2.addConcreteFlight("CF2-1",BLFacadeImplementation.newDate(2026,1,23),1,2,3,"12:00");
			f2.addConcreteFlight("CF2-2",BLFacadeImplementation.newDate(2026,1,23),3,0,3,"12:30");
			f2.addConcreteFlight("CF2-3",BLFacadeImplementation.newDate(2026,1,23),1,2,2,"13:00");
			f2.addConcreteFlight("CF2-4",BLFacadeImplementation.newDate(2026,1,23),3,3,0,"14:00");
			f2.addConcreteFlight("CF2-5",BLFacadeImplementation.newDate(2026,1,23),3,3,0,"15:00");
			f2.addConcreteFlight("CF2-6",BLFacadeImplementation.newDate(2025,1,23),3,3,0,"16:00");
			f2.addConcreteFlight("CF2-7",BLFacadeImplementation.newDate(2026,1,23),3,3,0,"17:00");
					
			Flight f3 = new Flight("F3","Barcelona","Donostia");
			f3.addConcreteFlight("CF3-1",BLFacadeImplementation.newDate(2026,1,23),1,2,3,"10:00");
			f3.addConcreteFlight("CF3-2",BLFacadeImplementation.newDate(2026,1,23),3,0,3,"11:00");
			f3.addConcreteFlight("CF3-3",BLFacadeImplementation.newDate(2026,1,23),1,2,2,"12:00");
			f3.addConcreteFlight("CF3-4",BLFacadeImplementation.newDate(2026,1,23),3,3,0,"13:00");
			f3.addConcreteFlight("CF3-5",BLFacadeImplementation.newDate(2026,1,23),3,3,0,"15:00");
			f3.addConcreteFlight("CF3-6",BLFacadeImplementation.newDate(2026,1,23),3,3,0,"19:00");
			f3.addConcreteFlight("CF3-7",BLFacadeImplementation.newDate(2026,1,23),3,3,0,"21:00");
			
			Flight f4 = new Flight("F4","Barcelona","Malaga");
			f4.addConcreteFlight("CF4-1",BLFacadeImplementation.newDate(2026,1,22),1,2,3,"9:00");
			f4.addConcreteFlight("CF4-2",BLFacadeImplementation.newDate(2026,1,23),3,0,3,"11:00");
			f4.addConcreteFlight("CF4-3",BLFacadeImplementation.newDate(2026,1,23),1,2,2,"13:00");
			f4.addConcreteFlight("CF4-4",BLFacadeImplementation.newDate(2026,1,23),3,3,0,"15:00");
			f4.addConcreteFlight("CF4-5",BLFacadeImplementation.newDate(2026,1,23),3,3,0,"17:00");
			f4.addConcreteFlight("CF4-6",BLFacadeImplementation.newDate(2025,1,23),3,3,0,"19:00");
			f4.addConcreteFlight("CF4-7",BLFacadeImplementation.newDate(2026,1,23),3,3,0,"21:00");
			
			Flight f5 = new Flight("F5","Malaga","Madrid");
			f5.addConcreteFlight("CF5-1",BLFacadeImplementation.newDate(2026,1,22),1,2,3,"8:00");
			f5.addConcreteFlight("CF5-2",BLFacadeImplementation.newDate(2026,1,23),3,0,3,"10:00");
			f5.addConcreteFlight("CF5-3",BLFacadeImplementation.newDate(2026,1,23),1,2,2,"12:00");
			f5.addConcreteFlight("CF5-4",BLFacadeImplementation.newDate(2026,1,23),3,3,0,"14:00");
			f5.addConcreteFlight("CF5-5",BLFacadeImplementation.newDate(2026,1,23),3,3,0,"16:00");
			f5.addConcreteFlight("CF5-6",BLFacadeImplementation.newDate(2026,1,23),3,3,0,"18:00");
			f5.addConcreteFlight("CF5-7",BLFacadeImplementation.newDate(2026,1,23),3,3,0,"20:00");
			
			
			Flight f6 = new Flight("F6","Malaga","Bilbo");
			f6.addConcreteFlight("CF6-1",BLFacadeImplementation.newDate(2026,1,22),1,2,3,"8:30");
			f6.addConcreteFlight("CF6-2",BLFacadeImplementation.newDate(2026,1,23),3,0,3,"10:30");
			f6.addConcreteFlight("CF6-3",BLFacadeImplementation.newDate(2026,1,23),1,2,2,"12:30");
			f6.addConcreteFlight("CF6-4",BLFacadeImplementation.newDate(2026,1,23),3,3,0,"14:30");
			f6.addConcreteFlight("CF6-5",BLFacadeImplementation.newDate(2026,1,23),3,3,0,"16:30");
			f6.addConcreteFlight("CF6-6",BLFacadeImplementation.newDate(2026,1,23),3,3,0,"18:30");
			f6.addConcreteFlight("CF6-7",BLFacadeImplementation.newDate(2026,1,23),3,3,0,"20:30");
			
			Flight f7 = new Flight("F7","Malaga","Granada");
			f7.addConcreteFlight("CF7-1",BLFacadeImplementation.newDate(2026,1,22),1,2,3,"8:30");
			
			//db.persist(user1);
			//db.persist(user2);
			//db.persist(user3);
			
			db.persist(f1);
			db.persist(f2);
			db.persist(f3);
			db.persist(f4);
			db.persist(f5);
			db.persist(f6);
			db.persist(f7);
	
			db.getTransaction().commit();
			System.out.println("Db initialized");
		}
		catch (Exception e){
			e.printStackTrace();
		}
	}

	public void open(){
		
		emf = Persistence.createEntityManagerFactory("objectdb:"+fileName);
		db = emf.createEntityManager();
		System.out.println("DataAccess opened ");
		
	}

	public void close(){
		db.close();
		System.out.println("DataAcess closed");
	}
	
	public void register(ConcreteFlight selected) {
		ConcreteFlight cf = db.find(ConcreteFlight.class, selected.getConcreteFlightCode());
		if(cf != null) {
			db.getTransaction().begin();
			cf.setBusinessNumber(selected.getBussinesNumber());
	        cf.setFirstNumber(selected.getFirstNumber());
	        cf.setTouristNumber(selected.getTouristNumber());
		    db.getTransaction().commit();
		    System.out.println("Actualizado correctamente");
		}
	}
	
	public EntityManager getEntityManager() {
		return db;
	}
	
}

