package com.example.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.model.Student;
import com.example.repository.StudentRepository;

@Service
public class StudentService {
	@Autowired
	StudentRepository studentRepository;
	
	
	public List<Student> getStudents(){
		return studentRepository.findAll();
		}
	public Student addStudent(Student student) {
		return studentRepository.save(student);
	}
	
	public Student getByName(String name) {
		return studentRepository.findByName(name);
	}
	
	public void deleteStudent(int id) {
		studentRepository.deleteById(id);
	}
	
	public Student updateStudent(int id, Student updatedStudent) {
	    Student existingStudent = studentRepository.findById(id).orElse(null);

	    if (existingStudent != null) {
	        existingStudent.setName(updatedStudent.getName());
	        existingStudent.setCity(updatedStudent.getCity());
	        return studentRepository.save(existingStudent);
	    }
	    return null; // or handle not found
	}

}
