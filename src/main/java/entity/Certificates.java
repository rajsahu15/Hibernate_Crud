package entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="certificates")
public class Certificates {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int certificate_Id;
	
	@Column(name="certificate_name",nullable = false,length = 100)
	private String certificate_Name;
	
	@ManyToOne
	@JoinColumn(name="student_id")
	private Student student;
	

}
