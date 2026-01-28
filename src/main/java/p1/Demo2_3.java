package p1;

import java.text.SimpleDateFormat;
import java.util.List;

import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import entities.SalaryEntity;

public class Demo2_3 {
	 static SimpleDateFormat date = new SimpleDateFormat("MMMM");//to get the name of the month
	 public static void main(String[] args) {
	        try {
	        	System.out.println("Program begins");
	        	 
	            Configuration cfg = new Configuration();
	            cfg.configure("hibernate.cfg.xml");
	            SessionFactory factory = cfg.buildSessionFactory();
	            Session session = factory.openSession();
	            Transaction trans = session.beginTransaction();
	           
	            Query q1 = session.createQuery("from SalaryEntity where empid=:n1");
	            System.out.println("Enter employee id");
	            
	            q1.setParameter("n1", Read.sc.nextLine());
	            List<SalaryEntity> list = q1.getResultList();
	            trans.commit();
	           // System.out.println(list);
	           // System.out.println(list.get(0));
	            f2(list.get(0));
	            list.forEach(Demo2_3::f1);
	            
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
		
		 System.out.printf("%-15s %-15s %-15d\n",sal.getTid(),date.format(sal.getDos()),sal.getSalary() );
	 }
	 public static void f2(SalaryEntity sal)
	 {
		System.out.println();
		System.out.println();
		System.out.println("Empid: "+ sal.getEmp().getEmpid() + "   EmpName: "+ sal.getEmp().getEmpfname());
		System.out.println("-".repeat(50));
		System.out.println("Transaction id  Month of salary  Salary");
		System.out.println("-".repeat(50));
	 }
}
