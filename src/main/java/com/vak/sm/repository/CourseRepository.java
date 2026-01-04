package com.vak.sm.repository;
import com.vak.sm.model.Course;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;
@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {
  Optional<Course> findByCode(String code);
  boolean existsByCode(String code);
  List<Course> findByDepartmentId(Long departmentId);
  @Query("SELECT c FROM Course c WHERE LOWER(c.title) LIKE LOWER(CONCAT('%', :keyword, '%')) OR LOWER(c.code) LIKE LOWER(CONCAT('%', :keyword, '%'))")
  Page<Course> searchByKeyword(@Param("keyword") String keyword, Pageable pageable);
  long countByDepartmentId(Long departmentId);
}