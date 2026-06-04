package com.wipro.layers.repository;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.wipro.layers.bean.Customer;
import com.wipro.layers.util.hibernateUtil;

public class RepositoryImp implements IRepository {
	

    @Override
    public void save(Customer c) {
    	
    	



        Transaction tx =
                session.beginTransaction();

        session.persist(c);

        tx.commit();

        session.close();
    }

	@Override
	public void viewAllCustomers() {
		
		
        Transaction tx =
                session.beginTransaction();
		
		
		
		// TODO Auto-generated method stub
      List<Customer>  cus = session.createQuery("from Customer", Customer.class).list();
        

     
     for(Customer c: cus) {
       
      System.out.println("empr name "+ c.getCname());
      
      System.out.println("empr id "+ c.getCid());
      
      
      
		
     }
     
     tx.commit();

     session.close();
     
	
	
	}
	
	
	

	@Override
	public void deleteCustomer(int id) {
		// TODO Auto-generated method stub
		
        Transaction tx =
                session.beginTransaction();
		
		
      
    String query = "delete Employee where eid = 101";
    
    session.createMutationQuery(query).executeUpdate();
        
        
        
        tx.commit();

        session.close();
	}
    
    
}