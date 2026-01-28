package p1;

import java.text.SimpleDateFormat;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Demo2_4 {
	public static void main(String[] args) {
        try {
        	System.out.println("Program begins");
        	 
            Configuration cfg = new Configuration();
            cfg.configure("hibernate.cfg.xml");
            SessionFactory factory = cfg.buildSessionFactory();
            Session session = factory.openSession();
            Transaction trans = session.beginTransaction();
  
		    String ch = "1";
		    do
		    {
		    	System.out.println("Enter Qualification id , Qualification name");
		    	QualificationEntity qual = new QualificationEntity(Read.sc.nextLine(),Read.sc.nextLine());
		    	session.persist(qual);
		    	System.out.println("To continue enter 1 else 0");
		    	ch = Read.sc.nextLine();
		    }while(!ch.equals("0"));
            trans.commit();
		    session.close();
		    System.out.println("Program ends");
        }
        catch(Exception e)
        {
        	System.out.println(e.getMessage());
        }
    }
}
