package com.example.studentList.services;

import com.example.studentList.model.Student;
import com.example.studentList.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    //Create a new student
    public Student createStudent(Student student) {
        return studentRepository.save(student);
    }

    //Get all students
    public List<Student> findAllStudent() {
        return studentRepository.findAll();
    }

    //Get a student by ID
    public Student findStudentById(UUID id) {
        Optional<Student> student = studentRepository.findById(id);
        return student.orElse(null);
    }

    //Delete a student
    public void deleteStudent(UUID id) {
        studentRepository.deleteById(id);
    }
}
