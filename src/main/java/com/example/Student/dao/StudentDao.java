package com.example.Student.dao;

import com.example.Student.model.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class StudentDao {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    //CRUD Operation
    //1.create
    public int saveStudent(Student student) {
        String query = "insert into student(name,email,course) values(?,?,?)";
        return jdbcTemplate.update(
                query,
                student.getName(),
                student.getEmail(),
                student.getCourse());
    }

    //2.read get all
    public List<Student> getAllStudents() {
        String sql = "select * from student";

        return jdbcTemplate.query(
                sql,
                new BeanPropertyRowMapper<>(Student.class)
        );
    }

    //3.read get by id
    public Student getStudentById(int id) {
        String sql = "select * from student where id=?";
        return jdbcTemplate.queryForObject(sql, new BeanPropertyRowMapper<>(Student.class), id);
    }

    //4.delete by id
    public int deleteStudentById(int id) {
        String sql = "delete from student where id=?";
        return jdbcTemplate.update(sql, id);
    }

    //5.update by id
//    public int updateStudent(Student student) {
//        String sql = "update student set name=?,email=?,course=? where id=?";
//        return jdbcTemplate.update(sql, student.getName(), student.getEmail(), student.getCourse(), student.getId());
//    }

    public int updateStudent(Student student) {

        String sql = "update student set name=?, email=?, course=? where id=?";

        return jdbcTemplate.update(
                sql,
                student.getName(),
                student.getEmail(),
                student.getCourse(),
                student.getId()
        );
    }
}
