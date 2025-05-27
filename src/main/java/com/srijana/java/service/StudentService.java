package com.srijana.java.service;

import com.srijana.java.model.Student;
import com.srijana.java.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    public ResponseEntity<String> saveStudent(Student student) {
        studentRepository.save(student);
        return ResponseEntity.ok("Student saved sucessfully!");
    }

    public ResponseEntity<List<Student>> getListOfStudent(){
        List<Student> students = studentRepository.findAll();
        return ResponseEntity.ok(students);
    }

    public ResponseEntity<Student> findStudentById(Long id){
        Optional<Student> studentOptional = studentRepository.findById(id);
        if (studentOptional.isPresent()){
            return ResponseEntity.ok(studentOptional.get());

       }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
    }

    public ResponseEntity<String> updateStudent(Long id, Student student) {
        Optional<Student> existingStudent = studentRepository.findById(id);
        if (existingStudent.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Student Id not found");
        }
        Student existingStudents = existingStudent.get();
        existingStudents.setFirstName(student.getFirstName());
        existingStudents.setLastName(student.getLastName());

        saveStudent(existingStudents);
        return ResponseEntity.ok("Student updated Successfully");
    }
    public ResponseEntity<String> deleteStudent(Long id){
        Optional<Student> existingStudent = studentRepository.findById(id);
        if (existingStudent.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Student Id not found");
        }
        studentRepository.deleteById(id);
        return ResponseEntity.ok("Student successfully deleted");
    }
}

