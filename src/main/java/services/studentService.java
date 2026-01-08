package services;

import java.util.ArrayList;
import java.util.List;

import HibernateCourse.Hibernate_Project1.hibernateUtil;
import entity.Student;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.TypedQuery;

public class studentService {

	private static EntityManagerFactory emf=hibernateUtil.getEMF();
	private static EntityTransaction tx;
	// Add student
	
	public void saveStudent(Student student) {
	
		try(EntityManager em=emf.createEntityManager()){
			tx=em.getTransaction();
			em.persist(student);
			tx.commit();
	}
		catch(Exception e) {
			e.printStackTrace();
		}
		
	}
	
	// Get student by id 
	public Student getStudentbyId(long id) {
		Student std=null;
		try(EntityManager em=emf.createEntityManager()){
			std=em.find(Student.class, id);
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		return std;
		
	}
	//delete student by id
	public void deleteStudentById(long id) {
		try(EntityManager em=emf.createEntityManager()){
			tx=em.getTransaction();
			Student std=em.find(Student.class, id);
			if(std!=null) em.remove(std);
			tx.commit();
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		
	}
	
	// update student
	public void updateStudent(long id,Student std) {
		try(EntityManager em=emf.createEntityManager())
		{
			tx=em.getTransaction();
			Student old= em.find(Student.class,id);
			old.setStudent_Name(std.getStudent_Name());
			
			old=em.merge(old);

			tx.commit(); 
			System.out.println("updated ------------------");
			
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	//getAll Students
	
	public List<Student> getAllStudent() {
	 
		try (EntityManager em = emf.createEntityManager()) {
	        String hql = "FROM entity.Student";
	        TypedQuery<Student> query = em.createQuery(hql, Student.class);
	        
	        // Only call getResultList if query creation succeeded
	        return query.getResultList();
	        
	    } catch (Exception e) {
	        e.printStackTrace();
	        // RETURN an empty list here, do NOT call query.getResultList()
	        return new ArrayList<>(); 
	    }
	}
	
	
	
	
	
}
