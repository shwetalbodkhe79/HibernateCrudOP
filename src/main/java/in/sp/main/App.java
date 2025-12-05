package in.sp.main;


import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import in.sp.entities.User;


public class App 
{
    public static void main( String[] args )
    {
    	
    	User u2=new User();
    	
    	/*u1.setName("sagar");
    	u1.setEmail("sagar55@gmail.com");
    	u1.setPassword("sagar22");
    	u1.setGender("male");
    	u1.setCity("pune");
    	*/
    	u2.setName("poonam");
    	u2.setEmail("poonaml34@gmail.com");
    	u2.setPassword("poonam9");
    	u2.setGender("female");
    	u2.setCity("mumbai");
    	
      Configuration cfg = new Configuration();
      cfg.configure("/in/hiber/config/hibernate.cfg.xml");
      

      /*session factory create and manages Session objects; 
      It is a heavyweight(so we do not create session factory again and again,
      thread-safe object used to configure Hibernate and handle connections */
      
     
     /*session manages database operations like CRUD and querying; it is a lightweight,
      short lived object used for interacting with the database.
      */
     
     
     /* Transaction controls the boundaries of a database transaction;
      It is used to begin, commit, or rollback changes to ensure data integrity.
      */ 
      
      SessionFactory sessionFactory = cfg.buildSessionFactory();
      Session session =sessionFactory.openSession();
    Transaction transaction= session.beginTransaction();
      
    //*************** insert operation *************
   /* try 
    {
    	session.save(u2);
        transaction.commit();
        System.out.println("User details added successfully");
	} 
    catch (Exception e)
    {
	transaction.rollback();
	e.printStackTrace();
	System.out.println("User details not added successfully due to some error");
	}
    */
    
    // to get or access information from database (using get method)
    //       *************** Select operation *************** 
    
    /*try 
    {
		User user=session.get(User.class,2);
		if(user !=null)
		{
		System.out.println(u2.getId());
		System.out.println(user.getName());
		System.out.println(user.getEmail());
		System.out.println(user.getPassword());
		System.out.println(user.getGender());
		System.out.println(user.getCity());
		}
		else 
		{
			System.out.println("user details not found");
		}
	} 
    catch (Exception e)
    {
		e.printStackTrace();
	}*/
    
    // ********** Update  operation ***************
    
   /* User user=new User();
    user.setId(1);
    user.setCity("jalgoan");*/
    
   /* try 
    {
    	User user=session.get(User.class,6);
    	user.setCity("banglore");
    	
    	session.saveOrUpdate(user);
        transaction.commit();
        System.out.println("User details updated successfully");
	} 
    catch (Exception e)
    {
	transaction.rollback();
	e.printStackTrace();
	System.out.println("User details not updated successfully due to some error");
	}*/
    
    // ************* Delete Operation ************* //
    
    
    try 
    {
    	User user=new User();
    	user.setId(1);
    	
    	session.delete(user);
        transaction.commit();
        
        System.out.println("User details deleted successfully");
	} 
    catch (Exception e)
    {
	transaction.rollback();
	e.printStackTrace();
	System.out.println("User details not deleted successfully due to some error");
	}
    }
}

/*CRUD Operation methods provided by Session are:
 = Insert Operation :-
 -> save()
 -> persist()
 
 = Select Operation:-
 ->get()
 ->load()
 
 =Update Operation:-
 
 ->saveOrUpdate()
 ->update()
 
 =Delete Operation:-
 
 ->delete()
 */

