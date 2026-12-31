
package com.bbsk.biswabharatibackend.controller;

import com.bbsk.biswabharatibackend.entity.Student;
import com.bbsk.biswabharatibackend.service.StudentService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import com.bbsk.biswabharatibackend.entity.Student;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import jakarta.validation.Valid;
import org.springframework.validation.BindingResult;

import java.util.List;

@Controller
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping("/admin/students")
    public String adminStudents(Model model) {

        List<Student> students = studentService.getAllStudents();

        model.addAttribute("students", students);

        return "admin-students";
    }
    // Open Add Student Form
    @GetMapping("/admin/students/add")
    public String showAddStudentForm(Model model) {
        model.addAttribute("student", new Student());
        return "admin-add-student";
    }

    // Save Student
    @PostMapping("/admin/students/save")
    public String saveStudent(
            @Valid @ModelAttribute("student") Student student,
            BindingResult result) {

        if (result.hasErrors()) {
            return "admin-add-student";
        }

        studentService.saveStudent(student);

        return "redirect:/admin/students";
    }


    // Open Edit Student Form
    @GetMapping("/admin/students/edit/{id}")
    public String editStudent(@PathVariable Long id, Model model) {

        Student student = studentService.getStudentById(id);

        model.addAttribute("student", student);

        return "admin-edit-student";
    }

    // Update Student
    @PostMapping("/admin/students/update")
    public String updateStudent(@ModelAttribute("student") Student student) {

        studentService.updateStudent(student);

        return "redirect:/admin/students";
    }

    // Delete Student
    @PostMapping("/admin/students/delete/{id}")
    public String deleteStudent(@PathVariable Long id) {

        studentService.deleteStudent(id);

        return "redirect:/admin/students";
    }

}
