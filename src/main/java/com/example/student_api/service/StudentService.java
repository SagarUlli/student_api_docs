package com.example.student_api.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.student_api.model.Student;
import com.example.student_api.repository.StudentRepository;

@Service
public class StudentService {

	private final StudentRepository repository;

	public StudentService(StudentRepository repository) {
		this.repository = repository;
	}

	public List<Student> getAllStudents() {
		return repository.findAll();
	}

	public String createStudent(Student student) {
		repository.save(student);
		return "OK";
	}

	public Student getStudentById(Long id) {
		return repository.findById(id).orElse(null);
	}

	public void deleteStudent(Long id) {
		repository.deleteById(id);
	}
}
