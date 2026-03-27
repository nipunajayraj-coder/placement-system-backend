package com.placement.system.service;

import com.placement.system.model.Student;
import com.placement.system.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public Student addStudent(Student student) {
        return studentRepository.save(student);
    }

    public Student updateStudent(Long id, Student studentDetails) {
        Optional<Student> optional = studentRepository.findById(id);
        if(optional.isPresent()) {
            Student existing = optional.get();
            existing.setName(studentDetails.getName());
            existing.setBranch(studentDetails.getBranch());
            existing.setCgpa(studentDetails.getCgpa());
            existing.setSkills(studentDetails.getSkills());
            existing.setEmail(studentDetails.getEmail());
            existing.setPassword(studentDetails.getPassword());
            return studentRepository.save(existing);
        }
        return null;
    }

    public void deleteStudent(Long id) {
        studentRepository.deleteById(id);
    }
}
