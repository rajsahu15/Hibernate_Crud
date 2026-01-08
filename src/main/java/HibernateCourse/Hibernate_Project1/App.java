package HibernateCourse.Hibernate_Project1;

import java.util.List;

import entity.Student;
import services.studentService;

/**
 * Hello world!
 *
 */
public class App {
	public static void main(String[] args) {
		
		studentService sc=new studentService();
	 
		
		List<Student> ls=sc.getAllStudent();
	    for(int i=0;i<ls.size();i++)
	    { 
	    	Student st=ls.get(i);
	    	System.out.println("NAME= "+st.getStudent_Name());
	    	
	    }
	}
}
