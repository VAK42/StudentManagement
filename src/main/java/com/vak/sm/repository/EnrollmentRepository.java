package com.vak.sm.repository;
import com.vak.sm.model.Enrollment;
import com.vak.sm.model.EnrollmentStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
@Repository
public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {
  List<Enrollment> findByStudentId(Long studentId);
  List<Enrollment> findByCourseId(Long courseId);
  List<Enrollment> findBySemester(String semester);
  boolean existsByStudentIdAndCourseIdAndSemester(Long studentId, Long courseId, String semester);
  @Query("SELECT e FROM Enrollment e WHERE e.student.id = :studentId")
  Page<Enrollment> findByStudentIdPaged(@Param("studentId") Long studentId, Pageable pageable);
  long countByCourseId(Long courseId);
  long countByEnrollmentStatus(EnrollmentStatus status);
  @Query("SELECT e.gradeLetter, COUNT(e) FROM Enrollment e WHERE e.gradeLetter IS NOT NULL GROUP BY e.gradeLetter")
  List<Object[]> countByGradeLetter();
  @Query("SELECT AVG(e.score) FROM Enrollment e WHERE e.score IS NOT NULL")
  Double getAverageScore();
  @Query("SELECT e.semester, COUNT(e) FROM Enrollment e GROUP BY e.semester ORDER BY e.semester")
  List<Object[]> countBySemester();
}