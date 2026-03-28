package com.example.demo.service;

import com.example.demo.model.Student;
import com.example.demo.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;


@Service
public class StudentService {

    @Autowired
    private StudentRepository repo;

    @Autowired
    private RestTemplate restTemplate;

    // 🔹 ADD Student
    public Student addStudent(Student s) {
        return repo.save(s);
    }

    // 🔹 GET All Students
    public List<Student> getAllStudents() {
        return repo.findAll();
    }

    // 🔹 GET Student by ID
    public Student getById(int id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found with id: " + id));
    }

    // 🔹 UPDATE Student
    public Student updateStudent(int id, Student updatedStudent) {
        Student existing = getById(id);

        existing.setName(updatedStudent.getName());
        existing.setAge(updatedStudent.getAge());
        existing.setCourse(updatedStudent.getCourse());

        return repo.save(existing);
    }

    // 🔹 DELETE Student
    public void deleteStudent(int id) {
        Student existing = getById(id);
        repo.delete(existing);
    }

    public String getExternalUsers() {
        String url = "https://jsonplaceholder.typicode.com/users";
        return restTemplate.getForObject(url, String.class);
    }
}