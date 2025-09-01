package com.manuel.rfidattendance.service;

import com.manuel.rfidattendance.dto.StudentDTO;
import com.manuel.rfidattendance.entity.Student;
import com.manuel.rfidattendance.response.StudentResponse;

import java.util.Collection;
import java.util.List;

public interface StudentService {
    List<StudentResponse> getStudents();
    Student addStudent(StudentDTO student);
    Student updateStudent(Long studentId, StudentDTO newStudentData);
    void deleteStudent(Long studentId);
    Student getStudentById(Long studentId);
    void assignRfidToStudent(Long rfidId, Long studentId);
    void removeRfidFromStudent(Long studentId);

    List<Student> getUnassignedRfidStudents();

    List<Student> getAssignedRfidStudents();
}
