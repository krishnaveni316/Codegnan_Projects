package com.example.SpringBootRestApi.service;
import java.util.List;

import org.hibernate.annotations.processing.Find;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.SpringBootRestApi.entity.Student;
import com.example.SpringBootRestApi.repository.StudentRepository;

@Service
public class StudentServiceImp implements StudentService{
     
	@Autowired
	StudentRepository repo;
	
	@Override
	public List<Student> getAllStudent() {
		List<Student> list=repo.findAll();
		return list;
	}

	@Override
	public Student getStudent(int id) {
		Student s=repo.findById(id).get();
		return s;
	}

	@Override
	public void saveStudent(Student s) {
		repo.save(s);
		
	}

	@Override
	public Student updateStudent(int id, Student s) {
	   Student s1= repo.findById(id).get();
	    s1.setName(s.getName());
	    s1.setBranch(s.getBranch());
	    s1.setMob_num(s.getMob_num());
		return repo.save(s1);
	}

	@Override
	public void deleteStudent(int id) {
		// TODO Auto-generated method stub
		Student s=repo.findById(id).get();
		repo.delete(s);
	}
}
