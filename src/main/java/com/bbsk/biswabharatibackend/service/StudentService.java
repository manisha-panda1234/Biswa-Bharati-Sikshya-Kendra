
package com.bbsk.biswabharatibackend.service;

import com.bbsk.biswabharatibackend.entity.Student;
import com.bbsk.biswabharatibackend.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    // Get all students
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // Save student
    public Student saveStudent(Student student) {
        return studentRepository.save(student);
    }


    // Get student by ID
    public Student getStudentById(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));
    }

    // Update student
    public Student updateStudent(Student student) {
        return studentRepository.save(student);
    }


    // Delete student
    public void deleteStudent(Long id) {
        studentRepository.deleteById(id);
    }
}
