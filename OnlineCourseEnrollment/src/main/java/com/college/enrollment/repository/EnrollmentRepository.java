package com.college.enrollment.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.college.enrollment.entity.Enrollment;

public interface EnrollmentRepository
        extends JpaRepository<Enrollment, Integer> {

    List<Enrollment> findByCourseNameContainingIgnoreCase(String courseName);

    Optional<Enrollment> findByEmailIgnoreCase(String email);

    List<Enrollment> findByEnrollmentStatusIgnoreCase(String status);

    boolean existsByEmailIgnoreCaseAndCourseNameIgnoreCase(
            String email, String courseName);

    boolean existsByEmailIgnoreCaseAndCourseNameIgnoreCaseAndIdNot(
            String email, String courseName, int id);

    @Query("SELECT e FROM Enrollment e WHERE e.amountPaid < e.courseFee")
    List<Enrollment> findEnrollmentsWithPendingFees();
}