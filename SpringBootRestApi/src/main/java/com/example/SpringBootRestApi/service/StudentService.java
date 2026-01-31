package com.example.SpringBootRestApi.service;

import java.util.List;

import com.example.SpringBootRestApi.entity.Student;

public interface StudentService {
public List<Student> getAllStudent();
	
	public Student getStudent(int id);
	
	public void saveStudent(Student s);
	
	public Student updateStudent(int id , Student s);
	
	public void deleteStudent( int id);
	


}
