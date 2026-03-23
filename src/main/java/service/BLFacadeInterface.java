
package service;

import java.util.Collection;
import java.util.Date;
import java.util.List;
import javax.jws.WebMethod;
import javax.jws.WebService;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.datatype.XMLGregorianCalendar;
import javax.xml.ws.Action;
import javax.xml.ws.RequestWrapper;
import javax.xml.ws.ResponseWrapper;

import dataAccess.DataAccess;
import domain.ConcreteFlight;
import domain.ConcreteFlightContainer;


@WebService
public interface BLFacadeInterface {

    @WebMethod
    public List<String> getAllDepartingCities();
    
    @WebMethod
    public List<String> getArrivalCitiesFrom(String departingCity);
    
    @WebMethod
    public Collection<ConcreteFlight> getConcreteFlights(String departingCity, String arrivingCity, Date date);
    
    @WebMethod
    public List<ConcreteFlightContainer> getContainerConcreteFlights(String departingCity, String arrivingCity, Date date);
    
    @WebMethod
    public void register(ConcreteFlight selected);

}
