package p1;

import java.text.SimpleDateFormat;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Demo3 {
	public static void main(String[] args) {
		try {
			System.out.println("Program begins");
			Configuration conf = new Configuration();
		    conf.configure("hibernate.cfg.xml");
		    Session session = conf.buildSessionFactory().openSession();
		    Transaction trans = session.beginTransaction();
		    SimpleDateFormat date = new SimpleDateFormat("yyyy-MM-dd");
		    EmployeeEntity emp;
		    emp=session.load(EmployeeEntity.class,"e003" );
		   // emp=session.get(EmployeeEntity.class,"e003" );
		   System.out.println(emp);
		    trans.commit();
		    session.close();
		    System.out.println("Program ends");
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}
}
