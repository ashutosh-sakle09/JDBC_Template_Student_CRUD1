package com.example.Student.service;

import com.example.Student.dao.StudentDao;
import com.example.Student.model.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentDao studentDao;

    //1.create
    public int addStudent(Student student){
        return studentDao.saveStudent(student);
    }

    //2.get all
    public List<Student> getAllStudents(){
        return studentDao.getAllStudents();
    }

    //get by id
    public Student getStudentById(int id){
        return studentDao.getStudentById(id);
    }

    //3.update
    public int updateStudent(Student student){
        return studentDao.updateStudent(student);
    }

    //4.delete
    public int deleteStudent(int id){
        return studentDao.deleteStudentById(id);
    }
}
