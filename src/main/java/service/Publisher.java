package service;

import javax.xml.ws.Endpoint;

public class Publisher {
	public static void main(String args[]) {
		Endpoint.publish("http://0.0.0.0:50000/ws", new BLFacadeImplementation());
		System.out.println("Service published");
	} // Linux: 50000-52000s
}