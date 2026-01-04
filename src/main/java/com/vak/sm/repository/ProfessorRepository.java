package com.vak.sm.repository;
import com.vak.sm.model.Professor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;
@Repository
public interface ProfessorRepository extends JpaRepository<Professor, Long> {
  Optional<Professor> findByEmail(String email);
  Optional<Professor> findByEmployeeCode(String employeeCode);
  boolean existsByEmail(String email);
  List<Professor> findByDepartmentId(Long departmentId);
  @Query("SELECT p FROM Professor p WHERE LOWER(p.firstName) LIKE LOWER(CONCAT('%', :keyword, '%')) OR LOWER(p.lastName) LIKE LOWER(CONCAT('%', :keyword, '%')) OR LOWER(p.email) LIKE LOWER(CONCAT('%', :keyword, '%'))")
  Page<Professor> searchByKeyword(@Param("keyword") String keyword, Pageable pageable);
  long countByDepartmentId(Long departmentId);
}