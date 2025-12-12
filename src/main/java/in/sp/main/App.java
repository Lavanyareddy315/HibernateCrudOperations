package in.sp.main;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import in.sp.entities.User;



/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
    	
    	User user1 = new User();
    	user1.setId(1);
    	user1.setName("lalitha");
    	user1.setEmail("lalitha@gmail.com");
    	user1.setPassword("lalli2004");
    	user1.setGender("female");
    	user1.setCity("Anathapur");
    	
    	
    	
        Configuration cfg = new Configuration();
        cfg.configure("/in/sp/config/hibernate.cfg.xml");
        
        SessionFactory sessionFactory = cfg.buildSessionFactory();
        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();
        
        try {
        	 session.save(user1);
        	 transaction.commit();
        
        	}
        catch(Exception e) {
        	transaction.rollback();
        	e.printStackTrace();
        }
        
        
    }
}
