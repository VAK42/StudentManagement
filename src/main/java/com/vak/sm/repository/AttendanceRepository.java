package com.vak.sm.repository;
import com.vak.sm.model.Attendance;
import com.vak.sm.model.AttendanceStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;
@Repository
public interface AttendanceRepository extends JpaRepository<Attendance, Long> {
  List<Attendance> findByStudentId(Long studentId);
  List<Attendance> findByCourseId(Long courseId);
  List<Attendance> findByAttendanceDate(LocalDate date);
  List<Attendance> findByStudentIdAndCourseId(Long studentId, Long courseId);
  Page<Attendance> findByCourseIdAndAttendanceDate(Long courseId, LocalDate date, Pageable pageable);
  @Query("SELECT a.status, COUNT(a) FROM Attendance a WHERE a.student.id = :studentId GROUP BY a.status")
  List<Object[]> getAttendanceStatsByStudent(Long studentId);
  @Query("SELECT a.status, COUNT(a) FROM Attendance a WHERE a.course.id = :courseId GROUP BY a.status")
  List<Object[]> getAttendanceStatsByCourse(Long courseId);
  long countByStudentIdAndStatus(Long studentId, AttendanceStatus status);
}