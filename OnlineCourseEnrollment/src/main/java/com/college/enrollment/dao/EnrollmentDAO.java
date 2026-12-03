package com.college.enrollment.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.college.enrollment.entity.Enrollment;
import com.college.enrollment.repository.EnrollmentRepository;

@Repository
public class EnrollmentDAO {

    private final EnrollmentRepository repository;

    public EnrollmentDAO(EnrollmentRepository repository) {
        this.repository = repository;
    }

    public Enrollment save(Enrollment enrollment) {
        return repository.save(enrollment);
    }

    public List<Enrollment> findAll() {
        return repository.findAll();
    }

    public Optional<Enrollment> findById(int id) {
        return repository.findById(id);
    }

    public void deleteById(int id) {
        repository.deleteById(id);
    }

    public List<Enrollment> findByCourseName(String courseName) {
        return repository.findByCourseNameContainingIgnoreCase(courseName);
    }

    public Optional<Enrollment> findByEmail(String email) {
        return repository.findByEmailIgnoreCase(email);
    }

    public List<Enrollment> findByStatus(String status) {
        return repository.findByEnrollmentStatusIgnoreCase(status);
    }

    public boolean existsByEmailAndCourse(String email, String courseName) {
        return repository.existsByEmailIgnoreCaseAndCourseNameIgnoreCase(
                email, courseName
        );
    }

    public boolean existsByEmailAndCourseAndIdNot(
            String email, String courseName, int id) {

        return repository.existsByEmailIgnoreCaseAndCourseNameIgnoreCaseAndIdNot(
                email, courseName, id
        );
    }

    public List<Enrollment> findPendingFees() {
        return repository.findEnrollmentsWithPendingFees();
    }
}