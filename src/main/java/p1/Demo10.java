package p1;

import java.text.SimpleDateFormat;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import javax.persistence.Query;

public class Demo10 {
	public static void main(String[] args) {
		try {
			System.out.println("Program begins");
			Configuration conf = new Configuration();
		    conf.configure("hibernate.cfg.xml");
		    Session session = conf.buildSessionFactory().openSession();
		    Transaction trans = session.beginTransaction();
		    SimpleDateFormat date = new SimpleDateFormat("yyyy-MM-dd");
		    System.out.println("Enter id");
		    String s1 = Read.sc.nextLine();
		    System.out.println("Enter firstname");
		    String s2 = Read.sc.nextLine();
		    System.out.println("Enter lastname");
		    String s3 = Read.sc.nextLine();
		    System.out.println("Enter dob");
		    String s4 = Read.sc.nextLine();
		    Query q1 = session.createNativeQuery("Update empmaster set empfname=:n2 , emplname=:n3,empdob=:n4 where empid =:n1",EmployeeEntity.class);
		    q1.setParameter("n2",s2);
		    q1.setParameter("n3",s3);
		    q1.setParameter("n4",s4);
		    q1.setParameter("n1",s1);
		    int rowsUpdated = q1.executeUpdate(); 
			   if(rowsUpdated == 1)
			   {
				   System.out.println("rowUpdated");
			   }
		    trans.commit();
		    session.close();
		    System.out.println("Program ends");
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}
}
