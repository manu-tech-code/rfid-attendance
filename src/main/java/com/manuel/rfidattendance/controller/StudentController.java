package com.manuel.rfidattendance.controller;

import com.manuel.rfidattendance.dto.StudentDTO;
import com.manuel.rfidattendance.entity.Student;
import com.manuel.rfidattendance.response.StudentResponse;
import com.manuel.rfidattendance.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/student")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class StudentController {
    private final StudentService studentService;

    @GetMapping()
    public ResponseEntity<List<StudentResponse>> getStudents() {
        return ResponseEntity.ok(studentService.getStudents());
    }

    @GetMapping("/{studentId}")
    public ResponseEntity<Student> getStudentById(@PathVariable Long studentId) {
        return ResponseEntity.ok(studentService.getStudentById(studentId));
    }

    @PostMapping("/add")
    public ResponseEntity<Student> addStudent(@RequestBody StudentDTO student) {
        return ResponseEntity.ok(studentService.addStudent(student));
    }

    @PatchMapping("/update/{studentId}")
    public ResponseEntity<String> updateStudent(@RequestBody StudentDTO studentDTO, @PathVariable Long studentId){
        studentService.updateStudent(studentId, studentDTO);
        return ResponseEntity.ok("Student with ID " + studentId + " updated successfully:");
    }

    @DeleteMapping("/{studentId}")
    public ResponseEntity<String> deleteStudent(@PathVariable Long studentId){
        studentService.deleteStudent(studentId);
        return ResponseEntity.ok("Student with ID " + studentId + " deleted successfully");
    }

    @PostMapping("/assign-rfid/{rfidId}/{studentId}")
    public ResponseEntity<String> assignRfidToStudent(@PathVariable Long rfidId,
                                                        @PathVariable Long studentId) {
        studentService.assignRfidToStudent(rfidId, studentId);
        return ResponseEntity.ok("RFID with ID " + rfidId + " assigned to student with ID " + studentId);
    }

    @PostMapping("/unassign-rfid/{studentId}")
    public ResponseEntity<String> removeRfidFromStudent(@PathVariable Long studentId) {
        studentService.removeRfidFromStudent(studentId);
        return ResponseEntity.ok("RFID removed from student with ID " + studentId);
    }
}
