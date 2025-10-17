package com.srijana.java.controller;

import com.srijana.java.model.Student;
import com.srijana.java.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/student")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @PostMapping("/save")
    public ResponseEntity<String> saveStudent(@Valid @RequestBody Student student){
        return studentService.saveStudent(student);
    }

    @GetMapping("/getAllStudent")
    public ResponseEntity<List<Student>> getListOfStudent(){
        return studentService.getListOfStudent();
    }

    @GetMapping("/findById/{id}")
    public ResponseEntity<Student> findById(@PathVariable Long id){
        return studentService.findStudentById(id);
    }

    @PutMapping("/updateStudent/{id}")
    public ResponseEntity<String> updateStudent( @PathVariable Long id, @Valid @RequestBody Student student){
       System.out.println(id);
        return studentService.updateStudent(id, student);
    }

    @DeleteMapping("/deleteStudentById/{id}")
    public ResponseEntity<String> deleteStudentById(@PathVariable Long id){
        System.out.println(id);
        return studentService.deleteStudent(id);
    }

}
