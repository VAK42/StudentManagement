package com.vak.sm.repository;
import com.vak.sm.model.Assignment;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;
@Repository
public interface AssignmentRepository extends JpaRepository<Assignment, Long> {
  List<Assignment> findByCourseId(Long courseId);
  Page<Assignment> findByCourseId(Long courseId, Pageable pageable);
  List<Assignment> findByDueDateBefore(LocalDate date);
  List<Assignment> findByDueDateAfter(LocalDate date);
  List<Assignment> findByDueDateBetween(LocalDate start, LocalDate end);
}