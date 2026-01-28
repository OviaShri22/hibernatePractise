package p1;

import java.text.SimpleDateFormat;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import javax.persistence.Query;

public class Demo6 {
	public static void main(String[] args) {
		try {
			System.out.println("Program begins");
			Configuration conf = new Configuration();
		    conf.configure("hibernate.cfg.xml");
		    Session session = conf.buildSessionFactory().openSession();
		    Transaction trans = session.beginTransaction();
		    SimpleDateFormat date = new SimpleDateFormat("yyyy-MM-dd");
		    Query q1 = session.createQuery("from EmployeeEntity where empid between 'e001' and 'e003'");
		   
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
