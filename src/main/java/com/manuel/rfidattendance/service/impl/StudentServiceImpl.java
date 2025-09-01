package com.manuel.rfidattendance.service.impl;

import com.manuel.rfidattendance.dto.StudentDTO;
import com.manuel.rfidattendance.entity.Student;
import com.manuel.rfidattendance.repository.StudentRepository;
import com.manuel.rfidattendance.response.StudentResponse;
import com.manuel.rfidattendance.service.RfidService;
import com.manuel.rfidattendance.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {
    private final StudentRepository studentRepository;
    private final RfidService rfidService;

    @Override
    public List<StudentResponse> getStudents() {
        List<Student> students = studentRepository.findAllByDeletedIsNullOrDeletedIsFalse();
        return students.stream()
                .map(student -> StudentResponse.builder()
                        .id(student.getId())
                        .firstName(student.getFirstName())
                        .lastName(student.getLastName())
                        .email(student.getEmail())
                        .phoneNumber(student.getPhoneNumber())
                        .rfidCode(student.getRfid() != null ? student.getRfid().getCode() : null)
                        .rfidId(student.getRfid() != null ? student.getRfid().getId() : null)
                        .studentClass(student.getStudentClass())
                        .parentName(student.getParentName())
                        .deleted(student.getDeleted())
                        .build())
                .toList();
    }

    @Override
    public Student addStudent(StudentDTO student) {
        studentRepository.findByEmail(student.email())
                .ifPresent(existingStudent -> {
                    throw new RuntimeException("Student with email " + student.email() + " already exists.");
                });
        Student newStudent = Student.builder()
                .firstName(student.firstName())
                .lastName(student.lastName())
                .email(student.email())
                .phoneNumber(student.phoneNumber())
                .studentClass(student.studentClass())
                .parentName(student.parentName())
                .build();
        if (student.rfidId() != null)
            newStudent.setRfid(rfidService.getRfidById(student.rfidId()));

        return studentRepository.save(newStudent);
    }

    @Override
    public Student updateStudent(Long studentId, StudentDTO studentDto) {
        Student existingStudent = getStudentById(studentId);
        existingStudent.setFirstName(studentDto.firstName() != null ? studentDto.firstName() : existingStudent.getFirstName());
        existingStudent.setLastName(studentDto.lastName() != null ? studentDto.lastName() : existingStudent.getLastName());
        existingStudent.setEmail(studentDto.email() != null ? studentDto.email() : existingStudent.getEmail());
        existingStudent.setPhoneNumber(studentDto.phoneNumber() != null ? studentDto.phoneNumber() : existingStudent.getPhoneNumber());
        existingStudent.setStudentClass(studentDto.studentClass() != null ? studentDto.studentClass() : existingStudent.getStudentClass());
        existingStudent.setParentName(studentDto.parentName() != null ? studentDto.parentName() : existingStudent.getParentName());

        if (studentDto.rfidCode() != null)
            existingStudent.setRfid(rfidService.getRfidByCode(studentDto.rfidCode()));
        return studentRepository.save(existingStudent);
    }

    @Override
    public void deleteStudent(Long studentId) {
        Student student = getStudentById(studentId);
        if (student.getRfid() != null) {
            student.getRfid().setStudent(null); // break the reverse side if it exists
            student.setRfid(null);
            student.setDeleted(true);
        }

        try {
            studentRepository.save(student);
        } catch (Exception e) {
            throw new RuntimeException("Error deleting student with id: " + studentId, e);
        }
    }

    @Override
    public Student getStudentById(Long studentId) {
        return studentRepository.findById(studentId).orElseThrow(
                () -> new RuntimeException("Student not found with ID: " + studentId)
        );
    }

    @Override
    public void assignRfidToStudent(Long rfid, Long studentId) {
        Student student = getStudentById(studentId);
        student.setRfid(rfidService.getRfidById(rfid));
        studentRepository.save(student);
    }

    @Override
    public void removeRfidFromStudent(Long studentId) {
        Student student = getStudentById(studentId);
        if (student.getRfid() != null) {
            student.setRfid(null);
            studentRepository.save(student);
        } else {
            throw new RuntimeException("No RFID assigned to student with ID: " + studentId);
        }
    }

    @Override
    public List<Student> getUnassignedRfidStudents() {
        return studentRepository.findAllByRfidIsNull();
    }

    @Override
    public List<Student> getAssignedRfidStudents() {
        return studentRepository.findAllByRfidIdIsNotNull();
    }
}
