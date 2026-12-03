package com.college.enrollment.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.college.enrollment.dao.EnrollmentDAO;
import com.college.enrollment.entity.Enrollment;

@Service
public class EnrollmentService {

    private final EnrollmentDAO dao;

    public EnrollmentService(EnrollmentDAO dao) {
        this.dao = dao;
    }

    public Enrollment createEnrollment(Enrollment enrollment) {

        validateEnrollment(enrollment);

        if (dao.existsByEmailAndCourse(
                enrollment.getEmail(), enrollment.getCourseName())) {

            throw new RuntimeException(
                    "Student is already enrolled in this course"
            );
        }

        if (enrollment.getEnrollmentStatus() == null ||
                enrollment.getEnrollmentStatus().isBlank()) {
            enrollment.setEnrollmentStatus("ACTIVE");
        }

        enrollment.setEnrollmentStatus(
                enrollment.getEnrollmentStatus().toUpperCase()
        );

        return dao.save(enrollment);
    }

    public List<Enrollment> getAllEnrollments() {
        return dao.findAll();
    }

    public Enrollment getEnrollmentById(int id) {

        return dao.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Enrollment not found with ID: " + id
                        ));
    }

    public Enrollment updateEnrollment(
            int id, Enrollment updatedEnrollment) {

        Enrollment existingEnrollment = getEnrollmentById(id);

        validateEnrollment(updatedEnrollment);

        if (dao.existsByEmailAndCourseAndIdNot(
                updatedEnrollment.getEmail(),
                updatedEnrollment.getCourseName(),
                id)) {

            throw new RuntimeException(
                    "Student is already enrolled in this course"
            );
        }

        existingEnrollment.setStudentName(
                updatedEnrollment.getStudentName()
        );

        existingEnrollment.setEmail(
                updatedEnrollment.getEmail()
        );

        existingEnrollment.setCourseName(
                updatedEnrollment.getCourseName()
        );

        existingEnrollment.setTrainerName(
                updatedEnrollment.getTrainerName()
        );

        existingEnrollment.setCourseFee(
                updatedEnrollment.getCourseFee()
        );

        existingEnrollment.setAmountPaid(
                updatedEnrollment.getAmountPaid()
        );

        existingEnrollment.setEnrollmentDate(
                updatedEnrollment.getEnrollmentDate()
        );

        if (updatedEnrollment.getEnrollmentStatus() != null &&
                !updatedEnrollment.getEnrollmentStatus().isBlank()) {

            existingEnrollment.setEnrollmentStatus(
                    updatedEnrollment.getEnrollmentStatus().toUpperCase()
            );
        }

        return dao.save(existingEnrollment);
    }

    public void deleteEnrollment(int id) {

        getEnrollmentById(id);
        dao.deleteById(id);
    }

    public List<Enrollment> getEnrollmentsByCourse(String courseName) {
        return dao.findByCourseName(courseName);
    }

    public Enrollment getEnrollmentByEmail(String email) {

        return dao.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Enrollment not found for email: " + email
                        ));
    }

    public List<Enrollment> getEnrollmentsByStatus(String status) {
        return dao.findByStatus(status);
    }

    public List<Enrollment> getPendingFeeEnrollments() {
        return dao.findPendingFees();
    }

    private void validateEnrollment(Enrollment enrollment) {

        if (enrollment.getStudentName() == null ||
                enrollment.getStudentName().isBlank()) {
            throw new RuntimeException("Student name is required");
        }

        if (enrollment.getEmail() == null ||
                !enrollment.getEmail().matches(
                        "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
            throw new RuntimeException("Enter a valid email address");
        }

        if (enrollment.getCourseName() == null ||
                enrollment.getCourseName().isBlank()) {
            throw new RuntimeException("Course name is required");
        }

        if (enrollment.getCourseFee() <= 0) {
            throw new RuntimeException("Course fee must be greater than zero");
        }

        if (enrollment.getAmountPaid() < 0) {
            throw new RuntimeException("Amount paid cannot be negative");
        }

        if (enrollment.getAmountPaid() > enrollment.getCourseFee()) {
            throw new RuntimeException(
                    "Amount paid cannot be greater than course fee"
            );
        }

        if (enrollment.getEnrollmentDate() == null) {
            throw new RuntimeException("Enrollment date is required");
        }
    }
}