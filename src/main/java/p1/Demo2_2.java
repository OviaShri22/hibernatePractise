package p1;

import java.text.SimpleDateFormat;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import entities.SalaryEntity;

public class Demo2_2 {
	 static SimpleDateFormat date = new SimpleDateFormat("MMMM");//to get the name of the month
	 public static void main(String[] args) {
	        try {
	        	System.out.println("Program begins");
	        	 
	            Configuration cfg = new Configuration();
	            cfg.configure("hibernate.cfg.xml");
	            SessionFactory factory = cfg.buildSessionFactory();
	            Session session = factory.openSession();
	            Transaction trans = session.beginTransaction();
	           
			   
	            List<SalaryEntity> list = session.createQuery("from SalaryEntity").list();
	            trans.commit();
	            list.forEach(Demo2_2::f1);
	            
			    session.close();
			    System.out.println("Program ends");
	        }
	        catch(Exception e)
	        {
	        	System.out.println(e.getMessage());
	        }
	    }
	 public static void f1(SalaryEntity sal)
	 {
		 System.out.println(sal.getEmp().getEmpid()+" "+ sal.getEmp().getEmpfname() + 
				 " "+ sal.getTid() +" "+date.format(sal.getDos())+" "+sal.getSalary() );
	 }
}
