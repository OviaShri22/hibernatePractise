package p1;

import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Demo1 {
	public static void main(String[] args) {
		try {
			System.out.println("Program begins");
			Configuration conf = new Configuration();
		    conf.configure("hibernate.cfg.xml");
		    Session session = conf.buildSessionFactory().openSession();
		    Transaction trans = session.beginTransaction();
		    SimpleDateFormat date = new SimpleDateFormat("yyyy-MM-dd");
		    EmployeeEntity emp;
		    String ch = "1";
		    do
		    {
		        List<QualificationEntity> l1 = new ArrayList<QualificationEntity>();
			    System.out.println("Enter qualifications for the employee");
			    String ch1 = "1";
			    do
			    {
			    	System.out.println("Enter qualification ID");
			    	String qid = Read.sc.nextLine();
			    	l1.add(new QualificationEntity(qid,""));
				    System.out.println("Enter 0 to stop");
					ch1 = Read.sc.nextLine();
			    }while(!ch1.equals("0"));
			    
			    System.out.println("Enter employee id fname lname dob(yyyy-mm-dd)");
			     emp = new EmployeeEntity(Read.sc.nextLine(),Read.sc.nextLine(),Read.sc.nextLine(),date.parse(Read.sc.nextLine()),l1);
			    session.persist(emp);//previous version we use .save()
			    System.out.println("Enter 0 to stop");
			    ch = Read.sc.nextLine();
		    }while(ch.equals("1"));
		   
		    trans.commit();
		    session.close();
		    System.out.println("Program ends");
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}
}
  