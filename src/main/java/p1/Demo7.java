package p1;

import java.text.SimpleDateFormat;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import javax.persistence.Query;

public class Demo7 {
	public static void main(String[] args) {
		try {
			System.out.println("Program begins");
			Configuration conf = new Configuration();
		    conf.configure("hibernate.cfg.xml");
		    Session session = conf.buildSessionFactory().openSession();
		    Transaction trans = session.beginTransaction();
		    SimpleDateFormat date = new SimpleDateFormat("yyyy-MM-dd");
		    System.out.println("Enter the name");
		    String s1 = Read.sc.nextLine();
		    Query q1 = session.createQuery("from EmployeeEntity where empid =:name");
		    q1.setParameter("name",s1);
		    List<EmployeeEntity> emp = q1.getResultList();
		   
		    emp.forEach(System.out::println);
		    trans.commit();
		    session.close();
		    System.out.println("Program ends");
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}
}
