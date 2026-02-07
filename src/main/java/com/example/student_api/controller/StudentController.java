package com.example.student_api.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.student_api.model.Student;
import com.example.student_api.service.StudentService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/students")
@Tag(name = "Student API", description = "CRUD operations for Students")
public class StudentController {

	private final StudentService service;

	public StudentController(StudentService service) {
		this.service = service;
	}

	@GetMapping
	@Operation(summary = "Get all students")
	public List<Student> getAllStudents() {
		return service.getAllStudents();
	}

	@PostMapping
	@Operation(summary = "Create a new student")
	public ResponseEntity<String> createStudent(@Valid @RequestBody Student student) {
		service.createStudent(student);
		return ResponseEntity.ok("OK");
	}

	@GetMapping("/{id}")
	@Operation(summary = "Get student by ID")
	public Student getStudentById(@PathVariable Long id) {
		return service.getStudentById(id);
	}

	@DeleteMapping("/{id}")
	@Operation(summary = "Delete student by ID")
	public void deleteStudent(@PathVariable Long id) {
		service.deleteStudent(id);
	}
}
