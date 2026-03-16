package com.example.Student.controller;

import com.example.Student.dao.StudentDao;
import com.example.Student.model.Student;
import com.example.Student.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentService studentService;

    //1.create -add student http post method
    @PostMapping
    public String addStudent(@RequestBody Student student){

        studentService.addStudent(student);

        return "Student added successfully";
    }

    //2.get all students http get method
    @GetMapping
    public List<Student> getAllStudents(){
        return studentService.getAllStudents();
    }

    //3.get student by id http get method
    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable int id){
        return studentService.getStudentById(id);
    }

    //4.update
    @PutMapping
    public String updateStudent(@RequestBody Student student){
        studentService.updateStudent(student);
        return "Student updated successfully";
    }

//    @PutMapping("/{id}")
//    public String updateStudent(@PathVariable int id, @RequestBody Student student){
//        student.setId(id);
//        studentService.updateStudent(student);
//        return "Student updated successfully";
//    }

    //5.delete
    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable int id){

        studentService.deleteStudent(id);

        return "Student deleted successfully";
    }
}
