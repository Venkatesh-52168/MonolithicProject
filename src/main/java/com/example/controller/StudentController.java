package com.example.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.model.Student;
import com.example.service.StudentService;

@RestController
@RequestMapping("/students")

public class StudentController {
	@Autowired
	StudentService studentService;
	
	
	
	@GetMapping("/")
	public ResponseEntity<Map<String,Object>> getStudents(){
		List<Student> students=studentService.getStudents();
		
		Map<String,Object> response=new HashMap<>();
		response.put("status", "success");
		response.put("size", students.size());
		response.put("data", students);
		
		return ResponseEntity.ok(response);
	}
	
	
	@PostMapping("/")
	public ResponseEntity<Map<String,Object>> addStudent(@RequestBody Student student) {
		Student savedStudent =studentService.addStudent(student);
		
		Map<String,Object> response=new HashMap<>();
		response.put("Status", "success");
		response.put("Data",savedStudent);
		
		return ResponseEntity.ok(response);
	}
	
	
	@GetMapping("/name/{name}")
	public Student getByName(@PathVariable String name) {
		return studentService.getByName(name);
	}
	@DeleteMapping("/{id}")
	public Map<String, Object> deleteById(@PathVariable int id) {
	    studentService.deleteStudent(id);

	    Map<String, Object> response = new HashMap<>();
	    response.put("status", "success");
	    response.put("message", "Student deleted successfully with ID: " + id);

	    return response;
	}
	
	
	@PutMapping("/{id}")
	public ResponseEntity<Student> updateStudent(@PathVariable int id, @RequestBody Student student) {
		Student studentData=studentService.updateStudent(id, student);
		Map<String,Object> response=new HashMap<>();
		response.put("data", studentData);
	    return ResponseEntity.ok(studentData);
	}


	
	

}
