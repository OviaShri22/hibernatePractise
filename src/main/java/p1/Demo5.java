package p1;

import java.text.SimpleDateFormat;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import javax.persistence.Query;

public class Demo5 {
	public static void main(String[] args) {
		try {
			System.out.println("Program begins");
			Configuration conf = new Configuration();
		    conf.configure("hibernate.cfg.xml");
		    Session session = conf.buildSessionFactory().openSession();
		    Transaction trans = session.beginTransaction();
		    SimpleDateFormat date = new SimpleDateFormat("yyyy-MM-dd");
		    Query q1 = session.createQuery(" select empid , empfname from EmployeeEntity");
		    //to select particular attributes from table
		    //uses array of objects
		    List<Object[]> emp = q1.getResultList();
		    //emp.forEach(System.out::println);
		    emp.forEach(Demo5::f2);
		    trans.commit();
		    session.close();
		    System.out.println("Program ends");
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}
	public static void f2(Object ob[])
	{
		//System.out.println(ob[0]+" " + ob[1]);
		for(Object x:ob)
		{
			System.out.print(x+" ");
		}
	}
}
