package HibernateCourse.Hibernate_Project1;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class hibernateUtil {

	  private static EntityManagerFactory emf=null;
	  
	  static {
		  try {
			  if(emf==null) {
				  emf=Persistence.createEntityManagerFactory("persistenceFile");
			  }
		  }
		  catch(Exception e) {
			  e.printStackTrace();
		  }
		  
	  }
	  public static EntityManagerFactory getEMF() {
		  return emf;
	  }
	
	/*private static SessionFactory sessionFactory = null;
	static {
		try {
			if(sessionFactory == null) {
			Configuration configuration = new Configuration();
			sessionFactory = configuration.configure("hibernate.cfg.xml").buildSessionFactory();
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	public static SessionFactory getSessionFactory() {
		return sessionFactory;
	}
	*/
	
}
