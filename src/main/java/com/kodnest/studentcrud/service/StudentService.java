package com.kodnest.studentcrud.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.kodnest.studentcrud.entity.Student;
import com.kodnest.studentcrud.repository.StudentRepository;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Student saveStudent(Student student) {
        return studentRepository.save(student);
    }

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public Optional<Student> getStudentById(Integer sid) {
        return studentRepository.findById(sid);
    }

    public Student updateStudent(Integer sid, Student updatedStudent) {
        Student existing = studentRepository.findById(sid)
                .orElseThrow(() -> new IllegalArgumentException("Student not found with id: " + sid));
        existing.setSname(updatedStudent.getSname());
        existing.setSage(updatedStudent.getSage());
        existing.setGender(updatedStudent.getGender());
        existing.setHeight(updatedStudent.getHeight());
        return studentRepository.save(existing);
    }

    public void deleteStudent(Integer sid) {
        studentRepository.deleteById(sid);
    }
}
