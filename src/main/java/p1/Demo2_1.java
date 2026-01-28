package p1;

import java.text.SimpleDateFormat;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import entities.SalaryEntity;

public class Demo2_1 {
	 public static void main(String[] args) {
	        try {
	        	System.out.println("Program begins");
	        	 
	            Configuration cfg = new Configuration();
	            cfg.configure("hibernate.cfg.xml");
	            SessionFactory factory = cfg.buildSessionFactory();
	            Session session = factory.openSession();
	            Transaction trans = session.beginTransaction();
	            SimpleDateFormat date = new SimpleDateFormat("yyyy-MM-dd");
			   
	            EmployeeEntity emp = new EmployeeEntity();
			   
			    String ch = "1";
			    do
			    {
			    	System.out.println("Enter employee id:");
			    	emp.setEmpid(Read.sc.nextLine());
			    	System.out.println("Enter transaction id , dos,salary");
			    	SalaryEntity sal = new SalaryEntity(Read.sc.nextLine(),date.parse(Read.sc.nextLine()),Integer.parseInt(Read.sc.nextLine()),emp);
			    	session.persist(sal);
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
