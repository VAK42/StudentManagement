package com.vak.sm.repository;
import com.vak.sm.model.Student;
import com.vak.sm.model.StudentStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;
@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
  Optional<Student> findByEmail(String email);
  Optional<Student> findByStudentCode(String studentCode);
  boolean existsByEmail(String email);
  boolean existsByStudentCode(String studentCode);
  List<Student> findByDepartmentId(Long departmentId);
  List<Student> findByStatus(StudentStatus status);
  @Query("SELECT s FROM Student s WHERE LOWER(s.firstName) LIKE LOWER(CONCAT('%', :keyword, '%')) OR LOWER(s.lastName) LIKE LOWER(CONCAT('%', :keyword, '%')) OR LOWER(s.email) LIKE LOWER(CONCAT('%', :keyword, '%')) OR LOWER(s.studentCode) LIKE LOWER(CONCAT('%', :keyword, '%'))")
  Page<Student> searchByKeyword(@Param("keyword") String keyword, Pageable pageable);
  long countByDepartmentId(Long departmentId);
  long countByStatus(StudentStatus status);
}