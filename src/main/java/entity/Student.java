package entity;



import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;


@Entity
@Table(name = "students")
public class Student {
    
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "student_seq")
	@SequenceGenerator(
	    name = "student_seq", 
	    sequenceName = "student_sequence", 
	    initialValue = 101,      // Starts at 101
	    allocationSize = 1       // Increments by 1
	)
	private int student_Id;
	
	@Column(name = "student_name", nullable = false ,length = 100)
	private String student_Name;
	@Column(name = "student_email", nullable = false ,length = 100, unique = true)
	private String student_Email;
	@Lob
	private String about;
	@Column(name = "student_phone", nullable = false ,length = 10)
	private String student_Phone;
    
	@OneToMany(mappedBy = "student",cascade = CascadeType.ALL, orphanRemoval = true)
	private List<Certificates> certificates = new ArrayList<>();
	
	public int getStudent_Id() {
		return student_Id;
	}

	public void setStudent_Id(int student_Id) {
		this.student_Id = student_Id;
	}

	public String getStudent_Name() {
		return student_Name;
	}

	public void setStudent_Name(String student_Name) {
		this.student_Name = student_Name;
	}

	public String getStudent_Email() {
		return student_Email;
	}

	public void setStudent_Email(String student_Email) {
		this.student_Email = student_Email;
	}

	public String getAbout() {
		return about;
	}

	public void setAbout(String about) {
		this.about = about;
	}

	public String getStudent_Phone() {
		return student_Phone;
	}

	public void setStudent_Phone(String student_Phone) {
		this.student_Phone = student_Phone;
	}

}
