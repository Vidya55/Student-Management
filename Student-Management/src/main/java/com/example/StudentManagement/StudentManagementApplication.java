package com.example.StudentManagement;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.example.StudentManagement.Entity.Student;
import com.example.StudentManagement.Repository.StudentRepository;

@SpringBootApplication
public class StudentManagementApplication implements CommandLineRunner{

	public static void main(String[] args) {
		SpringApplication.run(StudentManagementApplication.class, args);
	}
	@Autowired
	private StudentRepository studentRepository;
	@Override
	public void run(String... args) throws Exception {
		// TODO Auto-generated method stub
//		Student student1 = new Student("Ramesh", "Kumar", "ramu@gmail.com");
//		studentRepository.save(student1);
//		
//		Student student2 = new Student("Jonh", "Deo", "John@gmail.com");
//		studentRepository.save(student2);
//		
//		Student student3 = new Student("Sanjay", "Jadav", "sanjay@gmail.com");
//		studentRepository.save(student3);
//		
//		Student student4 = new Student("Virat", "Kohli", "virat@gmail.com");
//		studentRepository.save(student4);
	}

}
