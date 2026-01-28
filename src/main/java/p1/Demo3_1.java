package p1;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.Query;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Demo3_1 {
	public static void main(String[] args) {
        try {
        	System.out.println("Program begins");
        	 
            Configuration cfg = new Configuration();
            cfg.configure("hibernate.cfg.xml");
            SessionFactory factory = cfg.buildSessionFactory();
            Session session = factory.openSession();
            Transaction trans = session.beginTransaction();
  
            		    
            Query emp = session.createNamedQuery("EmployeeEntity.findAll");
            List<EmployeeEntity> l1 = emp.getResultList();
            l1.forEach((e)->{
            	StringBuilder sb = new StringBuilder();
            	for(QualificationEntity x:e.getQual())
            	{
            		sb.append(x.getQname() + " ");
            	}
            	
            	System.out.println(e.getEmpid()+ " " + e.getEmpfname()+ " "+sb.toString());
            });
		   
		    	
		    
		  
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
