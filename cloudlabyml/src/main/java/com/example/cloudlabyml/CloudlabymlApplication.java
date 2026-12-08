package com.example.cloudlabyml;

import jakarta.persistence.*;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@SpringBootApplication
@RestController
@RequestMapping("/api/students")
public class CloudlabymlApplication {

	public static void main(String[] args) {
		SpringApplication.run(CloudlabymlApplication.class, args);
	}

	private final StudentRepository studentRepository;

	public CloudlabymlApplication(StudentRepository studentRepository){
		this.studentRepository = studentRepository;
	}

	@GetMapping
	public List<Student> getStudent(){
		return studentRepository.findAll();
	}

	@PostMapping
	public Student addStudent(@RequestBody Student student){
		return studentRepository.save(student);
	}

}


@Entity
@Table(name = "students")
class Student{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	private String name;
	private String course;
	private String address;

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getCourse() {
		return course;
	}

	public void setCourse(String course) {
		this.course = course;
	}
}

interface StudentRepository extends JpaRepository<Student, Long> {}