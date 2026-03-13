package com.klef.fsad.exam.crud;

import java.util.Scanner;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class ClientDemo {
	public static void main(String[] args) {
	ClientDemo Demo = new ClientDemo();
	Demo.addInventory();
	Demo.deleteInventory();
	}
	
	public void addInventory() {

    	Configuration cfg = new Configuration();
    	cfg.configure("hibernate.cfg.xml");
    	
    	SessionFactory sf = cfg.buildSessionFactory();
    	
    	Session session = sf.openSession();
    	
    	Inventory I = new Inventory();
    	
    	I.setName("bulb");
    	I.setDescription("Battery LED");
    	I.setDate("13th March 1993");
    	I.setStatus("Active");
    	

	    Transaction t = session.beginTransaction();
	    session.persist(I);
	
	    t.commit();
	
        System.out.println("Faculty added successfully!");
    
        session.close();
        sf.close();
	}

	public void deleteInventory() {

    	Configuration cfg = new Configuration();
    	cfg.configure("hibernate.cfg.xml");
    	
    	SessionFactory sf = cfg.buildSessionFactory();
    	
    	Session session = sf.openSession();
    	
    	
    	Scanner sc = new Scanner(System.in);
    	
    	int id = sc.nextInt();
    	

    	Inventory I = session.find(Inventory.class, id);
    	
    	Transaction t = session.beginTransaction();
    	
    	if (I != null)
    	{
    		session.remove(I);
    		t.commit();
    		System.out.println("Inventory record deleted Successfully");
    	}
    	else 
    	{
    		System.out.println("Inventory ID not Found to Delete");
    	}
    	
    	sc.close();
    	session.close();
    	sf.close();
		
	}
}
